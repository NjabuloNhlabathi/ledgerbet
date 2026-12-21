# CLI Mini-Ledger Design Notes

## Account
- Fields: (list the field names and Java types, e.g., id, name, accountType, ...)
- Account types: (what values go in your enum?)
- How balance works: (stored on Account, calculated from entries, or both? Why?)

## LedgerEntry
- Fields: (what connects it to an Account and a Transaction? What type for amount and direction?)
- Direction enum: (DEBIT / CREDIT)

## LedgerTransaction
- Fields: (id, description/reason, timestamp, list of entries, ...)

## Validation Rules
1. Rule 1: ...
2. Rule 2: ...
3. Rule 3: ...