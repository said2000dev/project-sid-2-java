param(
    [switch]$ForceDownload
)

Write-Host "Build script started"
$projectDir = Split-Path -Path $MyInvocation.MyCommand.Path -Parent
Push-Location $projectDir

# Check for system mvn
$mvn = Get-Command mvn -ErrorAction SilentlyContinue
if ($mvn -and -not $ForceDownload) {
    Write-Host "Found system 'mvn' at $($mvn.Path). Running 'mvn clean package'..."
    & mvn clean package
    Exit $LASTEXITCODE
}

# Otherwise download a local Maven to .maven
$mavenVersion = '3.9.6'
$mavenBase = "$projectDir\.maven"
$mavenZip = Join-Path $mavenBase "apache-maven-$mavenVersion-bin.zip"
$mavenDir = Join-Path $mavenBase "apache-maven-$mavenVersion"

if (-not (Test-Path $mavenDir) -or $ForceDownload) {
    New-Item -ItemType Directory -Force -Path $mavenBase | Out-Null
    if (-not (Test-Path $mavenZip) -or $ForceDownload) {
        $urls = @(
            "https://dlcdn.apache.org/maven/maven-3/$mavenVersion/binaries/apache-maven-$mavenVersion-bin.zip",
            "https://archive.apache.org/dist/maven/maven-3/$mavenVersion/binaries/apache-maven-$mavenVersion-bin.zip"
        )
        $downloaded = $false
        foreach ($url in $urls) {
            Write-Host "Attempting download from: $url"
            try {
                Invoke-WebRequest -Uri $url -OutFile $mavenZip -UseBasicParsing -ErrorAction Stop
                $downloaded = $true
                break
            } catch {
                Write-Host "Download from $url failed: $($_.Exception.Message)"
            }
        }
        if (-not $downloaded) {
            Write-Host "All downloads failed."
            Pop-Location
            Exit 1
        }
    }
    Write-Host "Extracting Maven..."
    Expand-Archive -Path $mavenZip -DestinationPath $mavenBase -Force
}

$mvnLocal = Join-Path $mavenDir 'bin\mvn.cmd'
if (-not (Test-Path $mvnLocal)) {
    Write-Host "Local maven not found after extraction."
    Pop-Location
    Exit 1
}

Write-Host "Running local Maven: $mvnLocal"
# Ensure JAVA_HOME is set for the local Maven
if (-not $env:JAVA_HOME -or (Test-Path $env:JAVA_HOME -PathType Leaf)) {
    $javaCmd = Get-Command java -ErrorAction SilentlyContinue
    if ($javaCmd) {
        $javaPath = Split-Path -Path $javaCmd.Path -Parent
        # parent of bin is JAVA_HOME
        $candidate = Split-Path -Path $javaPath -Parent
        if (Test-Path $candidate) {
            Write-Host "Setting JAVA_HOME to $candidate"
            $env:JAVA_HOME = $candidate
        }
    }
}

& $mvnLocal clean package
$code = $LASTEXITCODE
Pop-Location
Exit $code
