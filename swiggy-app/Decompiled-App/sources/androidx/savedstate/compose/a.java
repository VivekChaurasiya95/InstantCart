package androidx.savedstate.compose;

import androidx.compose.runtime.v1;
import androidx.compose.runtime.z2;
import androidx.savedstate.h;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.d;
import kotlin.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v1 f11928a;

    static {
        Object failure;
        try {
            k kVar = Result.b;
            ClassLoader classLoader = h.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof v1) {
                        failure = (v1) objInvoke;
                        break;
                    }
                } else if (!(annotations[i2] instanceof d)) {
                    i2++;
                }
                failure = null;
                break;
            }
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        k kVar3 = Result.b;
        v1 z2Var = (v1) (failure instanceof Result.Failure ? null : failure);
        if (z2Var == null) {
            z2Var = new z2(new defpackage.h(24));
        }
        f11928a = z2Var;
    }
}
