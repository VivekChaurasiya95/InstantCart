package in.swiggy.android.services.precache.handlers.impl;

import android.content.Context;
import com.airbnb.lottie.f;
import com.airbnb.lottie.n;
import in.swiggy.android.apputils.services.model.d;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.menu.header.s;
import java.io.File;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.apputils.services.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f64429a;

    public b(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f64429a = bVar;
    }

    @Override // in.swiggy.android.apputils.services.interfaces.a
    public final void a(Context context, Object obj) {
        String str = (String) obj;
        context.getClass();
        str.getClass();
        w.e("AssetPreCacheWorker", "Caching lottie asset: ".concat(str));
        File cacheDir = context.getCacheDir();
        cacheDir.getClass();
        this.f64429a.a("metric_lottie_cache", p0.i(new Pair("lottie_url", str), new Pair("lottie_cache_exist", Boolean.valueOf(in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.k(cacheDir, str)))));
        try {
            n.k(context, str).a(new f(3));
        } catch (Exception e2) {
            w.l("AssetPreCacheWorker", e2);
        }
    }

    @Override // in.swiggy.android.apputils.services.interfaces.a
    public final boolean b(s sVar) {
        return sVar instanceof d;
    }

    @Override // in.swiggy.android.apputils.services.interfaces.a
    public final String c(s sVar) {
        return ((d) sVar).f30395c;
    }
}
