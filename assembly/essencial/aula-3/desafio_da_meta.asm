global _start
section .data
    resultado db '0', 10

section .text
_start:
    ; Exercício: descubra se 2 fichas atingem a meta de 3.
    ; Solução: CMP compara inteiros sem sinal e SETAE grava 0 neste caso.
    mov eax, 2
    cmp eax, 3
    setae al
    add al, '0'
    mov [rel resultado], al

    ; Escreva o resultado como um dígito e uma quebra de linha.
    mov eax, 1
    mov edi, 1
    lea rsi, [rel resultado]
    mov edx, 2
    syscall

    mov eax, 60
    xor edi, edi
    syscall

; NASM no Linux x86-64:
; nasm -f elf64 desafio_da_meta.asm -o desafio_da_meta.o
; ld -o desafio_da_meta desafio_da_meta.o
; ./desafio_da_meta

; Aula 3 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
