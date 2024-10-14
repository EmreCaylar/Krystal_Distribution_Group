package be.kdg.prog6.common.util;
import org.springframework.beans.BeanUtils;

public class GenericMapper {

    /**
     * Maps properties from the source object to the target object.
     * @param source The source object (e.g., JPA entity)
     * @param target The target object (e.g., domain model)
     * @param <S> The type of the source object
     * @param <T> The type of the target object
     * @return The target object with properties mapped from the source object
     */
    public static <S, T> T map(S source, Class<T> targetClass) {
        if (source == null) {
            return null;
        }
        try {
            T target = targetClass.getDeclaredConstructor().newInstance();
            BeanUtils.copyProperties(source, target);  // Copy matching properties
            return target;
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while mapping objects", e);
        }
    }
}
