package com.example.skilltree;
import java.util.HashSet;
import java.util.Set;
public class SkillTreeClientState {
 public static String classId=""; public static int points=0; public static final Set<String> unlocked=new HashSet<>();
 public static void set(String c,int p,String[] ids){classId=c;points=p;unlocked.clear();for(String id:ids)unlocked.add(id);}
}