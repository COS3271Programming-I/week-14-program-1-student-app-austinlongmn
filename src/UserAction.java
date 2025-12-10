import java.util.function.Consumer;

public class UserAction<T> {

  final String commandMatcher;
  final Consumer<T> action;

  public UserAction(String commandMatcher, Consumer<T> action) {
    this.commandMatcher = commandMatcher;
    this.action = action;
  }
}
