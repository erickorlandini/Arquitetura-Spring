package io.github.erickorlandini.arquiteturaspring.motadora.configuration;

import io.github.erickorlandini.arquiteturaspring.motadora.Motor;
import io.github.erickorlandini.arquiteturaspring.motadora.TipoMotor;
import io.github.erickorlandini.arquiteturaspring.motadora.api.Aspirado;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

@Configuration
public class MontadoraConfiguration {

  @Bean(name = "motorAspirado")
  @Scope("singleton")
  public Motor motorAspirado() {
    var motor = new Motor();
    motor.setCavalos(120);
    motor.setCilindros(4);
    motor.setModelo("XPTO-0");
    motor.setLitragem(2.0);
    motor.setTipo(TipoMotor.ASPIRADO);
    return motor;
  }

  @Bean(name = "motorEletrico")
  public Motor motorEletrico() {
    var motor = new Motor();
    motor.setCavalos(110);
    motor.setCilindros(4);
    motor.setModelo("TH-40");
    motor.setLitragem(2.0);
    motor.setTipo(TipoMotor.ELETRICO);
    return motor;
  }


  @Bean(name = "motorTurbo")
  public Motor motorTurbo() {
    var motor = new Motor();
    motor.setCavalos(180);
    motor.setCilindros(4);
    motor.setModelo("XPTO-0");
    motor.setLitragem(1.5);
    motor.setTipo(TipoMotor.TURBO);
    return motor;
  }
}
