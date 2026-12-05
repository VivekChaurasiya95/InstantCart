package in.swiggy.android.network.cronet;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f60201a;
    public final in.swiggy.android.tejas.network.retrofit.utils.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f60202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f60203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60204e;

    public c(Context context, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.tejas.network.retrofit.utils.d dVar) {
        context.getClass();
        bVar.getClass();
        dVar.getClass();
        this.f60201a = bVar;
        this.b = dVar;
        this.f60202c = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(29));
        this.f60203d = LazyKt.lazy(new androidx.compose.animation.core.d(16, context, this));
    }
}
