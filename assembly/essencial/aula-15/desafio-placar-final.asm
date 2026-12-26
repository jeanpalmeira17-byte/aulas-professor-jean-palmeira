; NASM x86-64 no Linux
; nasm -f elf64 desafio-placar-final.asm -o pontos.o
; ld pontos.o -o pontos
; ./pontos
; echo $?  # resultado esperado: 13

; Desafio: some 9 e 4 pontos. A solução deve mostrar 13.
global _start
section .text
_start:
    mov edi, 9      ; pontos da primeira rodada
    mov ecx, 4      ; pontos da segunda rodada
    add edi, ecx    ; some os registradores e guarde o total em edi
    mov eax, 60     ; exit recebe o status em edi
    syscall

; Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 26/12/2026
