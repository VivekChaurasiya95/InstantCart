package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.unit.d f3022a;
    public long b = 9205357640488583168L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p0 f3023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f3024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.node.j f3029i;

    public e(Context context, androidx.compose.ui.unit.d dVar, long j2, androidx.compose.foundation.layout.a2 a2Var) {
        this.f3022a = dVar;
        p0 p0Var = new p0(context, androidx.compose.ui.graphics.i0.o(j2));
        this.f3023c = p0Var;
        this.f3024d = androidx.compose.runtime.t.o(Unit.f87273a, androidx.compose.runtime.w0.f6820c);
        this.f3025e = true;
        this.f3027g = 0L;
        this.f3028h = -1L;
        d dVar2 = new d(this);
        androidx.compose.ui.input.pointer.j jVar = androidx.compose.ui.input.pointer.f0.f7520a;
        androidx.compose.ui.input.pointer.i0 i0Var = new androidx.compose.ui.input.pointer.i0(null, null, dVar2);
        this.f3029i = Build.VERSION.SDK_INT >= 31 ? new q2(i0Var, this, p0Var) : new y0(i0Var, this, p0Var, a2Var);
    }

    public final void a() {
        boolean z;
        p0 p0Var = this.f3023c;
        EdgeEffect edgeEffect = p0Var.f4313d;
        boolean z2 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = !edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = p0Var.f4314e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = !edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = p0Var.f4315f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = !edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = p0Var.f4316g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            e();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        if (r20.invoke(r0, r5) == r6) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0127, code lost:
    
        if (r4 == r6) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j2, Function2 function2, ContinuationImpl continuationImpl) {
        AndroidEdgeEffectOverscrollEffect$applyToFling$1 androidEdgeEffectOverscrollEffect$applyToFling$1;
        float fA;
        float fA2;
        long jE;
        if (continuationImpl instanceof AndroidEdgeEffectOverscrollEffect$applyToFling$1) {
            androidEdgeEffectOverscrollEffect$applyToFling$1 = (AndroidEdgeEffectOverscrollEffect$applyToFling$1) continuationImpl;
            int i2 = androidEdgeEffectOverscrollEffect$applyToFling$1.f2922d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                androidEdgeEffectOverscrollEffect$applyToFling$1.f2922d = i2 - Integer.MIN_VALUE;
            } else {
                androidEdgeEffectOverscrollEffect$applyToFling$1 = new AndroidEdgeEffectOverscrollEffect$applyToFling$1(this, continuationImpl);
            }
        } else {
            androidEdgeEffectOverscrollEffect$applyToFling$1 = new AndroidEdgeEffectOverscrollEffect$applyToFling$1(this, continuationImpl);
        }
        Object objInvoke = androidEdgeEffectOverscrollEffect$applyToFling$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = androidEdgeEffectOverscrollEffect$applyToFling$1.f2922d;
        p0 p0Var = this.f3023c;
        if (i3 == 0) {
            kotlin.l.b(objInvoke);
            if (androidx.compose.ui.geometry.e.e(this.f3027g)) {
                Object qVar = new androidx.compose.ui.unit.q(j2);
                androidEdgeEffectOverscrollEffect$applyToFling$1.f2922d = 1;
            } else {
                boolean zG = p0.g(p0Var.f4315f);
                androidx.compose.ui.unit.d dVar = this.f3022a;
                if (!zG || androidx.compose.ui.unit.q.c(j2) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fA = (!p0.g(p0Var.f4316g) || androidx.compose.ui.unit.q.c(j2) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 0.0f : -t.a(p0Var.d(), -androidx.compose.ui.unit.q.c(j2), Float.intBitsToFloat((int) (this.f3027g >> 32)), dVar);
                } else {
                    fA = t.a(p0Var.c(), androidx.compose.ui.unit.q.c(j2), Float.intBitsToFloat((int) (this.f3027g >> 32)), dVar);
                }
                if (!p0.g(p0Var.f4313d) || androidx.compose.ui.unit.q.d(j2) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fA2 = (!p0.g(p0Var.f4314e) || androidx.compose.ui.unit.q.d(j2) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 0.0f : -t.a(p0Var.b(), -androidx.compose.ui.unit.q.d(j2), Float.intBitsToFloat((int) (this.f3027g & 4294967295L)), dVar);
                } else {
                    fA2 = t.a(p0Var.e(), androidx.compose.ui.unit.q.d(j2), Float.intBitsToFloat((int) (this.f3027g & 4294967295L)), dVar);
                }
                long jK = com.facebook.appevents.codeless.i.k(fA, fA2);
                if (jK != 0) {
                    e();
                }
                jE = androidx.compose.ui.unit.q.e(j2, jK);
                Object qVar2 = new androidx.compose.ui.unit.q(jE);
                androidEdgeEffectOverscrollEffect$applyToFling$1.f2920a = jE;
                androidEdgeEffectOverscrollEffect$applyToFling$1.f2922d = 2;
                objInvoke = function2.invoke(qVar2, androidEdgeEffectOverscrollEffect$applyToFling$1);
            }
            return obj;
        }
        if (i3 == 1) {
            kotlin.l.b(objInvoke);
            return Unit.f87273a;
        }
        if (i3 != 2) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jE = androidEdgeEffectOverscrollEffect$applyToFling$1.f2920a;
        kotlin.l.b(objInvoke);
        long jE2 = androidx.compose.ui.unit.q.e(jE, ((androidx.compose.ui.unit.q) objInvoke).f8742a);
        this.f3026f = false;
        if (androidx.compose.ui.unit.q.c(jE2) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            EdgeEffect edgeEffectC = p0Var.c();
            int iB = kotlin.math.c.b(androidx.compose.ui.unit.q.c(jE2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectC.isFinished()) {
                edgeEffectC.onAbsorb(iB);
            }
        } else if (androidx.compose.ui.unit.q.c(jE2) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            EdgeEffect edgeEffectD = p0Var.d();
            int i4 = -kotlin.math.c.b(androidx.compose.ui.unit.q.c(jE2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectD.isFinished()) {
                edgeEffectD.onAbsorb(i4);
            }
        }
        if (androidx.compose.ui.unit.q.d(jE2) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            EdgeEffect edgeEffectE = p0Var.e();
            int iB2 = kotlin.math.c.b(androidx.compose.ui.unit.q.d(jE2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectE.isFinished()) {
                edgeEffectE.onAbsorb(iB2);
            }
        } else if (androidx.compose.ui.unit.q.d(jE2) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            EdgeEffect edgeEffectB = p0Var.b();
            int i5 = -kotlin.math.c.b(androidx.compose.ui.unit.q.d(jE2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectB.isFinished()) {
                edgeEffectB.onAbsorb(i5);
            }
        }
        a();
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0200  */
    /* JADX WARN: Code duplicated, block: B:102:0x020b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0215  */
    /* JADX WARN: Code duplicated, block: B:105:0x0219  */
    /* JADX WARN: Code duplicated, block: B:108:0x0229  */
    /* JADX WARN: Code duplicated, block: B:110:0x022e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0236  */
    /* JADX WARN: Code duplicated, block: B:113:0x023a  */
    /* JADX WARN: Code duplicated, block: B:115:0x023d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x0243  */
    /* JADX WARN: Code duplicated, block: B:121:0x024b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0286  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:142:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:157:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:158:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:164:0x030a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0327  */
    /* JADX WARN: Code duplicated, block: B:173:0x0338  */
    /* JADX WARN: Code duplicated, block: B:174:0x033c  */
    /* JADX WARN: Code duplicated, block: B:180:0x034c  */
    /* JADX WARN: Code duplicated, block: B:187:0x0356  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x0131 A[PHI: r7
  0x0131: PHI (r7v9 float) = (r7v8 float), (r7v12 float) binds: [B:73:0x015f, B:62:0x012a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0134  */
    /* JADX WARN: Code duplicated, block: B:67:0x013c  */
    /* JADX WARN: Code duplicated, block: B:77:0x017d  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f1  */
    public final long c(long j2, int i2, androidx.compose.foundation.gestures.g1 g1Var) {
        long j3;
        float fIntBitsToFloat;
        int i3;
        float fI;
        float fIntBitsToFloat2;
        long jFloatToRawIntBits;
        long jF;
        long jF2;
        boolean z;
        boolean zF;
        EdgeEffect edgeEffectB;
        float fIntBitsToFloat3;
        x0 x0Var;
        float f2;
        EdgeEffect edgeEffectE;
        float fIntBitsToFloat4;
        x0 x0Var2;
        float f3;
        EdgeEffect edgeEffectD;
        float fIntBitsToFloat5;
        x0 x0Var3;
        float f4;
        int i4;
        long j4;
        boolean z2;
        int i5;
        boolean z3;
        if (androidx.compose.ui.geometry.e.e(this.f3027g)) {
            androidx.compose.foundation.gestures.j1 j1Var = (androidx.compose.foundation.gestures.j1) g1Var.b;
            return new androidx.compose.ui.geometry.b(j1Var.c(j1Var.f3383k, j2, j1Var.f3382j)).f6991a;
        }
        boolean z4 = this.f3026f;
        boolean z5 = true;
        p0 p0Var = this.f3023c;
        if (!z4) {
            if (p0.g(p0Var.f4315f)) {
                h(0L);
            }
            if (p0.g(p0Var.f4316g)) {
                i(0L);
            }
            if (p0.g(p0Var.f4313d)) {
                j(0L);
            }
            if (p0.g(p0Var.f4314e)) {
                g(0L);
            }
            this.f3026f = true;
        }
        int i6 = m.f4292a;
        float f5 = i2 == 2 ? 4.0f : 1.0f;
        long jH = androidx.compose.ui.geometry.b.h(j2, f5);
        int i7 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i7) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            if (!p0.g(p0Var.f4313d) || Float.intBitsToFloat(i7) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                j3 = 4294967295L;
                if (p0.g(p0Var.f4314e) && Float.intBitsToFloat(i7) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float fG = g(jH);
                    if (!p0.g(p0Var.f4314e)) {
                        p0Var.b().finish();
                    }
                    fIntBitsToFloat = fG == Float.intBitsToFloat((int) (jH & 4294967295L)) ? Float.intBitsToFloat(i7) : fG / f5;
                }
            } else {
                float fJ = j(jH);
                j3 = 4294967295L;
                if (!p0.g(p0Var.f4313d)) {
                    p0Var.e().finish();
                }
                fIntBitsToFloat = fJ == Float.intBitsToFloat((int) (jH & 4294967295L)) ? Float.intBitsToFloat(i7) : fJ / f5;
            }
            i3 = (int) (j2 >> 32);
            if (Float.intBitsToFloat(i3) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fIntBitsToFloat2 = 0.0f;
            } else if (!p0.g(p0Var.f4315f) && Float.intBitsToFloat(i3) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fI = h(jH);
                if (!p0.g(p0Var.f4315f)) {
                    p0Var.c().finish();
                }
                if (fI == Float.intBitsToFloat((int) (jH >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i3);
                } else {
                    fIntBitsToFloat2 = fI / f5;
                }
            } else if (p0.g(p0Var.f4316g) || Float.intBitsToFloat(i3) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fI = i(jH);
                if (!p0.g(p0Var.f4316g)) {
                    p0Var.d().finish();
                }
                if (fI == Float.intBitsToFloat((int) (jH >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i3);
                } else {
                    fIntBitsToFloat2 = fI / f5;
                }
            }
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j3);
            if (!androidx.compose.ui.geometry.b.b(jFloatToRawIntBits, 0L)) {
                e();
            }
            jF = androidx.compose.ui.geometry.b.f(j2, jFloatToRawIntBits);
            androidx.compose.foundation.gestures.j1 j1Var2 = (androidx.compose.foundation.gestures.j1) g1Var.b;
            long j5 = new androidx.compose.ui.geometry.b(j1Var2.c(j1Var2.f3383k, jF, j1Var2.f3382j)).f6991a;
            jF2 = androidx.compose.ui.geometry.b.f(jF, j5);
            if ((Float.intBitsToFloat((int) (jF >> 32)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Float.intBitsToFloat((int) (jF & j3)) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && ((Float.intBitsToFloat((int) (j5 >> 32)) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Float.intBitsToFloat((int) (j5 & j3)) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && (p0.g(p0Var.f4315f) || p0.g(p0Var.f4313d) || p0.g(p0Var.f4316g) || p0.g(p0Var.f4314e)))) {
                a();
            }
            if (i2 == 1) {
                i4 = (int) (jF2 >> 32);
                if (Float.intBitsToFloat(i4) > 0.5f) {
                    j4 = jF2;
                    h(j4);
                } else {
                    j4 = jF2;
                    if (Float.intBitsToFloat(i4) < -0.5f) {
                        i(j4);
                    } else {
                        z2 = false;
                    }
                    i5 = (int) (j4 & j3);
                    if (Float.intBitsToFloat(i5) > 1056964608) {
                        j(j4);
                    } else {
                        if (Float.intBitsToFloat(i5) < -1090519040) {
                            g(j4);
                        } else {
                            z3 = false;
                        }
                        if (!z2 || z3) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    z3 = true;
                    if (z2) {
                    }
                    z = true;
                }
                z2 = true;
                i5 = (int) (j4 & j3);
                if (Float.intBitsToFloat(i5) > 1056964608) {
                    j(j4);
                } else {
                    if (Float.intBitsToFloat(i5) < -1090519040) {
                        g(j4);
                    } else {
                        z3 = false;
                    }
                    if (z2) {
                    }
                    z = true;
                }
                z3 = true;
                if (z2) {
                }
                z = true;
            } else {
                z = false;
            }
            if (!androidx.compose.ui.geometry.b.b(jF, 0L)) {
                if (p0.f(p0Var.f4315f) || Float.intBitsToFloat(i3) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    zF = false;
                } else {
                    EdgeEffect edgeEffectC = p0Var.c();
                    float fIntBitsToFloat6 = Float.intBitsToFloat(i3);
                    if (edgeEffectC instanceof x0) {
                        x0 x0Var4 = (x0) edgeEffectC;
                        float f6 = x0Var4.b + fIntBitsToFloat6;
                        x0Var4.b = f6;
                        if (Math.abs(f6) > x0Var4.f5327a) {
                            x0Var4.onRelease();
                        }
                    } else {
                        edgeEffectC.onRelease();
                    }
                    zF = p0.f(p0Var.f4315f);
                }
                if (p0.f(p0Var.f4316g) && Float.intBitsToFloat(i3) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    edgeEffectD = p0Var.d();
                    fIntBitsToFloat5 = Float.intBitsToFloat(i3);
                    if (edgeEffectD instanceof x0) {
                        x0Var3 = (x0) edgeEffectD;
                        f4 = x0Var3.b + fIntBitsToFloat5;
                        x0Var3.b = f4;
                        if (Math.abs(f4) > x0Var3.f5327a) {
                            x0Var3.onRelease();
                        }
                    } else {
                        edgeEffectD.onRelease();
                    }
                    if (!zF || p0.f(p0Var.f4316g)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (p0.f(p0Var.f4313d) && Float.intBitsToFloat(i7) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    edgeEffectE = p0Var.e();
                    fIntBitsToFloat4 = Float.intBitsToFloat(i7);
                    if (edgeEffectE instanceof x0) {
                        x0Var2 = (x0) edgeEffectE;
                        f3 = x0Var2.b + fIntBitsToFloat4;
                        x0Var2.b = f3;
                        if (Math.abs(f3) > x0Var2.f5327a) {
                            x0Var2.onRelease();
                        }
                    } else {
                        edgeEffectE.onRelease();
                    }
                    if (!zF || p0.f(p0Var.f4313d)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (p0.f(p0Var.f4314e) && Float.intBitsToFloat(i7) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    edgeEffectB = p0Var.b();
                    fIntBitsToFloat3 = Float.intBitsToFloat(i7);
                    if (edgeEffectB instanceof x0) {
                        x0Var = (x0) edgeEffectB;
                        f2 = x0Var.b + fIntBitsToFloat3;
                        x0Var.b = f2;
                        if (Math.abs(f2) > x0Var.f5327a) {
                            x0Var.onRelease();
                        }
                    } else {
                        edgeEffectB.onRelease();
                    }
                    if (!zF || p0.f(p0Var.f4314e)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (!zF && !z) {
                    z5 = false;
                }
                z = z5;
            }
            if (z) {
                e();
            }
            return androidx.compose.ui.geometry.b.g(jFloatToRawIntBits, j5);
        }
        j3 = 4294967295L;
        fIntBitsToFloat = 0.0f;
        i3 = (int) (j2 >> 32);
        if (Float.intBitsToFloat(i3) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fIntBitsToFloat2 = 0.0f;
        } else if (!p0.g(p0Var.f4315f)) {
            if (p0.g(p0Var.f4316g)) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fIntBitsToFloat2 = 0.0f;
            }
        } else if (p0.g(p0Var.f4316g)) {
            fIntBitsToFloat2 = 0.0f;
        } else {
            fIntBitsToFloat2 = 0.0f;
        }
        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j3);
        if (!androidx.compose.ui.geometry.b.b(jFloatToRawIntBits, 0L)) {
            e();
        }
        jF = androidx.compose.ui.geometry.b.f(j2, jFloatToRawIntBits);
        androidx.compose.foundation.gestures.j1 j1Var3 = (androidx.compose.foundation.gestures.j1) g1Var.b;
        long j6 = new androidx.compose.ui.geometry.b(j1Var3.c(j1Var3.f3383k, jF, j1Var3.f3382j)).f6991a;
        jF2 = androidx.compose.ui.geometry.b.f(jF, j6);
        if (Float.intBitsToFloat((int) (jF >> 32)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            a();
        } else {
            a();
        }
        if (i2 == 1) {
            i4 = (int) (jF2 >> 32);
            if (Float.intBitsToFloat(i4) > 0.5f) {
                j4 = jF2;
                h(j4);
            } else {
                j4 = jF2;
                if (Float.intBitsToFloat(i4) < -0.5f) {
                    i(j4);
                } else {
                    z2 = false;
                }
                i5 = (int) (j4 & j3);
                if (Float.intBitsToFloat(i5) > 1056964608) {
                    j(j4);
                } else {
                    if (Float.intBitsToFloat(i5) < -1090519040) {
                        g(j4);
                    } else {
                        z3 = false;
                    }
                    if (z2) {
                    }
                    z = true;
                }
                z3 = true;
                if (z2) {
                }
                z = true;
            }
            z2 = true;
            i5 = (int) (j4 & j3);
            if (Float.intBitsToFloat(i5) > 1056964608) {
                j(j4);
            } else {
                if (Float.intBitsToFloat(i5) < -1090519040) {
                    g(j4);
                } else {
                    z3 = false;
                }
                if (z2) {
                }
                z = true;
            }
            z3 = true;
            if (z2) {
            }
            z = true;
        } else {
            z = false;
        }
        if (!androidx.compose.ui.geometry.b.b(jF, 0L)) {
            if (p0.f(p0Var.f4315f)) {
                zF = false;
            } else {
                zF = false;
            }
            if (p0.f(p0Var.f4316g)) {
                edgeEffectD = p0Var.d();
                fIntBitsToFloat5 = Float.intBitsToFloat(i3);
                if (edgeEffectD instanceof x0) {
                    x0Var3 = (x0) edgeEffectD;
                    f4 = x0Var3.b + fIntBitsToFloat5;
                    x0Var3.b = f4;
                    if (Math.abs(f4) > x0Var3.f5327a) {
                        x0Var3.onRelease();
                    }
                } else {
                    edgeEffectD.onRelease();
                }
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (p0.f(p0Var.f4313d)) {
                edgeEffectE = p0Var.e();
                fIntBitsToFloat4 = Float.intBitsToFloat(i7);
                if (edgeEffectE instanceof x0) {
                    x0Var2 = (x0) edgeEffectE;
                    f3 = x0Var2.b + fIntBitsToFloat4;
                    x0Var2.b = f3;
                    if (Math.abs(f3) > x0Var2.f5327a) {
                        x0Var2.onRelease();
                    }
                } else {
                    edgeEffectE.onRelease();
                }
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (p0.f(p0Var.f4314e)) {
                edgeEffectB = p0Var.b();
                fIntBitsToFloat3 = Float.intBitsToFloat(i7);
                if (edgeEffectB instanceof x0) {
                    x0Var = (x0) edgeEffectB;
                    f2 = x0Var.b + fIntBitsToFloat3;
                    x0Var.b = f2;
                    if (Math.abs(f2) > x0Var.f5327a) {
                        x0Var.onRelease();
                    }
                } else {
                    edgeEffectB.onRelease();
                }
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (!zF) {
                z5 = false;
            }
            z = z5;
        }
        if (z) {
            e();
        }
        return androidx.compose.ui.geometry.b.g(jFloatToRawIntBits, j6);
    }

    public final long d() {
        long jL = this.b;
        if ((9223372034707292159L & jL) == 9205357640488583168L) {
            jL = com.bumptech.glide.e.l(this.f3027g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jL >> 32)) / Float.intBitsToFloat((int) (this.f3027g >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jL & 4294967295L)) / Float.intBitsToFloat((int) (this.f3027g & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public final void e() {
        if (this.f3025e) {
            ((w2) this.f3024d).setValue(Unit.f87273a);
        }
    }

    public final boolean f() {
        p0 p0Var = this.f3023c;
        EdgeEffect edgeEffect = p0Var.f4313d;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? n.b(edgeEffect) : 0.0f) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = p0Var.f4314e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? n.b(edgeEffect2) : 0.0f) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = p0Var.f4315f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? n.b(edgeEffect3) : 0.0f) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = p0Var.f4316g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? n.b(edgeEffect4) : 0.0f) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        return false;
    }

    public final float g(long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (d() >> 32));
        int i2 = (int) (j2 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2) / Float.intBitsToFloat((int) (this.f3027g & 4294967295L));
        EdgeEffect edgeEffectB = this.f3023c.b();
        float fC = -fIntBitsToFloat2;
        float f2 = 1.0f - fIntBitsToFloat;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31) {
            fC = n.c(edgeEffectB, fC, f2);
        } else {
            edgeEffectB.onPull(fC, f2);
        }
        return (i3 >= 31 ? n.b(edgeEffectB) : 0.0f) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.intBitsToFloat((int) (4294967295L & this.f3027g)) * (-fC) : Float.intBitsToFloat(i2);
    }

    public final float h(long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (d() & 4294967295L));
        int i2 = (int) (j2 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2) / Float.intBitsToFloat((int) (this.f3027g >> 32));
        EdgeEffect edgeEffectC = this.f3023c.c();
        float f2 = 1.0f - fIntBitsToFloat;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31) {
            fIntBitsToFloat2 = n.c(edgeEffectC, fIntBitsToFloat2, f2);
        } else {
            edgeEffectC.onPull(fIntBitsToFloat2, f2);
        }
        return (i3 >= 31 ? n.b(edgeEffectC) : 0.0f) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.intBitsToFloat((int) (this.f3027g >> 32)) * fIntBitsToFloat2 : Float.intBitsToFloat(i2);
    }

    public final float i(long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (d() & 4294967295L));
        int i2 = (int) (j2 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2) / Float.intBitsToFloat((int) (this.f3027g >> 32));
        EdgeEffect edgeEffectD = this.f3023c.d();
        float fC = -fIntBitsToFloat2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31) {
            fC = n.c(edgeEffectD, fC, fIntBitsToFloat);
        } else {
            edgeEffectD.onPull(fC, fIntBitsToFloat);
        }
        return (i3 >= 31 ? n.b(edgeEffectD) : 0.0f) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.intBitsToFloat((int) (this.f3027g >> 32)) * (-fC) : Float.intBitsToFloat(i2);
    }

    public final float j(long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (d() >> 32));
        int i2 = (int) (j2 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2) / Float.intBitsToFloat((int) (this.f3027g & 4294967295L));
        EdgeEffect edgeEffectE = this.f3023c.e();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31) {
            fIntBitsToFloat2 = n.c(edgeEffectE, fIntBitsToFloat2, fIntBitsToFloat);
        } else {
            edgeEffectE.onPull(fIntBitsToFloat2, fIntBitsToFloat);
        }
        return (i3 >= 31 ? n.b(edgeEffectE) : 0.0f) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.intBitsToFloat((int) (this.f3027g & 4294967295L)) * fIntBitsToFloat2 : Float.intBitsToFloat(i2);
    }

    public final void k(long j2) {
        boolean zA = androidx.compose.ui.geometry.e.a(this.f3027g, 0L);
        boolean zA2 = androidx.compose.ui.geometry.e.a(j2, this.f3027g);
        this.f3027g = j2;
        if (!zA2) {
            int iB = kotlin.math.c.b(Float.intBitsToFloat((int) (j2 >> 32)));
            long jB = (((long) kotlin.math.c.b(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (((long) iB) << 32);
            p0 p0Var = this.f3023c;
            p0Var.f4312c = jB;
            EdgeEffect edgeEffect = p0Var.f4313d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect2 = p0Var.f4314e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect3 = p0Var.f4315f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
            EdgeEffect edgeEffect4 = p0Var.f4316g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
            EdgeEffect edgeEffect5 = p0Var.f4317h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect6 = p0Var.f4318i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect7 = p0Var.f4319j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
            EdgeEffect edgeEffect8 = p0Var.f4320k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & jB), (int) (jB >> 32));
            }
        }
        if (zA || zA2) {
            return;
        }
        a();
    }
}
