import java.util.ArrayList;
import java.util.List;

public class TipCalculator3 {


        public List<String> addPerson(List<String> names, String name) {
            List<String> updated = new ArrayList<>(names);
            updated.add(name);
            return updated;
        }
        public List<String> getNames(List<String> names) {
            return  names;
        }
        public int getTipPercentage(List<String> names) {
            if(names.size() > 5) {
                return 20;
            }
            else if(names.size() > 0) {
                return 10;
            }
            else return 0;
        }
        List<String> list1 = new ArrayList<>();
}
