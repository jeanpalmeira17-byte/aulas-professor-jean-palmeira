global _start

section .data
    mensagem db "Ola, Assembly!", 10
    tamanho equ $ - mensagem

section .text
_start:
    ; No Linux x86-64, write (1) escreve no terminal (descritor 1).
    mov eax, 1
    mov edi, 1
    lea rsi, [rel mensagem]
    mov edx, tamanho
    syscall

    ; Encerre o programa com código 0, que indica sucesso.
    mov eax, 60
    xor edi, edi
    syscall

; Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
