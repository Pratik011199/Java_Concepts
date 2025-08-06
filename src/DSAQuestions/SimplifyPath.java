package DSAQuestions;
import java.util.*;

    public class SimplifyPath {
        // Java implementation of optimized Approach 1
            // function to simplify a Unix - styled
            // absolute path
            static String simplify(String path)
            {

                // using vector in place of stack
                Vector<String> v = new Vector<String>();
                int n = path.length();
                String ans = "";
                for (int i = 0; i < n; i++) {
                    String dir = "";

                    // forming the current directory.
                    while (i < n && path.charAt(i) != '/') {
                        dir += path.charAt(i);
                        i++;
                    }

                    // if ".." , we pop.
                    if (dir.equals("..")) {
                        if (v.size() != 0)
                        {
                            v.remove(v.size() - 1);
                        }
                    }
                    else if (dir.equals(".") || dir.equals("")) {
                        // do nothing (added for better understanding.)
                    }
                    else {
                        // push the current directory into the vector.
                        v.add(dir);
                    }
                }

                // forming the ans
                for(String i : v) {
                    ans += "/" + i;
                }

                // vector is empty
                if (ans == "")
                    return "/";

                return ans;
            }

            public static void main(String[] args) {
                // absolute path which we have to simplify.
                String str = "/a/b/c/d../e/f./g";
                String res = simplify(str);
                System.out.print(res);
            }
        }



