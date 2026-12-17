; NASM x86-64 no Linux
; nasm -f elf64 quatro-grupos-de-tres.asm -o grupos.o
; ld grupos.o -o grupos
; ./grupos
; echo $?  # resultado esperado: 12

global _start
section .text
_start:
    mov edi, 4       ; guarda a quantidade de grupos
    imul edi, edi, 3 ; calcula o produto e mantém o resultado em edi
    mov eax, 60      ; exit usa edi como status de saída
    syscall

; Aula 6 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
