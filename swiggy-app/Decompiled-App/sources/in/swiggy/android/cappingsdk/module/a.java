package in.swiggy.android.cappingsdk.module;

import defpackage.e;
import in.swiggy.android.blpathways.d;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f30948a = LazyKt.lazy(new d(7));
    public static final Lazy b = LazyKt.lazy(new d(14));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f30949c = LazyKt.lazy(new d(15));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy f30950d = LazyKt.lazy(new d(16));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy f30951e = LazyKt.lazy(new d(17));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy f30952f = LazyKt.lazy(new d(18));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy f30953g = LazyKt.lazy(new d(19));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f30954h = LazyKt.lazy(new d(8));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Lazy f30955i = LazyKt.lazy(new d(9));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Lazy f30956j = LazyKt.lazy(new d(10));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Lazy f30957k = LazyKt.lazy(new d(11));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Lazy f30958l = LazyKt.lazy(new d(12));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Lazy f30959m = LazyKt.lazy(new d(13));

    public static in.swiggy.android.cappingsdk.config.a a() {
        b bVar = b.f30960a;
        in.swiggy.android.cappingsdk.config.a aVar = b.f30962d;
        if (aVar != null) {
            return aVar;
        }
        e.f("CappingSdk configurations must be set before invoking any method.");
        return null;
    }

    public static in.swiggy.android.cappingsdk.core.d b() {
        return (in.swiggy.android.cappingsdk.core.d) f30949c.getF87262a();
    }
}
