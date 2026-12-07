<#
.SYNOPSIS
    Deploy the EmaApp SUT (auth + backend + client) with Docker Compose (Windows), from the repo root.

.DESCRIPTION
    Ports: client 80, backend 8080, auth 9000. Requires Docker Desktop running.

.PARAMETER Down
    Stop the SUT and delete its containers instead of building/starting it.

.EXAMPLE
    .\deploy.ps1            # build + start the SUT and wait until it answers
.EXAMPLE
    .\deploy.ps1 -Down      # stop the SUT
#>

param(
    [switch]$Down
)

$ErrorActionPreference = "Stop"

$RootDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$ComposeFile = Join-Path $RootDir "sut\docker-compose.yml"

if (-not (Test-Path $ComposeFile)) {
    Write-Error "$ComposeFile not found."
    exit 1
}

if ($Down) {
    docker compose -f $ComposeFile -p emaapp down -v
    exit $LASTEXITCODE
}

docker compose -f $ComposeFile -p emaapp up -d --build
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

function Test-Url([string]$Url) {
    try { Invoke-WebRequest -Uri $Url -UseBasicParsing -TimeoutSec 3 | Out-Null; return $true }
    catch { return [bool]$_.Exception.Response }   # any HTTP answer (even 404) means the service is up
}

Write-Host "==> Waiting for the SUT (backend :8080, auth :9000, client :80)"
for ($i = 1; $i -le 60; $i++) {
    if ((Test-Url "http://localhost:8080/actuator/health") -and (Test-Url "http://localhost:9000/") -and (Test-Url "http://localhost/")) {
        Write-Host "SUT ready after ~$($i * 5)s: http://localhost/"
        exit 0
    }
    Start-Sleep -Seconds 5
}
Write-Error "The SUT did not become ready within 5 minutes."
docker compose -f $ComposeFile -p emaapp logs --tail 100
exit 1
