import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class UserActionTransformer<T>
  implements InputUtils.InputTransformer<Consumer<T>> {

  private final ArrayList<UserAction<T>> actions;

  UserActionTransformer(ArrayList<UserAction<T>> actions) {
    this.actions = actions;
  }

  @Override
  public Consumer<T> transform(String userInput)
    throws InputUtils.InvalidInputException {
    if (userInput.matches("[Qq]uit")) {
      return null;
    }

    for (UserAction<T> action : actions) {
      Pattern regexPattern = Pattern.compile(
        action.commandMatcher,
        Pattern.CASE_INSENSITIVE
      );
      Matcher matcher = regexPattern.matcher(userInput);

      if (matcher.matches()) {
        return action.action;
      }
    }

    throw new InputUtils.InvalidInputException(
      "You must enter a valid command. Try saying \"get <attribute name>\""
    );
  }
}

class Main {

  static InputUtils inputUtils = new InputUtils();
  static PersonInput personInput;

  public static void main(String[] args) {
    try {
      PersonInput.registerInputUtils(inputUtils);
      Student firstPerson = PersonInput.createStudent();

      var studentActions = AvailableActions.getStudentActions();

      Consumer<Student> action;
      UserActionTransformer<Student> transformer = new UserActionTransformer<>(
        studentActions
      );
      System.out.format(
        "%s has been successfully registered. Type \"get <attribute name>\" to get information or \"set <attribute name>\" to update data. You can also have %s perform various actions such as eating, going to class, etc.\n",
        firstPerson.firstName,
        firstPerson.firstName
      );

      while (
        (action = inputUtils.getUserInput(
            String.format("> ", firstPerson.firstName),
            transformer
          )) !=
        null
      ) {
        action.accept(firstPerson);
      }
    } finally {
      inputUtils.close();
    }
  }
}
