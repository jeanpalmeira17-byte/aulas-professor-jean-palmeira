global _start

section .data
    resultado db '0', 10

section .text
_start:
    ; CMP ajusta os indicadores da comparação sem alterar o número em EAX.
    mov eax, 5
    cmp eax, 3
    ; SETAE grava 1 quando o primeiro inteiro sem sinal é maior ou igual.
    setae al
    add al, '0'
    mov [rel resultado], al

    ; Escreva o dígito e a quebra de linha na saída padrão.
    mov eax, 1
    mov edi, 1
    lea rsi, [rel resultado]
    mov edx, 2
    syscall

    mov eax, 60
    xor edi, edi
    syscall

; NASM no Linux x86-64:
; nasm -f elf64 comparacao_de_fichas.asm -o comparacao_de_fichas.o
; ld -o comparacao_de_fichas comparacao_de_fichas.o
; ./comparacao_de_fichas

; Aula 3 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
