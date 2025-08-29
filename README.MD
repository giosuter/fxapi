localhost:
----------
- Ping check
------------
http://localhost:8080/fxapi/api/ping

- Latest rates (example CHF)
----------------------------
http://localhost:8080/fxapi/api/rates/latest?base=CHF

- Convert (example CHF → EUR, 100 units)
----------------------------------------
http://localhost:8080/fxapi/api/rates/convert?from=CHF&to=EUR&amount=100

- Front-End
-----------
http://localhost:4200/#/



Production:
-----------
- Ping check
------------
https://devprojects.ch/fxapi/api/ping

- Latest rates (example CHF)
----------------------------
https://devprojects.ch/fxapi/api/rates/latest?base=CHF

- Convert (example CHF → EUR, 100 units)
----------------------------------------
https://devprojects.ch/fxapi/api/rates/convert?from=CHF&to=EUR&amount=100

- Front-End
-----------
https://devprojects.ch/fxlite/#/
