param(
    [Parameter(Mandatory)] [string] $Installer,
    [Parameter(Mandatory)] [ValidatePattern('^[0-9a-fA-F]{64}$')] [string] $ExpectedHash,
    [Parameter(Mandatory)] [ValidateRange(1, 2147483647)] [int] $ProcessId
)

$ErrorActionPreference = 'Stop'
$directory = Split-Path -Parent $PSScriptRoot
$log = Join-Path $PSScriptRoot 'update.log'
try {
    if ((Get-FileHash -LiteralPath $Installer -Algorithm SHA256).Hash -ine $ExpectedHash) {
        throw 'Empreinte de mise à jour incorrecte.'
    }

    $running = Get-Process -Id $ProcessId -ErrorAction SilentlyContinue
    if ($running -and -not $running.WaitForExit(60000)) {
        throw "MuzziQ est toujours en cours d’exécution."
    }

    $installerArguments = @('/VERYSILENT', '/SUPPRESSMSGBOXES', '/NORESTART', "/DIR=`"$directory`"")
    $setup = Start-Process -FilePath $Installer -ArgumentList $installerArguments -WindowStyle Hidden -PassThru -Wait
    if ($setup.ExitCode -ne 0) { throw "Échec de l’installation ($($setup.ExitCode))." }

    Remove-Item -LiteralPath $Installer -Force
    Start-Process -FilePath (Join-Path $directory 'app/MuzziQ.exe') -WindowStyle Normal
} catch {
    Add-Content -LiteralPath $log -Value $_.Exception.Message
    exit 1
}
