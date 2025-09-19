# Diagrama de Flujo - Evidencia 1

```mermaid
flowchart TD
  A[Inicio] --> B[Mostrar menú]
  B --> C{Opción elegida}
  C -->|1 Registrar| D[Agregar producto]
  C -->|2 Mostrar| E[Listar productos]
  C -->|3 Vender| F[Buscar y vender]
  C -->|4 Ventas| G[Mostrar ventas totales]
  C -->|0 Salir| Z[Fin]
  D --> B
  E --> B
  F --> B
  G --> B
