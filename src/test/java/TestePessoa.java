import org.example.Pessoa;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestePessoa {

    @Test
    void shouldReturnTrue_whenNameIsNull() {
        Assertions.assertTrue(Pessoa.isNotNameInvalido(null));
    }

    @Test
    void shouldReturnTrue_whenNameIsEmpty() {
        Assertions.assertTrue(Pessoa.isNotNameInvalido(""));
    }

    @Test
    void shouldReturnTrue_whenNameIsBlank() {
        Assertions.assertTrue(Pessoa.isNotNameInvalido("    "));
    }

    @Test
    void shouldReturnFalse_whenNameIsValid() {
        Assertions.assertFalse(Pessoa.isNotNameInvalido("Antonio"));
    }

    @Test
    void shouldReturnFalse_whenNameIsValidWithSpaces() {
        Assertions.assertFalse(Pessoa.isNotNameInvalido(" A "));
    }

    @Test
    void shouldReturnTrue_whenAgeIsNull() {
        Assertions.assertTrue(Pessoa.isIdadeInvalida(null));
    }

    @Test
    void shouldReturnTrue_whenAgeIsNegative() {
        Assertions.assertTrue(Pessoa.isIdadeInvalida(-1));
    }

    @Test
    void shouldReturnTrue_whenAgeIsZero() {
        Assertions.assertTrue(Pessoa.isIdadeInvalida(0));
    }

    @Test
    void shouldReturnFalse_whenAgeIsOne() {
        Assertions.assertFalse(Pessoa.isIdadeInvalida(1));
    }

    @Test
    void shouldReturnFalse_whenAgeIsPositive() {
        Assertions.assertFalse(Pessoa.isIdadeInvalida(25));
    }
   //valor limite
   @Test
   void shouldReturnFalse_whenIdadeIs17() {
       Pessoa pessoa = new Pessoa("Lucas", 17);
       Assertions.assertFalse(pessoa.isMaiorDeIdade(), "Esperado false para idade 17 (abaixo do limite)");
   }

    @Test
    void shouldReturnTrue_whenIdadeIs18() {
        Pessoa pessoa = new Pessoa("Clara", 18);
        Assertions.assertTrue(pessoa.isMaiorDeIdade(), "Esperado true para idade 18 (limite)");
    }

    @Test
    void shouldReturnTrue_whenIdadeIs19() {
        Pessoa pessoa = new Pessoa("Rafael", 19);
        Assertions.assertTrue(pessoa.isMaiorDeIdade(), "Esperado true para idade 19 (acima do limite)");
    }
//Equivalencia
    @Test
    void shouldReturnFalse_whenIdadeIsFromMinorPartition() {
        Pessoa pessoa = new Pessoa("Joãozinho", 5);
        Assertions.assertFalse(pessoa.isMaiorDeIdade(), "Esperado false para menor de idade");
    }

    @Test
    void shouldReturnFalse_whenIdadeIsStillMinorPartition() {
        Pessoa pessoa = new Pessoa("Bruna", 17);
        Assertions.assertFalse(pessoa.isMaiorDeIdade(), "Esperado false para 17 anos (menor de idade)");
    }

    @Test
    void shouldReturnTrue_whenIdadeIsFromMajorPartition() {
        Pessoa pessoa = new Pessoa("Lucas", 45);
        Assertions.assertTrue(pessoa.isMaiorDeIdade(), "Esperado true para idade 45 (maior de idade)");
    }



}
