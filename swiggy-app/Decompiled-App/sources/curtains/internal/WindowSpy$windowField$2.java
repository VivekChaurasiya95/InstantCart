package curtains.internal;

import android.os.Build;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/reflect/Field;", "invoke"}, k = 3, mv = {1, 4, 1})
@Instrumented
final class WindowSpy$windowField$2 extends Lambda implements Function0<Field> {
    public static final WindowSpy$windowField$2 b = new WindowSpy$windowField$2(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Class cls = (Class) h.f27344a.getF87262a();
        if (cls != null) {
            int i2 = Build.VERSION.SDK_INT;
            try {
                Field declaredField = cls.getDeclaredField("mWindow");
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException e2) {
                LogInstrumentation.d("WindowSpy", "Unexpected exception retrieving " + cls + "#mWindow on API " + i2, e2);
            }
        }
        return null;
    }
}
