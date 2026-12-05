package in.swiggy.android.services.precache.handlers.impl;

import android.content.Context;
import com.bumptech.glide.l;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.bumptech.glide.load.engine.d;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.menu.header.s;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends in.swiggy.android.apputils.services.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BucketKey$BucketKeyValue f64428a = BucketKey$BucketKeyValue.PASSIVE;

    @Override // in.swiggy.android.apputils.services.interfaces.a
    public final void a(Context context, Object obj) {
        String str = (String) obj;
        context.getClass();
        str.getClass();
        try {
            w.e("AssetPreCacheWorker", "Caching image asset: ".concat(str));
            ((l) com.bumptech.glide.c.d(context.getApplicationContext()).t(str).C(new d(f64428a))).a0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
        } catch (Exception e2) {
            w.l("AssetPreCacheWorker", e2);
        }
    }

    @Override // in.swiggy.android.apputils.services.interfaces.a
    public final boolean b(s sVar) {
        return sVar instanceof in.swiggy.android.apputils.services.model.b;
    }

    @Override // in.swiggy.android.apputils.services.interfaces.a
    public final String c(s sVar) {
        in.swiggy.android.apputils.services.model.b bVar = (in.swiggy.android.apputils.services.model.b) sVar;
        return g.m(bVar.f30392d, bVar.f30393e, 416, bVar.f30394f, bVar.f30391c, false, true, false, false);
    }
}
