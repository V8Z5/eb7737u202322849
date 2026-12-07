# ElectroMove Charging API

A Spring Boot API for listing charging stations and reserving energy in MySQL. A successful reservation creates a pending session and occupies the station connector.

**Marlon Packard Viza Quispe · u202322849 · NRC 7737**

## Run locally

Use JDK 27 and start MySQL on port 3306. The database user needs permission to create or access the schema `electromove_charging_os` and its tables. Run these commands from the directory containing `pom.xml`:

```sh
export DATABASE_USER=root
export DATABASE_PASSWORD='your-local-mysql-password'
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
$env:DATABASE_USER = 'root'
$env:DATABASE_PASSWORD = Read-Host 'MySQL password' -MaskInput
.\mvnw.cmd spring-boot:run
```

For Windows PowerShell 5.1, set the password with `$env:DATABASE_PASSWORD = [System.Net.NetworkCredential]::new('', (Read-Host 'MySQL password' -AsSecureString)).Password`. Set `DB_HOST` or `DB_PORT` if MySQL runs elsewhere.

## Try the endpoints

Open [Swagger UI](http://localhost:8080/swagger-ui/index.html) after startup. The [OpenAPI document](http://localhost:8080/v3/api-docs) is also available.

1. Run `GET /api/v1/charging-stations`. The first startup seeds four stations if the table is empty.
2. Copy the ID of station EM-200001 (initial balance: 80 KWH). In `POST /api/v1/charging-sessions`, select **Try it out** and replace the example ID below with that ID.

```json
{
  "stationId": 1,
  "vehiclePlate": "ABC123",
  "requestedEnergy": {"amount": 25.0, "unit": "KWH"},
  "requestedAt": "2026-12-01 07:00:00"
}
```

A successful POST returns 201. Run GET again: the station should show the new session ID, 55 KWH after the first example reservation and UNAVAILABLE status. Repeating the POST should return 409. On another available station, a mismatched unit or excess energy should return 422 without changing its balance. Use Accept-Language: es-PE for Spanish errors; English is the default.
