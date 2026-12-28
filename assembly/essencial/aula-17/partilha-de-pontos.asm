; NASM x86-64 no Linux
; nasm -f elf64 partilha-de-pontos.asm -o pontos.o
; ld pontos.o -o pontos
; ./pontos
; echo $?  # resultado esperado: 6
global _start
section .text
_start:
    mov eax, 24      ; total de pontos
    xor edx, edx     ; zere a parte alta do dividendo
    mov ecx, 4       ; quantidade de jogadores
    div ecx          ; EAX recebe o quociente
    mov edi, eax     ; use o quociente como status de saída
    mov eax, 60
    syscall

; Aula 17 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
