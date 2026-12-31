; NASM x86-64 no Linux
; nasm -f elf64 desafio-idade-minima.asm -o oficina.o
; ld oficina.o -o oficina
; ./oficina
; echo $?  # resultado esperado: 0
; Desafio: com 11 anos e 2 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
global _start
section .text
_start:
    xor edi, edi      ; comece com resultado zero
    mov ecx, 11       ; idade informada
    cmp ecx, 12
    jl fim            ; idade insuficiente encerra a verificação
    mov ecx, 2        ; vagas disponíveis
    cmp ecx, 0
    setg dil          ; grave 1 apenas quando houver vagas
fim:
    mov eax, 60       ; use o resultado como status de saída
    syscall

; Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
