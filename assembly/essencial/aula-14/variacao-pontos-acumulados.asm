; NASM x86-64 no Linux
; nasm -f elf64 variacao-pontos-acumulados.asm -o etapa.o
; ld etapa.o -o etapa
; ./etapa
; echo $?  # resultado esperado: 10
; ECX controla as repetições e EDI guarda o resultado.
global _start
section .text
_start:
    mov edi, 0
    mov ecx, 4
repetir:
    add edi, ecx
    dec ecx          ; reduza a quantidade de etapas restantes
    jnz repetir      ; repita enquanto o contador for diferente de zero
    mov eax, 60      ; encerre o processo com o valor de EDI
    syscall

; Aula 14 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
