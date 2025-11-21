import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.*;

public class PolynomialRootsProcessor {

    public static int toDecimal(String value, int base) {
        return Integer.parseInt(value, base);
    }

    public static void main(String[] args) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(new File("pp.json")); 

            int n = rootNode.path("keys").path("n").asInt();
            int k = rootNode.path("keys").path("k").asInt();
            List<Integer> roots = new ArrayList<>();
            for (int i = 1; i <= n; i++) {
                JsonNode node = rootNode.path(String.valueOf(i));
                if (!node.isMissingNode()) {
                    int base = node.path("base").asInt();
                    String value = node.path("value").asText();
                    int decimalValue = toDecimal(value, base);
                    roots.add(decimalValue);
                }
            }

            System.out.println("Roots in decimal: " + roots);

            int m = k - 1; 
            System.out.println("Degree of polynomial (m): " + m);
            System.out.println("Minimum number of roots required (k): " + k);

            if (roots.size() < k) {
                System.out.println("Insufficient roots provided to solve for coefficients.");
            } else {
                System.out.println("Sufficient roots provided to solve for coefficients.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
