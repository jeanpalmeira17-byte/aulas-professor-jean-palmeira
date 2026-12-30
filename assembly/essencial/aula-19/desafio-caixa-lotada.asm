; NASM x86-64 no Linux
; nasm -f elf64 desafio-caixa-lotada.asm -o caixa.o
; ld caixa.o -o caixa
; ./caixa
; echo $?  # resultado esperado: 0
; Desafio: compare 12 livros com o limite de 10.
global _start
section .text
_start:
    mov ecx, 12      ; quantidade de livros
    xor edi, edi     ; inicializa o resultado em zero
    cmp ecx, 10      ; compara quantidade e limite
    setle dil        ; grava 1 se for menor ou igual
    mov eax, 60      ; encerra com o resultado em edi
    syscall

; Aula 19 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/12/2026
