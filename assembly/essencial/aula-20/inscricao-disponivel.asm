; NASM x86-64 no Linux
; nasm -f elf64 inscricao-disponivel.asm -o oficina.o
; ld oficina.o -o oficina
; ./oficina
; echo $?  # resultado esperado: 1
; Exemplo: com 14 anos e 3 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
global _start
section .text
_start:
    xor edi, edi      ; comece com resultado zero
    mov ecx, 14       ; idade informada
    cmp ecx, 12
    jl fim            ; idade insuficiente encerra a verificação
    mov ecx, 3        ; vagas disponíveis
    cmp ecx, 0
    setg dil          ; grave 1 apenas quando houver vagas
fim:
    mov eax, 60       ; use o resultado como status de saída
    syscall

; Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
