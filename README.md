# Mario Kart Park
¡Bienvenido al control de flujo de Renta de karts en nuestro parque!
No olvide las reglas del lugar:
- Cada kart tiene un número, un tipo y un estado: libre o en uso. Ej. "Kart 21 de tipo Adulto en uso"
- Tenemos 3 tipos: 200 (Infantil), 300 (Adulto) y 400 (Doble) por hora.
- Un socio puede rentar hasta dos horas. Un visitante puede rentar hasta una hora.
- Una renta tiene un usuario y entre uno y tres karts. Cada kart tiene sus propias horas, y esas
horas no pueden pasar del máximo del usuario.
- No se puede rentar un kart mientras está en uso.
- El costo de una renta es la sumatoria, para cada kart, de su tarifa por hora multiplicada por sus horas.
- Los socios tienen un descuento del 10 por ciento sobre el costo total. Los visitantes no tienen
descuento.
- El sistema lleva un contador de cuántas rentas se han hecho en total.
