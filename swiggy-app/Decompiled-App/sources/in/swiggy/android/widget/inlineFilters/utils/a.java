package in.swiggy.android.widget.inlineFilters.utils;

import in.swiggy.android.commons.utils.p;
import in.swiggy.android.widget.dish.compose.kit.q;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f73568a;

    public a() {
        q qVar = new q(20);
        Lazy lazy = p.f32020a;
        this.f73568a = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) qVar);
    }
}
