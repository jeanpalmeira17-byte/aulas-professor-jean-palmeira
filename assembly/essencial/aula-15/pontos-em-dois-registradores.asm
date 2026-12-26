; NASM x86-64 no Linux
; nasm -f elf64 pontos-em-dois-registradores.asm -o pontos.o
; ld pontos.o -o pontos
; ./pontos
; echo $?  # resultado esperado: 12

global _start
section .text
_start:
    mov edi, 7      ; pontos da primeira rodada
    mov ecx, 5      ; pontos da segunda rodada
    add edi, ecx    ; some os registradores e guarde o total em edi
    mov eax, 60     ; exit recebe o status em edi
    syscall

; Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 26/12/2026
