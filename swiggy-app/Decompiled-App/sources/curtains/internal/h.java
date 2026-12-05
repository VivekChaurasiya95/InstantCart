package curtains.internal;

import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f27344a;
    public static final Lazy b;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        f27344a = LazyKt.lazy(lazyThreadSafetyMode, (Function0) WindowSpy$decorViewClass$2.b);
        b = LazyKt.lazy(lazyThreadSafetyMode, (Function0) WindowSpy$windowField$2.b);
    }

    public static Window a(View view) throws IllegalAccessException {
        Field field;
        view.getClass();
        Class cls = (Class) f27344a.getF87262a();
        if (cls != null && cls.isInstance(view) && (field = (Field) b.getF87262a()) != null) {
            Object obj = field.get(view);
            if (obj != null) {
                return (Window) obj;
            }
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.Window");
        }
        return null;
    }
}
