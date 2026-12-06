

package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class NameManager {

    private List<String> names = new ArrayList<>();

    public void addName(String name) {
        if (name != null) {
            names.add(name);
        }
    }

    /**
     * Returns an unmodifiable view of the stored names.
     *
     * @return list of currently stored names
     */
    public List<String> getNames() {
        return Collections.unmodifiableList(names);
    }

    public void printNames() {
        System.out.println("\nNames List is as follows : \n--------------------------\n");

        for (String name : names) {
            System.out.println(name);
        }
    }

    public void removeLongNames() {
        Iterator<String> iterator = names.iterator();

        while (iterator.hasNext()) {
            String name = iterator.next();

            if (name.length() > 15) {
                iterator.remove();
            }
        }
    }
}
