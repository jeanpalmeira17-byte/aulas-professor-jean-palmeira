# Exemplo: com convite 1 e ingresso 0, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
def pode_entrar(convite, ingresso):
    return convite == 1 or ingresso == 1

print(pode_entrar(1, 0))

# Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
