```markdown
# Улучшенная архитектура UniPrint

```mermaid
flowchart TD
    Main --> PrintService
    Main --> ConsoleOutput
    PrintService --> Validation
    PrintService --> PriceCalculation
    PrintService --> PrintOrder
    PrintService --> History
    PrintOrder --> PrintType
    PrintOrder --> CustomerType