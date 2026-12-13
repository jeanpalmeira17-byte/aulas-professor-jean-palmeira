global _start

section .data
    resultado db '0', 10

section .text
_start:
    ; Subtraia 2 de 7. O resultado cabe em um dígito.
    mov al, 7
    sub al, 2
    add al, '0'
    mov [rel resultado], al

    ; Escreva no terminal o dígito ASCII e a quebra de linha.
    mov eax, 1
    mov edi, 1
    lea rsi, [rel resultado]
    mov edx, 2
    syscall

    mov eax, 60
    xor edi, edi
    syscall

; Monte e execute no Linux x86-64:
; nasm -f elf64 fichas_restantes.asm -o fichas_restantes.o
; ld -o fichas_restantes fichas_restantes.o
; ./fichas_restantes

; Aula 2 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
