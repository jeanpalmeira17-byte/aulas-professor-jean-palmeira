; NASM x86-64 no Linux
; nasm -f elf64 desafio-muda-pequena.asm -o limite.o
; ld limite.o -o limite
; ./limite
; echo $?  # 1, pois 19 é menor que 20

; Desafio: compare 19 cm ao limite de 20 cm.
; A solução usa setl e retorna o status 1.
global _start
section .text
_start:
    mov ecx, 19       ; altura fictícia
    xor edi, edi      ; inicializa o resultado em zero
    cmp ecx, 20       ; compara altura e limite
    setl dil          ; escreve 1 se a altura for menor (comparação com sinal)
    mov eax, 60       ; encerra o processo Linux
    syscall

; Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
