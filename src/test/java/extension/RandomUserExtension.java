package extension;

import annotation.RandomUser;
import api.model.UserRequest;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolutionException;
import org.junit.jupiter.api.extension.ParameterResolver;

import java.lang.reflect.Parameter;
import java.util.Random;
import java.util.UUID;

public class RandomUserExtension implements ParameterResolver {
    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException {
        return parameterContext.isAnnotated(RandomUser.class);
    }

    @Override
    public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException {
        return generatedUser(parameterContext.getParameter());
    }

    private Object generatedUser(Parameter parameter) {
        Class<?> type = parameter.getType();
        String uuid = UUID.randomUUID().toString();

        if (type.equals(UserRequest.class)) {
            return UserRequest.builder()
                    .name("user" + uuid)
                    .email("example" + uuid + "@gmail.com")
                    .build();
        }
        throw new ParameterResolutionException("No  random user is generated for: " + type);

    }
}
