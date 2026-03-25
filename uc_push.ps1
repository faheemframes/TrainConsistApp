# ============================================================
#  Train Consist Management App - Git UC Automation Script
#  Usage: .\uc_push.ps1 -UC 3
# ============================================================

param(
    [Parameter(Mandatory=$true)]
    [int]$UC
)

$messages = @{
    3  = "UC3: Track unique bogie IDs using HashSet"
    4  = "UC4: Maintain ordered bogie IDs using LinkedList"
    5  = "UC5: Preserve insertion order of bogies using LinkedHashSet"
    6  = "UC6: Map bogie to capacity using HashMap"
    7  = "UC7: Sort bogies by capacity using Comparator"
    8  = "UC8: Filter passenger bogies using Streams"
    9  = "UC9: Group bogies by type using groupingBy"
    10 = "UC10: Count total seats using reduce"
}

if (-not $messages.ContainsKey($UC)) {
    Write-Host "No message defined for UC$UC." -ForegroundColor Red
    exit 1
}

$msg    = $messages[$UC]
$branch = "feature/UC$UC"

Write-Host ""
Write-Host "============================================" -ForegroundColor Cyan
Write-Host "  Automating Git workflow for UC$UC"         -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

Write-Host "[1/5] Switching to develop..." -ForegroundColor Yellow
git checkout develop
git pull

Write-Host ""
Write-Host "[2/5] Creating branch $branch..." -ForegroundColor Yellow
git checkout -b $branch

Write-Host ""
Write-Host "[3/5] Staging all changes..." -ForegroundColor Yellow
git add .

Write-Host ""
Write-Host "[4/5] Committing: $msg" -ForegroundColor Yellow
git commit -m $msg

Write-Host ""
Write-Host "[5/5] Pushing $branch to origin..." -ForegroundColor Yellow
git push origin $branch

Write-Host ""
Write-Host "[+] Merging $branch into develop..." -ForegroundColor Yellow
git checkout develop
git pull
git merge $branch
git push

Write-Host ""
Write-Host "============================================" -ForegroundColor Green
Write-Host "  UC$UC done! Branch $branch merged."        -ForegroundColor Green
Write-Host "============================================" -ForegroundColor Green
Write-Host ""