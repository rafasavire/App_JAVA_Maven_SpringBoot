INSERT INTO vuelos (hora_salida, origen, hora_llegada, destino) 
SELECT '07:30', 'Madrid (MAD)', '09:45', 'París (CDG)'
WHERE NOT EXISTS (SELECT 1 FROM vuelos WHERE hora_salida = '07:30' AND origen = 'Madrid (MAD)');

INSERT INTO vuelos (hora_salida, origen, hora_llegada, destino) 
SELECT '10:15', 'Sevilla (SVQ)', '11:25', 'Barcelona (BCN)'
WHERE NOT EXISTS (SELECT 1 FROM vuelos WHERE hora_salida = '10:15' AND origen = 'Sevilla (SVQ)');

INSERT INTO vuelos (hora_salida, origen, hora_llegada, destino) 
SELECT '13:00', 'Valencia (VLC)', '15:30', 'Roma (FCO)'
WHERE NOT EXISTS (SELECT 1 FROM vuelos WHERE hora_salida = '13:00' AND origen = 'Valencia (VLC)');

INSERT INTO vuelos (hora_salida, origen, hora_llegada, destino) 
SELECT '16:45', 'Bilbao (BIO)', '18:10', 'Londres (LHR)'
WHERE NOT EXISTS (SELECT 1 FROM vuelos WHERE hora_salida = '16:45' AND origen = 'Bilbao (BIO)');

INSERT INTO vuelos (hora_salida, origen, hora_llegada, destino) 
SELECT '20:20', 'Málaga (AGP)', '21:35', 'Lisboa (LIS)'
WHERE NOT EXISTS (SELECT 1 FROM vuelos WHERE hora_salida = '20:20' AND origen = 'Málaga (AGP)');
