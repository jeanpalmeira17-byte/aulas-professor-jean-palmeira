; NASM x86-64 no Linux
; nasm -f elf64 cinco-grupos-de-quatro.asm -o grupos.o
; ld grupos.o -o grupos
; ./grupos
; echo $?  # resultado esperado: 20

global _start
section .text
_start:
    mov edi, 5       ; guarda a quantidade de grupos
    imul edi, edi, 4 ; calcula o produto e mantém o resultado em edi
    mov eax, 60      ; exit usa edi como status de saída
    syscall

; Aula 6 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
