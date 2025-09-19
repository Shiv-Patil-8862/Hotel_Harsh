# TODO: Modify Order Reference Generation to be Per Hotel

## Tasks
- [x] Modify OrderServiceImpl#createOrder to generate orderReference using hotel-specific key (e.g., "ORD-{hotelId}")
- [x] Verify that orderReference is 6 digits with leading zeros
- [x] Ensure previous functionality is preserved (no breaking changes)
- [x] Test order creation for multiple hotels to confirm sequences are separate

## Completed
- [x] Analyze current orderReference generation logic
- [x] Understand SequenceGeneratorService and entity
- [x] Brainstorm plan for per-hotel sequences
- [x] Get user confirmation for plan
