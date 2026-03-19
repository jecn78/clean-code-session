package exercises.formatting;
import java.util.List;import java.util.ArrayList;
public class ReportPrinter{
public List<String> build(List<String> names){List<String> result=new ArrayList<>();for(String n:names){if(n!=null){String trimmed=n.trim();if(!trimmed.isEmpty()){result.add("USER:"+trimmed.toUpperCase());}}}return result;}
public void print(List<String> names){List<String> r=build(names);for(String x:r){System.out.println(x);}}}

/*
 * EXERCISE
 * Reformat this file so it is easy to scan.
 *
 * Goals:
 * - Proper indentation
 * - Imports and spacing cleaned up
 * - Small visual blocks
 * - Optional: rename methods for better readability
 */
