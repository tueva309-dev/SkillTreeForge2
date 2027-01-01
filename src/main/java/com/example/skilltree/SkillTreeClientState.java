package com.example.skilltree;
import java.util.HashSet;
import java.util.Set;
public class SkillTreeClientState {
 public static String classId="", subclassId=""; public static int points=0; public static boolean abilitiesEnabled=true; public static final Set<String> unlocked=new HashSet<>();
 public static void set(String c,String sub,int p,String[] ids,boolean enabled){classId=c;subclassId=sub;points=p;abilitiesEnabled=enabled;unlocked.clear();for(String id:ids)unlocked.add(id);}
}
