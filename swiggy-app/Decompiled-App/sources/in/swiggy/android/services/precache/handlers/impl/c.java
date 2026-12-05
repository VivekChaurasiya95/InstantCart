package in.swiggy.android.services.precache.handlers.impl;

import android.content.Context;
import com.bumptech.glide.l;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.bumptech.glide.load.engine.d;
import com.bumptech.glide.load.engine.o;
import in.swiggy.android.apputils.services.model.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.menu.header.s;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends in.swiggy.android.apputils.services.interfaces.a {
    @Override // in.swiggy.android.apputils.services.interfaces.a
    public final void a(Context context, Object obj) {
        String str = (String) obj;
        context.getClass();
        str.getClass();
        try {
            w.e("AssetPreCacheWorker", "Caching remote image asset: ".concat(str));
            ((l) ((l) com.bumptech.glide.c.d(context.getApplicationContext()).k().X(str).C(new d(BucketKey$BucketKeyValue.PASSIVE))).g(o.b)).a0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
        } catch (Exception e2) {
            w.l("AssetPreCacheWorker", e2);
        }
    }

    @Override // in.swiggy.android.apputils.services.interfaces.a
    public final boolean b(s sVar) {
        return sVar instanceof e;
    }

    @Override // in.swiggy.android.apputils.services.interfaces.a
    public final String c(s sVar) {
        return ((e) sVar).f30396c;
    }
}
