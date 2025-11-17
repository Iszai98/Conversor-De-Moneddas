💱 Conversor de Monedas 

Un conversor de monedas en *Java* que utiliza la API de [ExchangeRate](https://www.exchangerate-api.com/) para obtener tasas de cambio en tiempo real.  
Este proyecto fue desarrollado como parte del *Challenge de Alura Latam*.

📌 Características
- Conversión desde **USD** a varias monedas (ARS, BRL, MXN, EUR).
- Consumo de una API externa con tasas actualizadas.
- Menú interactivo en consola.
- Código organizado en **particiones** (servicio, modelo, interfaz).

---
🛠️ Herramientas utilizadas
- **Java 17+**
- **IntelliJ IDEA** como IDE
- **Gson** para parsear JSON
- **ExchangeRate API** para obtener tasas de cambio

---

📂 Estructura del proyecto
src/ 
├── Main.java 
├── service/ 
│ └── ExchangeRateService.java 
├── model/
│ └── ConversionResult.java 
└── ui/ 
└── Menu.java

Proyecto realizado por Isazai98
