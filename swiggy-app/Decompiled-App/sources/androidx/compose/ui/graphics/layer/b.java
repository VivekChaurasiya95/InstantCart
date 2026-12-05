package androidx.compose.ui.graphics.layer;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import androidx.collection.q0;
import androidx.collection.x0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.o0;
import androidx.compose.ui.graphics.p0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f7132a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Outline f7136f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7140j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i0 f7141k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.compose.ui.graphics.l f7142l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.compose.ui.graphics.l f7143m;
    public boolean n;
    public androidx.compose.ui.graphics.drawscope.b o;
    public androidx.compose.ui.graphics.j p;
    public int q;
    public boolean s;
    public long t;
    public long u;
    public long v;
    public boolean w;
    public RectF x;
    public androidx.compose.ui.unit.d b = androidx.compose.ui.graphics.drawscope.c.f7086a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutDirection f7133c = LayoutDirection.Ltr;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function1 f7134d = GraphicsLayer$drawBlock$1.b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f7135e = new GraphicsLayer$clipDrawBlock$1(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7137g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7138h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7139i = 9205357640488583168L;
    public final a r = new a();

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        lowerCase.equals("robolectric");
    }

    public b(d dVar) {
        this.f7132a = dVar;
        dVar.r(false);
        this.t = 0L;
        this.u = 0L;
        this.v = 9205357640488583168L;
    }

    public final void a() {
        Outline outline;
        if (this.f7137g) {
            boolean z = this.w;
            Outline outline2 = null;
            d dVar = this.f7132a;
            if (z || dVar.M() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                androidx.compose.ui.graphics.l lVar = this.f7142l;
                if (lVar != null) {
                    RectF rectF = this.x;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.x = rectF;
                    }
                    boolean z2 = lVar instanceof androidx.compose.ui.graphics.l;
                    if (!z2) {
                        kotlinx.io.a.y("Unable to obtain android.graphics.Path");
                        return;
                    }
                    Path path = lVar.f7125a;
                    path.computeBounds(rectF, false);
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 > 28 || path.isConvex()) {
                        outline = this.f7136f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f7136f = outline;
                        }
                        if (i2 >= 30) {
                            androidx.activity.result.contract.e.j(outline, lVar);
                        } else {
                            if (!z2) {
                                kotlinx.io.a.y("Unable to obtain android.graphics.Path");
                                return;
                            }
                            outline.setConvexPath(path);
                        }
                        this.n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f7136f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.n = true;
                        outline = null;
                    }
                    this.f7142l = lVar;
                    if (outline != null) {
                        outline.setAlpha(dVar.a());
                        outline2 = outline;
                    }
                    dVar.C(outline2, (4294967295L & ((long) Math.round(rectF.height()))) | (((long) Math.round(rectF.width())) << 32));
                    if (this.n && this.w) {
                        dVar.r(false);
                        dVar.f();
                    } else {
                        dVar.r(this.w);
                    }
                } else {
                    dVar.r(this.w);
                    Outline outline4 = this.f7136f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f7136f = outline4;
                    }
                    Outline outline5 = outline4;
                    long jG0 = com.facebook.appevents.cloudbridge.c.g0(this.u);
                    long j2 = this.f7138h;
                    long j3 = this.f7139i;
                    long j4 = j3 == 9205357640488583168L ? jG0 : j3;
                    int i3 = (int) (j2 >> 32);
                    int i4 = (int) (j2 & 4294967295L);
                    outline5.setRoundRect(Math.round(Float.intBitsToFloat(i3)), Math.round(Float.intBitsToFloat(i4)), Math.round(Float.intBitsToFloat((int) (j4 >> 32)) + Float.intBitsToFloat(i3)), Math.round(Float.intBitsToFloat((int) (4294967295L & j4)) + Float.intBitsToFloat(i4)), this.f7140j);
                    outline5.setAlpha(dVar.a());
                    dVar.C(outline5, com.facebook.appevents.cloudbridge.c.V(j4));
                }
            } else {
                dVar.r(false);
                dVar.C(null, 0L);
            }
        }
        this.f7137g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:0: B:14:0x002d->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:0: B:14:0x002d->B:24:0x006a], SYNTHETIC] */
    public final void b() {
        if (this.s && this.q == 0) {
            a aVar = this.r;
            b bVar = (b) aVar.b;
            if (bVar != null) {
                bVar.q--;
                bVar.b();
                aVar.b = null;
            }
            q0 q0Var = (q0) aVar.f7130d;
            if (q0Var != null) {
                Object[] objArr = q0Var.b;
                long[] jArr = q0Var.f2188a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j2) < 128) {
                                    b bVar2 = (b) objArr[(i2 << 3) + i4];
                                    bVar2.q--;
                                    bVar2.b();
                                }
                                j2 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            } else if (i2 != length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                q0Var.b();
            }
            this.f7132a.f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:0: B:20:0x0059->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[EDGE_INSN: B:34:0x0099->B:31:0x0099 BREAK  A[LOOP:0: B:20:0x0059->B:30:0x0096], SYNTHETIC] */
    public final void c(androidx.compose.ui.graphics.drawscope.d dVar) {
        a aVar = this.r;
        aVar.f7129c = (b) aVar.b;
        q0 q0Var = (q0) aVar.f7130d;
        if (q0Var != null && q0Var.h()) {
            q0 q0Var2 = (q0) aVar.f7131e;
            if (q0Var2 == null) {
                q0 q0Var3 = x0.f2207a;
                q0Var2 = new q0();
                aVar.f7131e = q0Var2;
            }
            q0Var2.j(q0Var);
            q0Var.b();
        }
        aVar.f7128a = true;
        this.f7134d.invoke(dVar);
        aVar.f7128a = false;
        b bVar = (b) aVar.f7129c;
        if (bVar != null) {
            bVar.q--;
            bVar.b();
        }
        q0 q0Var4 = (q0) aVar.f7131e;
        if (q0Var4 == null || !q0Var4.h()) {
            return;
        }
        Object[] objArr = q0Var4.b;
        long[] jArr = q0Var4.f2188a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            b bVar2 = (b) objArr[(i2 << 3) + i4];
                            bVar2.q--;
                            bVar2.b();
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    } else if (i2 != length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        q0Var4.b();
    }

    public final i0 d() {
        i0 p0Var;
        i0 i0Var = this.f7141k;
        androidx.compose.ui.graphics.l lVar = this.f7142l;
        if (i0Var != null) {
            return i0Var;
        }
        if (lVar != null) {
            o0 o0Var = new o0(lVar);
            this.f7141k = o0Var;
            return o0Var;
        }
        long jG0 = com.facebook.appevents.cloudbridge.c.g0(this.u);
        long j2 = this.f7138h;
        long j3 = this.f7139i;
        if (j3 != 9205357640488583168L) {
            jG0 = j3;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jG0 >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jG0 & 4294967295L)) + fIntBitsToFloat2;
        float f2 = this.f7140j;
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            p0Var = new androidx.compose.ui.graphics.q0(com.bumptech.glide.d.r(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (((long) Float.floatToRawIntBits(f2)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f2)))));
        } else {
            p0Var = new p0(new androidx.compose.ui.geometry.c(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.f7141k = p0Var;
        return p0Var;
    }

    public final void e(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection, long j2, Function1 function1) {
        boolean zB = androidx.compose.ui.unit.m.b(this.u, j2);
        d dVar2 = this.f7132a;
        if (!zB) {
            this.u = j2;
            long j3 = this.t;
            dVar2.i((int) (j3 >> 32), (int) (j3 & 4294967295L), j2);
            if (this.f7139i == 9205357640488583168L) {
                this.f7137g = true;
                a();
            }
        }
        this.b = dVar;
        this.f7133c = layoutDirection;
        this.f7134d = function1;
        dVar2.d(dVar, layoutDirection, this, this.f7135e);
    }

    public final void f(float f2) {
        d dVar = this.f7132a;
        if (dVar.a() == f2) {
            return;
        }
        dVar.G(f2);
    }

    public final void g(float f2, long j2, long j3) {
        if (androidx.compose.ui.geometry.b.b(this.f7138h, j2) && androidx.compose.ui.geometry.e.a(this.f7139i, j3) && this.f7140j == f2 && this.f7142l == null) {
            return;
        }
        this.f7141k = null;
        this.f7142l = null;
        this.f7137g = true;
        this.n = false;
        this.f7138h = j2;
        this.f7139i = j3;
        this.f7140j = f2;
        a();
    }
}
