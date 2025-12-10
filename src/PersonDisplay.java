/// Contains wrapper methods to format various person details and print them to
/// STDOUT
public class PersonDisplay {

  private static <T> void displayAttr(Person person, T attr, String attrName) {
    System.out.format(
      "%s's %s is %s.\n",
      person.firstName == null ? "the person" : person.firstName,
      attrName,
      attr.toString()
    );
  }

  private static void displayPoundsAttr(
    Person person,
    float attr,
    String attrName
  ) {
    displayAttr(person, String.format("%.2f lbs", attr), attrName);
  }

  private static void displayInchesAttr(
    Person person,
    float attr,
    String attrName
  ) {
    displayAttr(person, String.format("%.2f in", attr), attrName);
  }

  public static void displayFirstName(Person person) {
    displayAttr(person, person.firstName, "first name");
  }

  public static void displayLastName(Person person) {
    displayAttr(person, person.lastName, "last name");
  }

  public static void displayFullName(Person person) {
    displayAttr(person, person.getName(), "full name");
  }

  public static void displayGender(Person person) {
    displayAttr(
      person,
      person.gender == Gender.MALE ? "male" : "female",
      "gender"
    );
  }

  public static void displayAge(Person person) {
    displayAttr(person, person.age, "age");
  }

  public static void displayWeight(Person person) {
    displayPoundsAttr(person, person.weight, "weight");
  }

  public static void displayHeight(Person person) {
    displayInchesAttr(person, person.height, "height");
  }

  public static void displayEthnicGroup(Person person) {
    displayAttr(person, person.ethnicGroup, "ethnic group");
  }

  public static void displayReligion(Person person) {
    displayAttr(person, person.religion, "religion");
  }

  public static void displayStudentEmail(Student student) {
    displayAttr(student, student.getStudentEmail(), "student email");
  }

  public static void displayStudentClassRank(Student student) {
    displayAttr(student, student.getClassRank(), "class rank");
  }

  public static void displayStudentMajor(Student student) {
    displayAttr(student, student.getMajor(), "major");
  }
}
