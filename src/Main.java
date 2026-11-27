//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(String[] args) throws IOException {

    Scanner scanner = new Scanner(System.in);
    String i = "1";

    while (i.equals("1") || i.equals("2")) {

        System.out.println("\n1_ Para buscar um cliente\n2_ Para encerrar o programa");
        i = scanner.nextLine();

        if (i.equals("1")) {

            System.out.println("\nDigite o id para buscar o cadastro");
            Cadastro cadastroBuscado = buscarCadastro(scanner.nextLine());

            if (Objects.nonNull(cadastroBuscado))
                System.out.println("\nDados do cadastro: " + cadastroBuscado);
            else
                System.out.println("\nCadastro não encontrado.");

        } else if (i.equals("2")) {

            System.out.println("\nPrograma encerrado.");
            break;

        }

    }

}

public Cadastro buscarCadastro(String id) throws IOException {

    BufferedReader reader = null;

    try {

        reader = new BufferedReader(new FileReader(Caminho.caminhoArquivo));
        String linha = reader.readLine();

        while (linha != null) {
            if (linha.substring(0, linha.indexOf("|")).equals(id))
                return converterObjeto(linha);

            linha = reader.readLine();

        }


    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        reader.close();
    }

    return null;

}

private Cadastro converterObjeto(String linha) throws IllegalAccessException {

    String[] atributos = linha.split("\\|");
    Cadastro cadastroDoArquivo = new Cadastro(null, null, null);

    Field[] fields = Cadastro.class.getDeclaredFields();

    for (int i = 0; i < fields.length; i++) {

        fields[i].setAccessible(true);
        fields[i].set(cadastroDoArquivo, atributos[i]);

    }

    return cadastroDoArquivo;

}
