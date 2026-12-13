global _start

section .data
    resultado db '0', 10

section .text
_start:
    ; Some 2 e 3 em AL. O exemplo usa apenas resultados de um dígito.
    mov al, 2
    add al, 3
    add al, '0'
    mov [rel resultado], al

    ; Imprima o dígito e a quebra de linha no terminal.
    mov eax, 1
    mov edi, 1
    lea rsi, [rel resultado]
    mov edx, 2
    syscall

    mov eax, 60
    xor edi, edi
    syscall

; NASM em Linux x86-64:
; nasm -f elf64 soma_de_fichas.asm -o soma_de_fichas.o
; ld -o soma_de_fichas soma_de_fichas.o
; ./soma_de_fichas

; Aula 2 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
