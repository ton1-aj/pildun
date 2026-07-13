# ============================================================
# Setup Maven dan jalankan World Cup Ticket Website
# Jalankan script ini dengan: .\setup-and-run.ps1
# ============================================================

$MAVEN_VERSION = "3.9.6"
$MAVEN_DIR     = "$env:USERPROFILE\.m2\apache-maven-$MAVEN_VERSION"
$MAVEN_ZIP     = "$env:USERPROFILE\.m2\apache-maven-$MAVEN_VERSION-bin.zip"
$MAVEN_URL     = "https://downloads.apache.org/maven/maven-3/$MAVEN_VERSION/binaries/apache-maven-$MAVEN_VERSION-bin.zip"
$MVN           = "$MAVEN_DIR\bin\mvn.cmd"

Write-Host ""
Write-Host "=======================================" -ForegroundColor Cyan
Write-Host "  FIFA World Cup 2026 - Ticket Website " -ForegroundColor Yellow
Write-Host "=======================================" -ForegroundColor Cyan
Write-Host ""

# --- Cek Java ---
try {
    $javaVersion = java -version 2>&1 | Select-Object -First 1
    Write-Host "[OK] Java ditemukan: $javaVersion" -ForegroundColor Green
} catch {
    Write-Host "[ERROR] Java tidak ditemukan. Install Java 17+ dari https://adoptium.net" -ForegroundColor Red
    exit 1
}

# --- Download Maven jika belum ada ---
if (!(Test-Path $MAVEN_DIR)) {
    Write-Host ""
    Write-Host "Mengunduh Apache Maven $MAVEN_VERSION..." -ForegroundColor Yellow
    Write-Host "URL: $MAVEN_URL"

    if (!(Test-Path "$env:USERPROFILE\.m2")) {
        New-Item -ItemType Directory -Path "$env:USERPROFILE\.m2" | Out-Null
    }

    try {
        $ProgressPreference = 'SilentlyContinue'
        Invoke-WebRequest -Uri $MAVEN_URL -OutFile $MAVEN_ZIP -UseBasicParsing
        Write-Host "Download selesai. Mengekstrak..." -ForegroundColor Yellow
        Expand-Archive -Path $MAVEN_ZIP -DestinationPath "$env:USERPROFILE\.m2\" -Force
        Remove-Item $MAVEN_ZIP -Force
        Write-Host "[OK] Maven $MAVEN_VERSION berhasil diinstall." -ForegroundColor Green
    } catch {
        Write-Host "[ERROR] Gagal download Maven: $_" -ForegroundColor Red
        Write-Host ""
        Write-Host "Download manual dari: https://maven.apache.org/download.cgi" -ForegroundColor Yellow
        Write-Host "Ekstrak ke: $MAVEN_DIR" -ForegroundColor Yellow
        exit 1
    }
} else {
    Write-Host "[OK] Maven $MAVEN_VERSION sudah ada." -ForegroundColor Green
}

# --- Verifikasi Maven ---
Write-Host ""
$mvnVersion = & $MVN --version 2>&1 | Select-Object -First 1
Write-Host "[OK] $mvnVersion" -ForegroundColor Green

# --- Build dan Jalankan ---
Write-Host ""
Write-Host "Menjalankan aplikasi..." -ForegroundColor Cyan
Write-Host "Akses di: http://localhost:8080" -ForegroundColor Yellow
Write-Host "Tekan Ctrl+C untuk stop." -ForegroundColor Gray
Write-Host ""

Set-Location $PSScriptRoot
& $MVN spring-boot:run "-DJAVA_HOME=$env:JAVA_HOME"
