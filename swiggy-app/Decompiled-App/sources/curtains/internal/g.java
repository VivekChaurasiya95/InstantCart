package curtains.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f27342a;
    public static final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f27343c;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        f27342a = LazyKt.lazy(lazyThreadSafetyMode, (Function0) WindowManagerSpy$windowManagerClass$2.b);
        b = LazyKt.lazy(lazyThreadSafetyMode, (Function0) WindowManagerSpy$windowManagerInstance$2.b);
        f27343c = LazyKt.lazy(lazyThreadSafetyMode, (Function0) WindowManagerSpy$mViewsField$2.b);
    }
}
