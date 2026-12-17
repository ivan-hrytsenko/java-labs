package workshop.task_2_1;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Set;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class DeveloperService {

    public static List<String> getLanguages(List<Developer> team) {
        return team.stream()
                .map(Developer::getLanguages)
                .flatMap(Set::stream)
                .collect(Collectors.toList());
    }


}
