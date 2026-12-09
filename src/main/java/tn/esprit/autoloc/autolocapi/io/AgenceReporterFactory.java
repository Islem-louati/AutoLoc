package tn.esprit.autoloc.autolocapi.io;

import java.lang.reflect.Method;


public class AgenceReporterFactory {
    public static IAgenceReporter createReport(Object caller) {
        String callerMethodName = StackWalker.getInstance()
                .walk(frames -> frames
                        .skip(1)
                        .findFirst()
                        .map(StackWalker.StackFrame::getMethodName)
                        .orElse(null));

        for (Method method : caller.getClass().getDeclaredMethods()) {
            if (method.getName().equals(callerMethodName) && method.isAnnotationPresent(tn.esprit.autoloc.autolocapi.io.ReportBehavior.class)) {
                tn.esprit.autoloc.autolocapi.io.ReportType type = method.getAnnotation(ReportBehavior.class).type();

                return switch (type) {
                    case STRING -> new tn.esprit.autoloc.autolocapi.io.AgenceStringReporter();
                    case LOGGER -> new AgenceLoggerReporter();
                    case HYBRID -> new AgenceHybridReporter();
                };
            }
        }

        return new tn.esprit.autoloc.autolocapi.io.AgenceStringReporter();
    }

    private AgenceReporterFactory(){}
}
