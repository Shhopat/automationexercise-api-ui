package extension;

import annotation.Retry;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.InvocationInterceptor;
import org.junit.jupiter.api.extension.ReflectiveInvocationContext;

import java.lang.reflect.Method;
import java.util.Objects;

public class RetryExtension implements InvocationInterceptor {
    @Override
    public void interceptTestMethod(Invocation<Void> invocation, ReflectiveInvocationContext<Method> invocationContext, ExtensionContext extensionContext) throws Throwable {

        if (extensionContext.getRequiredTestMethod().isAnnotationPresent(Retry.class)) {
            Throwable throwable = null;
            int count = extensionContext.getRequiredTestMethod().getAnnotation(Retry.class).value();
            for (int i = 1; i < count + 1; i++) {
                try {
                    System.out.println("Attempt: " + i);
                    invocation.proceed();
                    return;
                } catch (Throwable error) {
                    throwable = error;
                    System.out.println("Attempt:" + i + "/" + count + " throw exception:" + error.getMessage());
                }
            }
            throw Objects.requireNonNull(throwable);


        }
    }
}
