; NASM x86-64 no Linux
; nasm -f elf64 fichas-restantes.asm -o fichas.o
; ld fichas.o -o fichas
; ./fichas
; echo $?  # resultado esperado: 2
global _start
section .text
_start:
    mov eax, 26      ; total de fichas
    xor edx, edx     ; zere a parte alta do dividendo
    mov ecx, 4       ; tamanho do grupo
    div ecx          ; EAX recebe o quociente e EDX recebe o resto
    mov edi, edx     ; use o resto como status de saída
    mov eax, 60
    syscall

; Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
