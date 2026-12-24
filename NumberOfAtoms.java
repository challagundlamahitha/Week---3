
import java.util.*;

class NumberOfAtoms {
    public String countOfAtoms(String formula) {
        Stack<Map<String, Integer>> stack = new Stack<>();

        stack.push(new HashMap<>());

        int i = 0;
        int n = formula.length();

        while (i < n) {
            char ch = formula.charAt(i);

            // Start a new group
            if (ch == '(') {
                stack.push(new HashMap<>());
                i++;
            }

            // End of a group
            else if (ch == ')') {
                Map<String, Integer> group = stack.pop();
                i++;

                int multiplier = 0;

                // Read multiplier after ')'
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    multiplier = multiplier * 10
                              + (formula.charAt(i) - '0');
                    i++;
                }

                if (multiplier == 0) {
                    multiplier = 1;
                }

                // Merge multiplied group into parent
                Map<String, Integer> parent = stack.peek();

                for (String atom : group.keySet()) {
                    int count = group.get(atom) * multiplier;

                    parent.put(
                        atom,
                        parent.getOrDefault(atom, 0) + count
                    );
                }
            }

            // Read atom name and its count
            else {
                StringBuilder atom = new StringBuilder();

                // First character is uppercase
                atom.append(formula.charAt(i));
                i++;

                // Remaining characters are lowercase
                while (i < n &&
                       Character.isLowerCase(formula.charAt(i))) {
                    atom.append(formula.charAt(i));
                    i++;
                }

                String atomName = atom.toString();

                int count = 0;

                // Read atom count
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    count = count * 10
                            + (formula.charAt(i) - '0');
                    i++;
                }

                if (count == 0) {
                    count = 1;
                }

                Map<String, Integer> current = stack.peek();

                current.put(
                    atomName,
                    current.getOrDefault(atomName, 0) + count
                );
            }
        }

        // Sort atom names alphabetically
        Map<String, Integer> result = stack.pop();

        List<String> atoms = new ArrayList<>(result.keySet());
        Collections.sort(atoms);

        StringBuilder answer = new StringBuilder();

        for (String atom : atoms) {
            answer.append(atom);

            int count = result.get(atom);

            if (count > 1) {
                answer.append(count);
            }
        }

        return answer.toString();
    }
}
