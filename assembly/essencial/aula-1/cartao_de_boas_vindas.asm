global _start

section .data
    cartao db "Bem-vinda, Ana!", 10
    tamanho equ $ - cartao

section .text
_start:
    ; RSI aponta para o texto e EDX informa a quantidade de bytes.
    mov eax, 1
    mov edi, 1
    lea rsi, [rel cartao]
    mov edx, tamanho
    syscall

    ; Encerre o programa com código 0, que indica sucesso.
    mov eax, 60
    xor edi, edi
    syscall

; Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
