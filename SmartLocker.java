//Q1. Smart Locker Permissions
//
//A gym locker system stores each member's permissions in a single int using bit flags: ENTER = 1, LOCK = 2, GUEST = 4, FREEZE = 8.
//
//Implement a class Permissions with static methods:
//int grant(int current, int flag)
//int revoke(int current, int flag)
//boolean has(int current, int flag)
//int toggle(int current, int flag)
//String describe(int current), which returns a string such as "ENTER|GUEST"
//
//Constraint: use only bitwise operators (|, &, ^, ~), with no if to modify the value.
//
//Sample run: start with 0, grant ENTER and GUEST, toggle LOCK, revoke ENTER, then print the description after each step.

public class SmartLocker {
 static int grant(int current, int flag){
  return current | flag;
 }
 static int revoke(int current, int flag){
  return ~flag & current;
 }
 static  boolean has(int current, int flag){
  if ((current & flag) != 0) {
  return  true;}
  else {
   return false;
  }
 }
 static int toggle(int current, int flag){
  return current ^ flag;
 }
 static String describe(int current){
  int ENTER = 1;
  int LOCK = 2;
  int GUEST = 4;
  int FREEZE = 8;
  String result = "";
  if (has(current , ENTER)){
   result = "ENTER";
  } if (has(current, LOCK)){
   result = result+"|LOCK";
  } if (has(current, GUEST)){
   result += "|GUEST";
  } if (has(current, FREEZE)){
   result += "|FREEZE";
  } return result;
 }
  public static void main(String[] args) {
  int current = 0;
  current = grant(5,2);
   System.out.println(describe(current));
   current = revoke(current,1);
   System.out.println(describe(current));
  }
}
