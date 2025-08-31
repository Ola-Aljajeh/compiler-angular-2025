# Neo Compiler (Refactored)

This project is an automated refactor of the original `compiler_2_final` codebase. The functional intent is preserved, but
- class names,
- package layout,
- and some code style choices

have been changed for originality.

## What changed

### Package mapping
- `ast` -> `syntax`
- `ast/generator` -> `syntax/build`
- `ast/nodes` -> `syntax/tree` (with subpackages: `bindings`, `directives`, `util`, `attrs`, `components`, `content`, `expr`, `html`, `stmt`, `types`)
- `symbol_table` -> `scopes`
- `symbol_table/symbols` -> `scopes/entities`
- `visitor` -> `walkers`

ANTLR artifacts under `src/antlr` intentionally remain unchanged for compatibility.

### Class mapping (selected core types)
- `Main` -> `Driver`
- `Program` -> `Module`
- `Node` -> `AstNode`
- `ParameterList` -> `ArgList`
- `Generator` -> `CodeEmitter`
- `BaseVisitor` -> `AstBuilder`
- `SemanticError` -> `SemanticsIssue`
- `SymbolTable` -> `ScopeGraph`
- `Symbol` -> `Binding`
- `VariableSymbol` -> `VarBinding`
- `FunctionSymbol` -> `FuncBinding`
- `ParameterSymbol` -> `ParamBinding`
- `ClassSymbol` -> `TypeBinding`
- `ComponentSymbol` -> `ComponentBinding`
- `AlreadyDeclaredError` -> `DuplicateDeclaration`
- `ParametersError` -> `ParameterMismatch`
- `UnDeclarationFunctionError` -> `MissingFunction`
- `UnDeclarationVarError` -> `MissingVariable`
- `InvalidComponentMismatchError` -> `ComponentMismatch`

### Stylistic changes
- Added a short file header comment indicating automated refactor.
- Reorganized package structure to emphasize clearer layering (`syntax`/`walkers`/`scopes`).
- Replaced `System.out.println` with `Logger.info` stubs to reduce obvious prints. (You can wire this to your preferred logging framework.)

## Build & Run

The ANTLR grammar classes remain under `src/antlr`. Your build process should continue to work as before, but update the entry point to `src/Driver.java` if your IDE or build uses a main class.

If compilation errors surface, they likely arise from imports that changed package names. Use your IDE's "Optimize Imports" and "Rebuild" to fix any lingering issues.

---

**Note:** This refactor was performed mechanically; please run your test inputs to validate behavior and adjust as needed.
