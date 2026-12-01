# language: es
@authentication
Característica: Autenticación en SauceDemo
  Como cliente de la tienda
  Quiero iniciar y cerrar sesión
  Para acceder de forma segura al catálogo de productos

  Antecedentes:
    Dado que Ana abre la página de inicio de sesión

  @smoke
  Escenario: Inicio de sesión exitoso con un usuario estándar
    Cuando Ana inicia sesión con el usuario "standard_user" y la contraseña correcta
    Entonces Ana ve la página de productos

  Escenario: Usuario bloqueado no puede ingresar
    Cuando Ana inicia sesión con el usuario "locked_out_user" y la contraseña correcta
    Entonces Ana ve el mensaje de error "Sorry, this user has been locked out."

  Esquema del escenario: Credenciales inválidas muestran un mensaje de error
    Cuando Ana inicia sesión con el usuario "<usuario>" y la contraseña "<contrasena>"
    Entonces Ana ve el mensaje de error "<mensaje>"

    Ejemplos:
      | usuario       | contrasena   | mensaje                                                     |
      | standard_user | clave_mala   | Username and password do not match any user in this service |
      | usuario_falso | secret_sauce | Username and password do not match any user in this service |
      | standard_user |              | Password is required                                        |
      |               | secret_sauce | Username is required                                        |

  @smoke
  Escenario: Cierre de sesión devuelve al formulario de login
    Dado que Ana inició sesión con el usuario "standard_user"
    Cuando Ana cierra la sesión
    Entonces Ana regresa a la página de inicio de sesión
