package io.github.erickorlandini.arquiteturaspring;

import io.github.erickorlandini.arquiteturaspring.todos.TodoEntity;
import io.github.erickorlandini.arquiteturaspring.todos.TodoValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

// singleton
@Component
@Scope(BeanDefinition.SCOPE_SINGLETON)
//@Scope(WebApplicationContext.SCOPE_APPLICATION)
//@Scope("request")
//@Scope("session")
//@Scope("application")
public class BeanGerenciado {

  @Autowired
  private TodoValidator validator; // Injeção feita automatica com a notação @Autowired

  @Autowired
  public BeanGerenciado(TodoValidator validator) { // Injeção via construtor os parametros são obrigatórios
    this.validator = validator;
  }

  private void utilizar() {
    var todo = new TodoEntity();
    validator.validar(todo);
  }

  @Autowired
  public void setValidator(TodoValidator validator) { // Injeção via set pode ser mudado sem a obrigatoriedade dos parametros
    this.validator = validator;
  }
}
