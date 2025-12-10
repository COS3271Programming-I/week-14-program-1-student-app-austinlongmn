import java.util.function.Consumer;

/// An action that can be run by the user when the user inputs a command
/// matching commandMatcher.
public class UserAction<T> {

  final String commandMatcher;
  final Consumer<T> action;

  public UserAction(String commandMatcher, Consumer<T> action) {
    this.commandMatcher = commandMatcher;
    this.action = action;
  }
}
