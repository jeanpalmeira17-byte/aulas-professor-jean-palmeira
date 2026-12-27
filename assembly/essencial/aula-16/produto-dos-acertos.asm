; NASM x86-64 no Linux
; nasm -f elf64 produto-dos-acertos.asm -o pontos.o
; ld pontos.o -o pontos
; ./pontos
; echo $?  # resultado esperado: 12

global _start
section .text
_start:
    mov edi, 4       ; número de acertos
    mov ecx, 3       ; pontos por acerto
    imul edi, ecx    ; guarde o produto em edi
    mov eax, 60      ; encerre com o resultado como status
    syscall

; Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 27/12/2026
