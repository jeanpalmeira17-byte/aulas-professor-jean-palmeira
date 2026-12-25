; NASM x86-64 no Linux
; nasm -f elf64 desafio-contagem-regressiva.asm -o etapa.o
; ld etapa.o -o etapa
; ./etapa
; echo $?  # resultado esperado: 0
; Desafio: repita a operação cinco vezes. ECX controla as repetições e EDI guarda o resultado.
global _start
section .text
_start:
    mov edi, 5
    mov ecx, 5
repetir:
    dec edi
    dec ecx          ; reduza a quantidade de etapas restantes
    jnz repetir      ; repita enquanto o contador for diferente de zero
    mov eax, 60      ; encerre o processo com o valor de EDI
    syscall

; Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
