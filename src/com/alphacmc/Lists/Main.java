package com.alphacmc.Lists;
import java.util.*;

public class Main {
private String name;
public Main(String name) { this.name = name; }
public String getName() { return this.name; }

public static void main(String[] args) {

ArrayList<String> names = new ArrayList<String>();
 names.add("斎藤");
 names.add("鈴木");

 Iterator<String> it = names.iterator();
 while (it.hasNext()) {
 String e = it.next();
 System.out.println(e);
 }
Map<String, Integer> prefs = new HashMap<String, Integer>();
  prefs.put("斎藤",3);
 prefs.put("鈴木",7);

 for (String key : prefs.keySet()) {
 int value = prefs.get(key);
 System.out.println(key + "が倒した敵の数は、" + value);
 }
}
}
