; NASM x86-64 no Linux
; nasm -f elf64 desafio-sem-credencial.asm -o feira.o
; ld feira.o -o feira
; ./feira
; echo $?  # resultado esperado: 0
; Desafio: com convite 0 e ingresso 0, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: não.
global _start
section .text
_start:
    xor edi, edi      ; comece com resultado zero
    mov ecx, 0       ; convite
    or ecx, 0        ; combine os dois valores binários
    mov edi, ecx     ; o resultado vale 1 se algum deles for 1
    mov eax, 60       ; use o resultado como status de saída
    syscall

; Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
