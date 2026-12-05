package in.swiggy.android.widget.stackedDiscovery.utils;

import in.swiggy.android.commons.utils.p;
import in.swiggy.android.widget.restaurant.commons.i;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f78593a;

    static {
        i iVar = new i(29);
        Lazy lazy = p.f32020a;
        f78593a = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) iVar);
    }
}
