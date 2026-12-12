# Aula 1 Essencial — Código — Assembly

Os exemplos usam NASM e Linux x86-64. Eles apresentam texto em memória, registradores de argumentos, escrita no terminal e encerramento do programa. Os textos usam caracteres ASCII para facilitar a contagem de bytes.

- [ola_assembly.asm](ola_assembly.asm)
- [cartao_de_boas_vindas.asm](cartao_de_boas_vindas.asm)
- [duas_linhas.asm](duas_linhas.asm)
- [desafio_do_bilhete.asm](desafio_do_bilhete.asm)

Para montar e executar o primeiro exemplo com NASM e o linker do Linux:

```bash
nasm -f elf64 ola_assembly.asm -o ola_assembly.o
ld -o ola_assembly ola_assembly.o
./ola_assembly
```
