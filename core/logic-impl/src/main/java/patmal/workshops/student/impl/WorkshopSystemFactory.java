package patmal.workshops.student.impl;
import patmal.workshops.api.logic.WorkshopSystem;
import patmal.workshops.student.impl.logic.WorkshopConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public final class WorkshopSystemFactory {
    private WorkshopSystemFactory() {}
    public static WorkshopSystem create() {
        return new AnnotationConfigApplicationContext(WorkshopConfig.class).getBean(WorkshopSystem.class);
    }
}
