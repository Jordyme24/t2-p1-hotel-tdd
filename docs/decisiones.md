# Decisiones de dominio
1. Orden de validación: primero campos en blanco, luego habitación, cliente y fecha.
2. Campo en blanco: valor null o con solo espacios (incluye una fecha null).
3. Habitación válida: exactamente 3 caracteres; el primero es 1, 2 o 3 y los otros dos son dígitos.
4. Cliente válido: al menos 4 caracteres alfabéticos (letras, incluidas tildes y ñ).
5. Fecha válida: estrictamente posterior a la fecha actual.