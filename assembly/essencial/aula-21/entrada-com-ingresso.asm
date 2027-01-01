; NASM x86-64 no Linux
; nasm -f elf64 entrada-com-ingresso.asm -o feira.o
; ld feira.o -o feira
; ./feira
; echo $?  # resultado esperado: 1
; Variação: com convite 0 e ingresso 1, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
global _start
section .text
_start:
    xor edi, edi      ; comece com resultado zero
    mov ecx, 0       ; convite
    or ecx, 1        ; combine os dois valores binários
    mov edi, ecx     ; o resultado vale 1 se algum deles for 1
    mov eax, 60       ; use o resultado como status de saída
    syscall

; Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
