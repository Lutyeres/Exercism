class Bob {

    String hey(String input) {
        input = input.trim();

        
        boolean ehSilencio = input.isEmpty();
        boolean ehPergunta = input.endsWith("?");
        boolean temLetra = input.matches(".*[a-zA-Z].*");
        boolean taGritando = temLetra && input.equals(input.toUpperCase());

        if (ehPergunta && taGritando) {
            return "Calm down, I know what I'm doing!";
        } else if (taGritando) {
            return "Whoa, chill out!";
        } else if (ehPergunta) {
            return "Sure.";
        } else if (ehSilencio) {
            return "Fine. Be that way!";
        } else {
            return "Whatever.";
        }

    }

}