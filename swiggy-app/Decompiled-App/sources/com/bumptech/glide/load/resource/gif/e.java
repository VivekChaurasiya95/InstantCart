package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.h;
import com.bumptech.glide.l;
import com.bumptech.glide.load.j;
import com.bumptech.glide.o;
import com.bumptech.glide.request.g;
import com.bumptech.glide.util.n;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.gifdecoder.e f15474a;
    public final Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f15475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f15476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.b f15477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l f15480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f15481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f15483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bitmap f15484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f15485m;
    public int n;
    public int o;
    public int p;

    public e(com.bumptech.glide.c cVar, com.bumptech.glide.gifdecoder.e eVar, int i2, int i3, Bitmap bitmap) {
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar = cVar.f14980a;
        h hVar = cVar.f14981c;
        o oVarD = com.bumptech.glide.c.d(hVar.getBaseContext());
        l lVarL = com.bumptech.glide.c.d(hVar.getBaseContext()).k().a(((g) ((g) ((g) new g().g(com.bumptech.glide.load.engine.o.f15274c)).J()).D(true)).u(i2, i3));
        this.f15475c = new ArrayList();
        this.f15476d = oVarD;
        Handler handler = new Handler(Looper.getMainLooper(), new androidx.asynclayoutinflater.view.a(this, 1));
        this.f15477e = bVar;
        this.b = handler;
        this.f15480h = lVarL;
        this.f15474a = eVar;
        i(com.bumptech.glide.load.resource.d.b, bitmap);
    }

    public final ByteBuffer a() {
        return this.f15474a.f15064d.asReadOnlyBuffer();
    }

    public final Bitmap b() {
        d dVar = this.f15481i;
        return dVar != null ? dVar.f15473g : this.f15484l;
    }

    public final Bitmap c() {
        return this.f15484l;
    }

    public final int d() {
        return this.f15474a.f15072l.f15050c;
    }

    public final int e() {
        return this.p;
    }

    public final int f() {
        return this.o;
    }

    public final void g() {
        int i2;
        int i3;
        if (!this.f15478f || this.f15479g) {
            return;
        }
        d dVar = this.f15485m;
        if (dVar != null) {
            this.f15485m = null;
            h(dVar);
            return;
        }
        this.f15479g = true;
        com.bumptech.glide.gifdecoder.e eVar = this.f15474a;
        com.bumptech.glide.gifdecoder.c cVar = eVar.f15072l;
        int i4 = cVar.f15050c;
        if (i4 <= 0 || (i3 = eVar.f15071k) < 0) {
            i2 = 0;
        } else {
            i2 = (i3 < 0 || i3 >= i4) ? -1 : ((com.bumptech.glide.gifdecoder.b) cVar.f15052e.get(i3)).f15046i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i2);
        eVar.a();
        this.f15483k = new d(this.b, eVar.f15071k, jUptimeMillis);
        l lVarW = this.f15480h.a((g) new g().C(new com.bumptech.glide.signature.d(Double.valueOf(Math.random())))).W(eVar);
        lVarW.Q(this.f15483k, null, lVarW, com.bumptech.glide.util.f.f15609a);
    }

    public final void h(d dVar) {
        this.f15479g = false;
        boolean z = this.f15482j;
        Handler handler = this.b;
        if (z) {
            handler.obtainMessage(2, dVar).sendToTarget();
            return;
        }
        if (!this.f15478f) {
            this.f15485m = dVar;
            return;
        }
        if (dVar.f15473g != null) {
            Bitmap bitmap = this.f15484l;
            if (bitmap != null) {
                this.f15477e.g(bitmap);
                this.f15484l = null;
            }
            d dVar2 = this.f15481i;
            this.f15481i = dVar;
            ArrayList arrayList = this.f15475c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                b bVar = (b) arrayList.get(size);
                androidx.vectordrawable.graphics.drawable.e eVar = bVar.f15461a;
                Object callback = bVar.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    bVar.stop();
                    bVar.invalidateSelf();
                } else {
                    bVar.invalidateSelf();
                    e eVar2 = (e) eVar.b;
                    d dVar3 = eVar2.f15481i;
                    if ((dVar3 != null ? dVar3.f15471e : -1) == eVar2.d() - 1) {
                        bVar.f15465f++;
                    }
                    int i2 = bVar.f15466g;
                    if (i2 != -1 && bVar.f15465f >= i2) {
                        bVar.stop();
                    }
                }
            }
            if (dVar2 != null) {
                handler.obtainMessage(2, dVar2).sendToTarget();
            }
        }
        g();
    }

    public final void i(j jVar, Bitmap bitmap) {
        com.bumptech.glide.e.h(jVar, "Argument must not be null");
        com.bumptech.glide.e.h(bitmap, "Argument must not be null");
        this.f15484l = bitmap;
        this.f15480h = this.f15480h.a(new g().F(jVar, true));
        this.n = n.c(bitmap);
        this.o = bitmap.getWidth();
        this.p = bitmap.getHeight();
    }

    public final void j(b bVar) {
        if (this.f15482j) {
            defpackage.e.f("Cannot subscribe to a cleared frame loader");
            return;
        }
        ArrayList arrayList = this.f15475c;
        if (arrayList.contains(bVar)) {
            defpackage.e.f("Cannot subscribe twice in a row");
            return;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(bVar);
        if (!zIsEmpty || this.f15478f) {
            return;
        }
        this.f15478f = true;
        this.f15482j = false;
        g();
    }

    public final void k(b bVar) {
        ArrayList arrayList = this.f15475c;
        arrayList.remove(bVar);
        if (arrayList.isEmpty()) {
            this.f15478f = false;
        }
    }
}
