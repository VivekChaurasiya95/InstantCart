package androidx.lifecycle.compose;

import androidx.compose.runtime.v1;
import androidx.compose.runtime.z2;
import androidx.lifecycle.LifecycleOwner;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.k;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\"#\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/v1;", "Landroidx/lifecycle/LifecycleOwner;", "LocalLifecycleOwner", "Landroidx/compose/runtime/v1;", "getLocalLifecycleOwner", "()Landroidx/compose/runtime/v1;", "getLocalLifecycleOwner$annotations", "()V", "lifecycle-runtime-compose"}, k = 2, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LocalLifecycleOwnerKt {

    @NotNull
    private static final v1 LocalLifecycleOwner;

    static {
        Object failure;
        try {
            k kVar = Result.b;
            ClassLoader classLoader = LifecycleOwner.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof v1) {
                        failure = (v1) objInvoke;
                        break;
                    }
                } else if (!(annotations[i2] instanceof kotlin.d)) {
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
            z2Var = new z2(new defpackage.h(18));
        }
        LocalLifecycleOwner = z2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecycleOwner LocalLifecycleOwner$lambda$0$1() {
        throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
    }

    @NotNull
    public static final v1 getLocalLifecycleOwner() {
        return LocalLifecycleOwner;
    }

    public static /* synthetic */ void getLocalLifecycleOwner$annotations() {
    }
}
