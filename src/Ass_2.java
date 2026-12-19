String[] words = scanner.nextLine().split(" "); if (words[0].equals("put")) {
int size = Integer.parseInt(words[2]); // create a Student and give it a locker
// {"put", "Aliya", "15"}
// 15 (crashes on "abc": check it first)
}