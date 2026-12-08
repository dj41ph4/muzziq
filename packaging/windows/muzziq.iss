#ifndef Version
  #error Release version is required
#endif
#ifndef Payload
  #error Windows payload is required
#endif
#ifndef Output
  #error Output directory is required
#endif

[Setup]
AppId=MuzziQ.Desktop
AppName=MuzziQ
AppVersion={#Version}
AppPublisher=MuzziQ
AppPublisherURL=https://github.com/dj41ph4/muzziq
DefaultDirName={localappdata}\Programs\MuzziQ
DefaultGroupName=MuzziQ
PrivilegesRequired=lowest
ArchitecturesAllowed=x64compatible
ArchitecturesInstallIn64BitMode=x64compatible
UninstallDisplayIcon={app}\app\MuzziQ.exe
OutputDir={#Output}
OutputBaseFilename=MuzziQ-Setup-{#Version}
SetupIconFile=..\..\desktopApp\src\desktopMain\resources\logo.ico
LicenseFile=..\..\LICENSE
Compression=lzma2
SolidCompression=yes
WizardStyle=modern
CloseApplications=yes
RestartApplications=no

[Languages]
Name: "french"; MessagesFile: "compiler:Languages\French.isl"
Name: "english"; MessagesFile: "compiler:Default.isl"

[Files]
Source: "{#Payload}\*"; DestDir: "{app}\app"; Excludes: "\legal\*"; Flags: ignoreversion recursesubdirs createallsubdirs
Source: "{#Payload}\install-manifest.json"; DestDir: "{app}\manager"; DestName: "install.json"; Flags: ignoreversion
Source: "update-worker.ps1"; DestDir: "{app}\manager"; Flags: ignoreversion
Source: "..\..\NOTICE.md"; DestDir: "{app}\legal"; Flags: ignoreversion
Source: "..\..\LICENSE"; DestDir: "{app}\legal"; Flags: ignoreversion

[Icons]
Name: "{autoprograms}\MuzziQ"; Filename: "{app}\app\MuzziQ.exe"

[Registry]
Root: HKCU; Subkey: "Software\MuzziQ\Desktop"; ValueType: string; ValueName: "InstallLocation"; ValueData: "{app}"; Flags: uninsdeletekey
Root: HKCU; Subkey: "Software\MuzziQ\Desktop"; ValueType: string; ValueName: "Version"; ValueData: "{#Version}"

[Run]
Filename: "{app}\app\MuzziQ.exe"; Flags: nowait postinstall skipifsilent
