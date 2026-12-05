package in.swiggy.android.constants;

import in.swiggy.android.tejas.feature.listing.v;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f39057a;

    static {
        f39057a = a0.j("releaseDebuggable", "uat").contains("release") ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
    }

    public static String a() {
        return f39057a;
    }
}
