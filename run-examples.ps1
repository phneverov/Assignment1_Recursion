$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $MyInvocation.MyCommand.Path

$javac = 'javac'
$java = 'java'
$jdkDir = 'C:\Program Files\Eclipse Adoptium'
if (Test-Path $jdkDir) {
    $jdk = Get-ChildItem $jdkDir -Directory | Sort-Object Name -Descending | Select-Object -First 1
    $javac = Join-Path $jdk.FullName 'bin\javac.exe'
    $java = Join-Path $jdk.FullName 'bin\java.exe'
}

New-Item -ItemType Directory -Force -Path "$root\out" | Out-Null
$sources = Get-ChildItem "$root\src\assignment1\*.java" | ForEach-Object FullName
& $javac -encoding UTF-8 -d "$root\out" $sources
if ($LASTEXITCODE -ne 0) {
    throw 'Compilation failed'
}

New-Item -ItemType Directory -Force -Path "$root\outputs" | Out-Null

$cases = @(
    @{ File = '1a-task1-base10.txt'; Title = 'Task 1: sum of digits of x = 185 in base 10'; Task = '1'; Data = @('185 10') },
    @{ File = '1b-task1-base2.txt';  Title = 'Task 1: sum of digits of x = 185 in base 2';  Task = '1'; Data = @('185 2') },
    @{ File = '2-task2-max.txt';     Title = 'Task 2: maximum of the example array';           Task = '2'; Data = @('6', '3 -7 12 5 12 0') },
    @{ File = '3-task3-power.txt';   Title = 'Task 3: 3^185 mod 1000 and call counts';        Task = '3'; Data = @('3 185 1000') },
    @{ File = '4a-task4-p01.txt';    Title = 'Task 4: G(20), p = 0, q = 1';                   Task = '4'; Data = @('0 1 20') },
    @{ File = '4b-task4-p25.txt';    Title = 'Task 4: G(20), p = 2, q = 5';                   Task = '4'; Data = @('2 5 20') },
    @{ File = '5-task5-mystery.txt'; Title = 'Task 5: mystery(v + 3) for v = 5';              Task = '5'; Data = @('5') },
    @{ File = '6-task6-hanoi.txt';   Title = 'Task 6: Tower of Hanoi for n = 4';              Task = '6'; Data = @('4') },
    @{ File = '7a-task7-n4.txt';     Title = 'Task 7 (variant 5): ways to climb 4 stairs';    Task = '7'; Data = @('4') },
    @{ File = '7b-task7-n10.txt';    Title = 'Task 7 (variant 5): ways to climb 10 stairs';   Task = '7'; Data = @('10') }
)

foreach ($case in $cases) {
    $output = $case.Data | & $java -cp "$root\out" assignment1.Main $case.Task
    $lines = @("=== $($case.Title) ===") + $output
    $lines | Out-File -FilePath "$root\outputs\$($case.File)" -Encoding utf8
    Write-Output "saved $($case.File)"
}

$all = @()
foreach ($file in ($cases | ForEach-Object File)) {
    $all += Get-Content "$root\outputs\$file"
    $all += ''
}
$all | Out-File -FilePath "$root\outputs\all-outputs.txt" -Encoding utf8

Write-Output 'Done. Outputs are in the outputs folder.'
