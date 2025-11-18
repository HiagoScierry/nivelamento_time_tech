# Usar uma imagem base com OpenJDK 17
FROM amazoncorretto:17-alpine-jdk

# Definir o diretório de trabalho dentro do container
WORKDIR /app

# Copiar todos os arquivos Java e os arquivos de dados
COPY *.java ./
COPY *.txt ./

# Compilar todos os arquivos Java
RUN javac *.java

# Definir o comando padrão para executar o programa
CMD ["java", "Main"]