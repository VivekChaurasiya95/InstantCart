package androidx.core.graphics;

import android.graphics.Typeface;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends k {
    @Override // androidx.core.graphics.k
    public final Typeface N0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f9788i, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.o.invoke(null, objNewInstance, ComposeSessionReplayConstants.CSS.SANS_SERIF, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    @Override // androidx.core.graphics.k
    public final Method Q0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
