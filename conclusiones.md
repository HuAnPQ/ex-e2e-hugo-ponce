# ✍️ Conclusiones del Ejercicio de Pruebas: SauceDemo

## 📅 Período de Ejecución

* **Inicio:** 07/10/2025
* **Fin:** 13/10/2025
* **Ambiente de Prueba:** Test

---

## 📊 Resumen Ejecutivo de Pruebas Automatizadas

El ciclo se ejecutó sobre la *suite* del ejercicio SauceDemo.

| Métrica                            | Valor       |
|:-----------------------------------|:------------|
| **Total de Escenarios Ejecutados** | 6           |
| **Escenarios Exitosos (Pass)**     | 6           |
| **Escenarios Fallidos (Fail)**     | 0           |
| **Porcentaje de Éxito**            | 100.0%      |
| **Tiempo Total de Ejecución**      | 37 segundos |

---

## 💡 Conclusiones y Recomendaciones

### 🧪 Conclusiones del Ciclo

* **Estabilidad General:** El portal de compras de Swag Labs demostró una **buena estabilidad** durante las pruebas. Se validó exitosamente el flujo de compra en múltiples escenarios, agregando dos productos distintos al carrito y completando la transacción sin errores. Además, se verificó que el carrito contuviera exactamente dos artículos antes de proceder con la confirmación de compra.

* **Interfaz de Usuario:** La interfaz del sitio es **intuitiva y funcional**, lo que facilita la automatización de pruebas. Los elementos están bien definidos y poseen identificadores claros, lo que permite una implementación rápida y confiable de scripts de prueba.

### 🔍 Hallazgos Relevantes

* **Identificadores consistentes y bien definidos:** Los elementos de la interfaz cuentan con atributos `data-test` estables y descriptivos, lo que facilita la localización de componentes durante la automatización.

* **Flujo de compra funcional:** El proceso de autenticación, selección de productos, visualización del carrito y finalización de la compra se ejecuta correctamente en los escenarios evaluados, sin errores visibles en la interfaz ni en la lógica de negocio.

* **Validación de productos en el carrito:** Se identificó que los productos agregados al carrito pueden ser validados mediante su nombre visible en el DOM, y también mediante el conteo de elementos, lo que permite múltiples enfoques de verificación.

* **Dependencia de nombres de productos:** Algunos identificadores CSS están basados en el nombre del producto, lo que puede generar fragilidad si los nombres cambian. Se recomienda considerar una estrategia de localización más robusta si se espera variabilidad en los datos.

* **Escalabilidad de datos de prueba:** El uso de `Scenario Outline` con tablas de ejemplos permite probar múltiples combinaciones de productos. Sin embargo, se planea una integración con archivos externos como CSV aún no implementada, lo que mejorara la escalabilidad en pruebas masivas.

### ✅ Recomendaciones

* **Ampliar Cobertura de Pruebas:** Se sugiere incluir escenarios adicionales que contemplen compras con más de dos productos, productos repetidos, y casos límite como carritos vacíos o datos incompletos en el formulario de compra.

* **Validaciones Dinámicas:** Incorporar validaciones que verifiquen dinámicamente los nombres y cantidades de productos en el carrito, para asegurar que coincidan con los datos ingresados en cada escenario.

* **Pruebas de Rendimiento:** Evaluar el comportamiento del portal bajo carga, simulando múltiples usuarios concurrentes, para validar su desempeño en condiciones de alta demanda.

* **Validaciones negativas:** Incluir escenarios que validen comportamientos ante datos inválidos, carritos vacíos o interrupciones en el flujo de compra, lo cual representa una oportunidad para fortalecer la cobertura.