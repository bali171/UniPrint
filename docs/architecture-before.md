# Исходная архитектура UniPrint

```mermaid
flowchart TD
    Main --> PrintService
    PrintService --> Validation
    PrintService --> PriceCalculation
    PrintService --> History
    PrintService --> ConsoleOutput