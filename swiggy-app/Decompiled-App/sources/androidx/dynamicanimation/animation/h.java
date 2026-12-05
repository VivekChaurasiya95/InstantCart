package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final c n = new c(1);
    public static final c o = new c(2);
    public static final c p = new c(3);
    public static final c q = new c(4);
    public static final c r = new c(5);
    public static final c s = new c(6);
    public static final c t = new c(7);
    public static final c u = new c(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10502a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.clustercard.di.a f10505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f10507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f10508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f10509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f10510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f10511k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i f10512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f10513m;

    public h(Object obj, in.swiggy.android.widget.clustercard.di.a aVar, int i2) {
        this.f10502a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.b = Float.MAX_VALUE;
        this.f10503c = false;
        this.f10506f = false;
        this.f10507g = -3.4028235E38f;
        this.f10508h = 0L;
        this.f10510j = new ArrayList();
        this.f10511k = new ArrayList();
        this.f10504d = obj;
        this.f10505e = aVar;
        if (aVar == r || aVar == s || aVar == t) {
            this.f10509i = 0.1f;
            return;
        }
        if (aVar == u) {
            this.f10509i = 0.00390625f;
        } else if (aVar == p || aVar == q) {
            this.f10509i = 0.00390625f;
        } else {
            this.f10509i = 1.0f;
        }
    }

    public final void a(f fVar) {
        if (this.f10506f) {
            kotlinx.io.a.y("Error: Update listeners must be added beforethe animation.");
            return;
        }
        ArrayList arrayList = this.f10511k;
        if (arrayList.contains(fVar)) {
            return;
        }
        arrayList.add(fVar);
    }

    public final void b(float f2) {
        if (this.f10506f) {
            this.f10513m = f2;
            return;
        }
        if (this.f10512l == null) {
            this.f10512l = new i(f2);
        }
        this.f10512l.f10521i = f2;
        h();
    }

    public final void c() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.f10506f) {
            d(true);
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList;
        int i2 = 0;
        this.f10506f = false;
        ThreadLocal threadLocal = b.f10495f;
        if (threadLocal.get() == null) {
            threadLocal.set(new b());
        }
        b bVar = (b) threadLocal.get();
        bVar.f10496a.remove(this);
        ArrayList arrayList2 = bVar.b;
        int iIndexOf = arrayList2.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, null);
            bVar.f10499e = true;
        }
        this.f10508h = 0L;
        this.f10503c = false;
        while (true) {
            arrayList = this.f10510j;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) != null) {
                ((e) arrayList.get(i2)).a(z);
            }
            i2++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void e(float f2) {
        ArrayList arrayList;
        this.f10505e.I(this.f10504d, f2);
        int i2 = 0;
        while (true) {
            arrayList = this.f10511k;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) != null) {
                ((f) arrayList.get(i2)).a(this.b);
            }
            i2++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void f(i iVar) {
        this.f10512l = iVar;
    }

    public final void g(float f2) {
        this.b = f2;
        this.f10503c = true;
    }

    public final void h() {
        i iVar = this.f10512l;
        if (iVar == null) {
            kotlinx.io.a.y("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
            return;
        }
        double d2 = (float) iVar.f10521i;
        if (d2 > 3.4028234663852886E38d) {
            kotlinx.io.a.y("Final position of the spring cannot be greater than the max value.");
            return;
        }
        float f2 = this.f10507g;
        if (d2 < f2) {
            kotlinx.io.a.y("Final position of the spring cannot be less than the min value.");
            return;
        }
        double dAbs = Math.abs(this.f10509i * 0.75f);
        iVar.f10516d = dAbs;
        iVar.f10517e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z = this.f10506f;
        if (z || z) {
            return;
        }
        this.f10506f = true;
        if (!this.f10503c) {
            this.b = this.f10505e.r(this.f10504d);
        }
        float f3 = this.b;
        if (f3 > Float.MAX_VALUE || f3 < f2) {
            com.google.gson.internal.c.t("Starting value need to be in between min value and max value");
            return;
        }
        ThreadLocal threadLocal = b.f10495f;
        if (threadLocal.get() == null) {
            threadLocal.set(new b());
        }
        b bVar = (b) threadLocal.get();
        ArrayList arrayList = bVar.b;
        if (arrayList.size() == 0) {
            if (bVar.f10498d == null) {
                bVar.f10498d = new io.ktor.client.plugins.api.c(bVar.f10497c);
            }
            io.ktor.client.plugins.api.c cVar = bVar.f10498d;
            ((Choreographer) cVar.f85983c).postFrameCallback((a) cVar.f85984d);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public h(Object obj, in.swiggy.android.widget.clustercard.di.a aVar, float f2) {
        this(obj, aVar, 0);
        this.f10512l = null;
        this.f10513m = Float.MAX_VALUE;
        this.f10512l = new i(f2);
    }

    public h(g gVar) {
        this.f10502a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.b = Float.MAX_VALUE;
        this.f10503c = false;
        this.f10506f = false;
        this.f10507g = -3.4028235E38f;
        this.f10508h = 0L;
        this.f10510j = new ArrayList();
        this.f10511k = new ArrayList();
        this.f10504d = null;
        this.f10505e = new d(gVar, 0);
        this.f10509i = 1.0f;
        this.f10512l = null;
        this.f10513m = Float.MAX_VALUE;
    }

    public h(Object obj, in.swiggy.android.widget.clustercard.di.a aVar) {
        this(obj, aVar, 0);
        this.f10512l = null;
        this.f10513m = Float.MAX_VALUE;
    }
}
