global _start

section .data
    resultado db '0', 10

section .text
_start:
    ; Para inteiros sem sinal, SETAE grava 1 se EAX for maior ou igual.
    ; Compare 3 com 3 para observar o caso da igualdade.
    mov eax, 3
    cmp eax, 3
    setae al
    add al, '0'
    mov [rel resultado], al

    ; Escreva o resultado no terminal.
    mov eax, 1
    mov edi, 1
    lea rsi, [rel resultado]
    mov edx, 2
    syscall

    mov eax, 60
    xor edi, edi
    syscall

; NASM no Linux x86-64:
; nasm -f elf64 limiar_exato.asm -o limiar_exato.o
; ld -o limiar_exato limiar_exato.o
; ./limiar_exato

; Aula 3 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
