package in.swiggy.android.feature.listing;

import in.swiggy.android.commons.utils.p;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f49481a;

    static {
        in.swiggy.android.feature.collection.compose.a aVar = new in.swiggy.android.feature.collection.compose.a(18);
        Lazy lazy = p.f32020a;
        f49481a = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) aVar);
    }
}
