import java.util.ArrayList;

/// Defines all the actions the user can perform
class AvailableActions {

  public static <T extends Person> ArrayList<UserAction<T>> getPersonActions() {
    ArrayList<UserAction<T>> personActions = new ArrayList<>();
    personActions.add(
      new UserAction<T>(
        "get\\s+(first\\s+)?name",
        PersonDisplay::displayFirstName
      )
    );
    personActions.add(
      new UserAction<T>("set\\s+(first\\s+)?name", PersonInput::updateFirstName)
    );
    personActions.add(
      new UserAction<>("get\\s+last\\s+name", PersonDisplay::displayLastName)
    );
    personActions.add(
      new UserAction<>("get\\s+full\\s+name", PersonDisplay::displayFullName)
    );
    personActions.add(
      new UserAction<>("set\\s+last\\s+name", PersonInput::updateLastName)
    );
    personActions.add(
      new UserAction<>("get\\s+(gender|sex)", PersonDisplay::displayGender)
    );
    personActions.add(
      new UserAction<>("set\\s+(gender|sex)", PersonInput::updateGender)
    );
    personActions.add(
      new UserAction<>("get\\s+age", PersonDisplay::displayAge)
    );
    personActions.add(new UserAction<>("set\\s+age", PersonInput::updateAge));
    personActions.add(
      new UserAction<>("get\\s+weight", PersonDisplay::displayWeight)
    );
    personActions.add(
      new UserAction<>("set\\s+weight", PersonInput::updateWeight)
    );
    personActions.add(
      new UserAction<>("get\\s+height", PersonDisplay::displayHeight)
    );
    personActions.add(
      new UserAction<>("set\\s+height", PersonInput::updateHeight)
    );
    personActions.add(
      new UserAction<>(
        "get\\s+ethnic\\s+group",
        PersonDisplay::displayEthnicGroup
      )
    );
    personActions.add(
      new UserAction<>("set\\s+ethnic\\s+group", PersonInput::updateEthnicGroup)
    );
    personActions.add(
      new UserAction<>("get\\s+religion", PersonDisplay::displayReligion)
    );
    personActions.add(
      new UserAction<>("set\\s+religion", PersonInput::updateReligion)
    );
    personActions.add(
      new UserAction<T>("(say\\s+(a\\s+)?)?\\s+greeting", T::greeting)
    );
    personActions.add(new UserAction<>(".*prayer.*", T::sayPrayer));
    personActions.add(new UserAction<>(".*(nap|sleep).*", T::takeNap));
    personActions.add(new UserAction<>(".*eat.*", T::eat));

    return personActions;
  }

  public static <T extends Student> ArrayList<
    UserAction<T>
  > getStudentActions() {
    ArrayList<UserAction<T>> studentActions = getPersonActions();

    studentActions.add(
      new UserAction<>(
        "get\\s+class\\s+(rank|standing)",
        PersonDisplay::displayStudentClassRank
      )
    );
    studentActions.add(
      new UserAction<>(
        "set\\s+class\\s+(rank|standing)",
        PersonInput::updateClassRank
      )
    );
    studentActions.add(
      new UserAction<>("get\\s+major", PersonDisplay::displayStudentMajor)
    );
    studentActions.add(
      new UserAction<>("set\\s+major", PersonInput::updateMajor)
    );
    studentActions.add(
      new UserAction<>(
        "get\\s+(student\\s+)?email",
        PersonDisplay::displayStudentEmail
      )
    );
    studentActions.add(
      new UserAction<>(
        "set\\s+(student\\s+)?email",
        PersonInput::updateStudentEmail
      )
    );
    studentActions.add(
      new UserAction<>(
        "set\\s+(student\\s+)?email",
        PersonInput::updateStudentEmail
      )
    );

    studentActions.add(new UserAction<>(".*class.*", T::goToClass));

    return studentActions;
  }
}
