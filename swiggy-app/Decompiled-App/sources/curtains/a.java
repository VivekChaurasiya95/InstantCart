package curtains;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f27326a = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) Curtains$rootViewsSpy$2.b);

    public static final CopyOnWriteArrayList a() {
        return ((curtains.internal.e) f27326a.getF87262a()).f27336a;
    }

    public static final List b() {
        return CollectionsKt.E0(((curtains.internal.e) f27326a.getF87262a()).b);
    }
}
