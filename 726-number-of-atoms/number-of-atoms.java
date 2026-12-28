class Solution {
    public String countOfAtoms(String formula) {

        Stack<Integer> st = new Stack<>();
        ArrayList<String> atoms = new ArrayList<>();
        ArrayList<Integer> counts = new ArrayList<>();

        int i = 0;

        while (i < formula.length()) {

            char ch = formula.charAt(i);

            if (ch == '(') {
                st.push(atoms.size());
                i++;
            }

            else if (ch == ')') {

                i++;

                int num = 0;

                while (i < formula.length() &&
                       Character.isDigit(formula.charAt(i))) {

                    num = num * 10 + (formula.charAt(i) - '0');
                    i++;
                }

                if (num == 0) num = 1;

                int start = st.pop();

                for (int j = start; j < atoms.size(); j++) {
                    counts.set(j, counts.get(j) * num);
                }
            }

            else {

                String atom = "";

                atom += ch;
                i++;

                while (i < formula.length() &&
                       Character.isLowerCase(formula.charAt(i))) {

                    atom += formula.charAt(i);
                    i++;
                }

                int num = 0;

                while (i < formula.length() &&
                       Character.isDigit(formula.charAt(i))) {

                    num = num * 10 + (formula.charAt(i) - '0');
                    i++;
                }

                if (num == 0) num = 1;

                atoms.add(atom);
                counts.add(num);
            }
        }

        // Combine duplicate atoms
        ArrayList<String> unique = new ArrayList<>();

        for (String atom : atoms) {
            if (!unique.contains(atom)) {
                unique.add(atom);
            }
        }

        // Sort alphabetically
        Collections.sort(unique);

        StringBuilder ans = new StringBuilder();

        for (String atom : unique) {

            int total = 0;

            for (int j = 0; j < atoms.size(); j++) {
                if (atoms.get(j).equals(atom)) {
                    total += counts.get(j);
                }
            }

            ans.append(atom);

            if (total > 1) {
                ans.append(total);
            }
        }

        return ans.toString();
    }
}