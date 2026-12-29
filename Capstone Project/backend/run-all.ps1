# RoutePulse - Start Eureka, API Gateway, and all 7 Microservices in separate PowerShell windows
Write-Host "Starting RoutePulse Backend Microservices..." -ForegroundColor Cyan

$services = @(
    @{ Name = "eureka-server";        Port = 8761; Delay = 8 },
    @{ Name = "api-gateway";          Port = 8090; Delay = 6 },
    @{ Name = "auth-service";         Port = 8081; Delay = 3 },
    @{ Name = "passenger-service";    Port = 8082; Delay = 3 },
    @{ Name = "bus-service";          Port = 8083; Delay = 3 },
    @{ Name = "route-service";        Port = 8084; Delay = 3 },
    @{ Name = "booking-service";      Port = 8085; Delay = 3 },
    @{ Name = "payment-service";      Port = 8086; Delay = 3 },
    @{ Name = "notification-service"; Port = 8087; Delay = 2 }
)

foreach ($svc in $services) {
    Write-Host "Launching $($svc.Name) on port $($svc.Port)..." -ForegroundColor Green
    Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$PSScriptRoot'; mvn -pl $($svc.Name) spring-boot:run"
    Start-Sleep -Seconds $svc.Delay
}

Write-Host "All services launched! Open http://localhost:8761 to verify Eureka Dashboard." -ForegroundColor Yellow
