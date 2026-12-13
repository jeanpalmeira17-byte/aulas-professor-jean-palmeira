global _start

section .data
    digito db '0', 10

section .text
_start:
    ; Exercício: some 4 e 5 e exiba o resultado.
    ; Solução: use add e some o código ASCII de '0' ao valor de 0 a 9.
    mov al, 4
    add al, 5
    add al, '0'
    mov [rel digito], al

    ; A chamada write envia o dígito e a quebra de linha ao terminal.
    mov eax, 1
    mov edi, 1
    lea rsi, [rel digito]
    mov edx, 2
    syscall

    mov eax, 60
    xor edi, edi
    syscall

; NASM em Linux x86-64:
; nasm -f elf64 desafio_do_total.asm -o desafio_do_total.o
; ld -o desafio_do_total desafio_do_total.o
; ./desafio_do_total

; Aula 2 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
