## Instruction poyur compiler et executer le code 

## 1ere etape: Se placer dans le repertoire ~/coo/coo_suresh_amoudi$ et compiler le code :


  javac -d classes $(find src/main/java -name "*.java")

## 2eme etape executer le code (dans le meme repertoire):

  java -cp classes app.Velib

## Une fois fini nous pouvons supprimer les classes avec la commande :

  rm -r classes