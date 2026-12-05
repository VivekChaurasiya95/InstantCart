package androidx.compose.ui.platform;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y extends androidx.core.view.b implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final androidx.collection.a0 K;
    public final String A;
    public final String B;
    public final com.facebook.applinks.c C;
    public final androidx.collection.b0 D;
    public e2 E;
    public boolean F;
    public final androidx.collection.z G;
    public final defpackage.i H;
    public final ArrayList I;
    public final Function1 J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f8161a;
    public int b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f8162c = new AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AccessibilityManager f8163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f8165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v f8166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.core.view.accessibility.e f8169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.core.view.accessibility.e f8170k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8171l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.collection.b0 f8172m;
    public final androidx.collection.b0 n;
    public final androidx.collection.a1 o;
    public final androidx.collection.a1 p;
    public int q;
    public Integer r;
    public final androidx.collection.h s;
    public final kotlinx.coroutines.channels.b t;
    public boolean u;
    public w v;
    public androidx.collection.b0 w;
    public final androidx.collection.c0 x;
    public final androidx.collection.z y;
    public final androidx.collection.z z;

    static {
        int[] iArr = {androidx.compose.ui.s.accessibility_custom_action_0, androidx.compose.ui.s.accessibility_custom_action_1, androidx.compose.ui.s.accessibility_custom_action_2, androidx.compose.ui.s.accessibility_custom_action_3, androidx.compose.ui.s.accessibility_custom_action_4, androidx.compose.ui.s.accessibility_custom_action_5, androidx.compose.ui.s.accessibility_custom_action_6, androidx.compose.ui.s.accessibility_custom_action_7, androidx.compose.ui.s.accessibility_custom_action_8, androidx.compose.ui.s.accessibility_custom_action_9, androidx.compose.ui.s.accessibility_custom_action_10, androidx.compose.ui.s.accessibility_custom_action_11, androidx.compose.ui.s.accessibility_custom_action_12, androidx.compose.ui.s.accessibility_custom_action_13, androidx.compose.ui.s.accessibility_custom_action_14, androidx.compose.ui.s.accessibility_custom_action_15, androidx.compose.ui.s.accessibility_custom_action_16, androidx.compose.ui.s.accessibility_custom_action_17, androidx.compose.ui.s.accessibility_custom_action_18, androidx.compose.ui.s.accessibility_custom_action_19, androidx.compose.ui.s.accessibility_custom_action_20, androidx.compose.ui.s.accessibility_custom_action_21, androidx.compose.ui.s.accessibility_custom_action_22, androidx.compose.ui.s.accessibility_custom_action_23, androidx.compose.ui.s.accessibility_custom_action_24, androidx.compose.ui.s.accessibility_custom_action_25, androidx.compose.ui.s.accessibility_custom_action_26, androidx.compose.ui.s.accessibility_custom_action_27, androidx.compose.ui.s.accessibility_custom_action_28, androidx.compose.ui.s.accessibility_custom_action_29, androidx.compose.ui.s.accessibility_custom_action_30, androidx.compose.ui.s.accessibility_custom_action_31};
        androidx.collection.a0 a0Var = androidx.collection.o.f2176a;
        androidx.collection.a0 a0Var2 = new androidx.collection.a0(32);
        int i2 = a0Var2.b;
        if (i2 < 0) {
            in.swiggy.android.swiggylynx.utils.f.S("");
            throw null;
        }
        int i3 = i2 + 32;
        a0Var2.b(i3);
        int[] iArr2 = a0Var2.f2098a;
        int i4 = a0Var2.b;
        if (i2 != i4) {
            kotlin.collections.u.e(i3, iArr2, i2, iArr2, i4);
        }
        kotlin.collections.u.h(i2, iArr, 0, iArr2, 12);
        a0Var2.b += 32;
        K = a0Var2;
    }

    public y(u uVar) {
        this.f8161a = uVar;
        Object systemService = uVar.getContext().getSystemService("accessibility");
        systemService.getClass();
        this.f8163d = (AccessibilityManager) systemService;
        this.f8164e = 100L;
        new Handler(Looper.getMainLooper());
        this.f8166g = new v(this);
        this.f8167h = Integer.MIN_VALUE;
        this.f8168i = Integer.MIN_VALUE;
        this.f8172m = new androidx.collection.b0();
        this.n = new androidx.collection.b0();
        this.o = new androidx.collection.a1(0);
        this.p = new androidx.collection.a1(0);
        this.q = -1;
        this.s = new androidx.collection.h(0);
        this.t = kotlinx.coroutines.channels.l.a(1, 6, null);
        this.u = true;
        androidx.collection.b0 b0Var = androidx.collection.q.f2187a;
        b0Var.getClass();
        this.w = b0Var;
        this.x = new androidx.collection.c0();
        this.y = new androidx.collection.z();
        this.z = new androidx.collection.z();
        this.A = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.B = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.C = new com.facebook.applinks.c(4);
        this.D = new androidx.collection.b0();
        this.E = new e2(uVar.getSemanticsOwner().a(), b0Var);
        int i2 = androidx.collection.m.f2164a;
        this.G = new androidx.collection.z();
        uVar.addOnAttachStateChangeListener(this);
        this.H = new defpackage.i(this, 2);
        this.I = new ArrayList();
        this.J = new Function1<d2, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeededLambda$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                d2 d2Var = (d2) obj;
                if (d2Var.b0()) {
                    y yVar = this.b;
                    androidx.compose.ui.node.q1 snapshotObserver = yVar.f8161a.getSnapshotObserver();
                    Function1 function1 = yVar.J;
                    snapshotObserver.f7864a.d(new AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(d2Var, yVar), d2Var, function1);
                }
                return Unit.f87273a;
            }
        };
    }

    public static Rect C(androidx.compose.ui.graphics.i0 i0Var, float f2, float f3) {
        if (!(i0Var instanceof androidx.compose.ui.graphics.p0) && !(i0Var instanceof androidx.compose.ui.graphics.q0)) {
            return null;
        }
        androidx.compose.ui.geometry.c cVarG = i0Var.g();
        return new Rect((int) (cVarG.f6993a + f2), (int) (cVarG.b + f3), (int) (cVarG.f6994c + f2), (int) (cVarG.f6995d + f3));
    }

    public static float[] E(androidx.compose.ui.graphics.i0 i0Var) {
        if (!(i0Var instanceof androidx.compose.ui.graphics.q0)) {
            return null;
        }
        androidx.compose.ui.geometry.d dVar = ((androidx.compose.ui.graphics.q0) i0Var).f7216c;
        long j2 = dVar.f7002h;
        long j3 = dVar.f7001g;
        long j4 = dVar.f7000f;
        long j5 = dVar.f6999e;
        return new float[]{Float.intBitsToFloat((int) (j5 >> 32)), Float.intBitsToFloat((int) (j5 & 4294967295L)), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L))};
    }

    public static Region F(androidx.compose.ui.graphics.i0 i0Var, float f2, float f3) {
        if (i0Var instanceof androidx.compose.ui.graphics.o0) {
            androidx.compose.ui.graphics.o0 o0Var = (androidx.compose.ui.graphics.o0) i0Var;
            androidx.compose.ui.geometry.c cVarH = o0Var.g().h(f2, f3);
            Region region = new Region(new Rect((int) (cVarH.f6993a + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), (int) (cVarH.b + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), (int) (cVarH.f6994c + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), (int) (cVarH.f6995d + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
            Region region2 = new Region();
            androidx.compose.ui.graphics.l lVar = o0Var.f7199c;
            if (lVar instanceof androidx.compose.ui.graphics.l) {
                Path path = lVar.f7125a;
                path.offset(f2, f3);
                region2.setPath(path, region);
                return region2;
            }
            kotlinx.io.a.y("Unable to obtain android.graphics.Path");
        }
        return null;
    }

    public static CharSequence G(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i2 = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i2 = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i2);
                charSequenceSubSequence.getClass();
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static String k(androidx.compose.ui.semantics.t tVar) {
        androidx.compose.ui.text.h hVar;
        if (tVar != null) {
            androidx.compose.ui.semantics.n nVar = tVar.f8248d;
            androidx.collection.p0 p0Var = nVar.f8241a;
            androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.f8255a;
            if (p0Var.c(a0Var)) {
                return androidx.compose.ui.util.a.b((List) nVar.c(a0Var), ",", null, 62);
            }
            androidx.compose.ui.semantics.a0 a0Var2 = androidx.compose.ui.semantics.w.G;
            if (p0Var.c(a0Var2)) {
                androidx.compose.ui.text.h hVar2 = (androidx.compose.ui.text.h) androidx.compose.ui.semantics.o.e(nVar, a0Var2);
                if (hVar2 != null) {
                    return hVar2.b;
                }
            } else {
                List list = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.C);
                if (list != null && (hVar = (androidx.compose.ui.text.h) CollectionsKt.firstOrNull(list)) != null) {
                    return hVar.b;
                }
            }
        }
        return null;
    }

    public static final boolean o(androidx.compose.ui.semantics.l lVar, float f2) {
        Function0 function0 = lVar.f8228a;
        if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || ((Number) function0.invoke()).floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && ((Number) function0.invoke()).floatValue() < ((Number) lVar.b.invoke()).floatValue();
        }
        return true;
    }

    public static final boolean p(androidx.compose.ui.semantics.l lVar) {
        Function0 function0 = lVar.f8228a;
        if (((Number) function0.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return true;
        }
        ((Number) function0.invoke()).floatValue();
        ((Number) lVar.b.invoke()).floatValue();
        return false;
    }

    public static final boolean q(androidx.compose.ui.semantics.l lVar) {
        Function0 function0 = lVar.f8228a;
        if (((Number) function0.invoke()).floatValue() < ((Number) lVar.b.invoke()).floatValue()) {
            return true;
        }
        ((Number) function0.invoke()).floatValue();
        return false;
    }

    public static /* synthetic */ void v(y yVar, int i2, int i3, Integer num, int i4) {
        if ((i4 & 4) != 0) {
            num = null;
        }
        yVar.u(i2, i3, num, null);
    }

    public final void A(androidx.compose.ui.node.f0 f0Var) {
        if (f0Var.H() && !this.f8161a.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(f0Var)) {
            int i2 = f0Var.b;
            androidx.compose.ui.semantics.l lVar = (androidx.compose.ui.semantics.l) this.f8172m.b(i2);
            androidx.compose.ui.semantics.l lVar2 = (androidx.compose.ui.semantics.l) this.n.b(i2);
            if (lVar == null && lVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventF = f(i2, 4096);
            if (lVar != null) {
                accessibilityEventF.setScrollX((int) ((Number) lVar.f8228a.invoke()).floatValue());
                accessibilityEventF.setMaxScrollX((int) ((Number) lVar.b.invoke()).floatValue());
            }
            if (lVar2 != null) {
                accessibilityEventF.setScrollY((int) ((Number) lVar2.f8228a.invoke()).floatValue());
                accessibilityEventF.setMaxScrollY((int) ((Number) lVar2.b.invoke()).floatValue());
            }
            t(accessibilityEventF);
        }
    }

    public final boolean B(androidx.compose.ui.semantics.t tVar, int i2, int i3, boolean z) {
        String strK;
        androidx.compose.ui.semantics.n nVar = tVar.f8248d;
        int i4 = tVar.f8250f;
        androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.m.f8237j;
        if (nVar.f8241a.c(a0Var) && m1.a(tVar)) {
            kotlin.jvm.functions.c cVar = (kotlin.jvm.functions.c) ((androidx.compose.ui.semantics.a) tVar.f8248d.c(a0Var)).b;
            if (cVar != null) {
                return ((Boolean) cVar.invoke(Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i2 != i3 || i3 != this.q) && (strK = k(tVar)) != null) {
            if (i2 < 0 || i2 != i3 || i3 > strK.length()) {
                i2 = -1;
            }
            this.q = i2;
            boolean z2 = strK.length() > 0;
            t(g(r(i4), z2 ? Integer.valueOf(this.q) : null, z2 ? Integer.valueOf(this.q) : null, z2 ? Integer.valueOf(strK.length()) : null, strK));
            x(i4);
            return true;
        }
        return false;
    }

    public final Rect D(float f2, float f3, float f4, float f5) {
        long jFloatToRawIntBits = Float.floatToRawIntBits(f2);
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f3)) & 4294967295L;
        u uVar = this.f8161a;
        long jT = uVar.t(jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
        long jT2 = uVar.t((((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32));
        int i2 = (int) (jT >> 32);
        int i3 = (int) (jT2 >> 32);
        int i4 = (int) (jT & 4294967295L);
        int i5 = (int) (jT2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3))), (int) Math.floor(Math.min(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5))));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    public final void H() {
        long j2;
        long j3;
        long j4;
        char c2;
        long[] jArr;
        long[] jArr2;
        long j5;
        int i2;
        int iNumberOfTrailingZeros;
        char c3;
        androidx.collection.c0 c0Var = new androidx.collection.c0();
        androidx.collection.c0 c0Var2 = this.x;
        int[] iArr = c0Var2.b;
        long[] jArr3 = c0Var2.f2106a;
        int length = jArr3.length - 2;
        androidx.collection.b0 b0Var = this.D;
        int i3 = 8;
        if (length >= 0) {
            int i4 = 0;
            j2 = 128;
            j3 = 255;
            while (true) {
                long j6 = jArr3[i4];
                char c4 = 7;
                j4 = -9187201950435737472L;
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j6 & 255) < 128) {
                            int i7 = iArr[(i4 << 3) + i6];
                            c3 = c4;
                            androidx.compose.ui.semantics.u uVar = (androidx.compose.ui.semantics.u) j().b(i7);
                            androidx.compose.ui.semantics.t tVar = uVar != null ? uVar.f8251a : null;
                            if (tVar != null) {
                                if (!tVar.f8248d.f8241a.c(androidx.compose.ui.semantics.w.f8257d)) {
                                    c0Var.a(i7);
                                    e2 e2Var = (e2) b0Var.b(i7);
                                    w(i7, 32, e2Var != null ? (String) androidx.compose.ui.semantics.o.e(e2Var.f8035a, androidx.compose.ui.semantics.w.f8257d) : null);
                                }
                            } else {
                                c0Var.a(i7);
                                e2 e2Var2 = (e2) b0Var.b(i7);
                                w(i7, 32, e2Var2 != null ? (String) androidx.compose.ui.semantics.o.e(e2Var2.f8035a, androidx.compose.ui.semantics.w.f8257d) : null);
                            }
                        } else {
                            c3 = c4;
                        }
                        j6 >>= 8;
                        i6++;
                        c4 = c3;
                    }
                    c2 = c4;
                    if (i5 != 8) {
                        break;
                    }
                } else {
                    c2 = 7;
                }
                if (i4 == length) {
                    break;
                } else {
                    i4++;
                }
            }
        } else {
            j2 = 128;
            j3 = 255;
            j4 = -9187201950435737472L;
            c2 = 7;
        }
        int[] iArr2 = c0Var.b;
        long[] jArr4 = c0Var.f2106a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i8 = 0;
            while (true) {
                long j7 = jArr4[i8];
                if ((((~j7) << c2) & j7 & j4) != j4) {
                    int i9 = 8 - ((~(i8 - length2)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j7 & j3) < j2) {
                            int i11 = iArr2[(i8 << 3) + i10];
                            int iHashCode = Integer.hashCode(i11) * (-862048943);
                            int i12 = iHashCode ^ (iHashCode << 16);
                            int i13 = i12 & 127;
                            int i14 = c0Var2.f2107c;
                            int i15 = (i12 >>> 7) & i14;
                            i2 = i3;
                            int i16 = 0;
                            while (true) {
                                long[] jArr5 = c0Var2.f2106a;
                                int i17 = i15 >> 3;
                                jArr2 = jArr4;
                                int i18 = (i15 & 7) << 3;
                                j5 = j7;
                                long j8 = (jArr5[i17] >>> i18) | ((jArr5[i17 + 1] << (64 - i18)) & ((-i18) >> 63));
                                int i19 = i14;
                                long j9 = (((long) i13) * 72340172838076673L) ^ j8;
                                long j10 = (j9 - 72340172838076673L) & (~j9) & j4;
                                while (j10 != 0) {
                                    iNumberOfTrailingZeros = (i15 + (Long.numberOfTrailingZeros(j10) >> 3)) & i19;
                                    int i20 = i19;
                                    if (c0Var2.b[iNumberOfTrailingZeros] == i11) {
                                        break;
                                    }
                                    j10 &= j10 - 1;
                                    i19 = i20;
                                }
                                int i21 = i19;
                                if ((j8 & ((~j8) << 6) & j4) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i16 += 8;
                                i15 = (i15 + i16) & i21;
                                jArr4 = jArr2;
                                i14 = i21;
                                j7 = j5;
                            }
                            int i22 = iNumberOfTrailingZeros;
                            if (i22 >= 0) {
                                c0Var2.h(i22);
                            }
                        } else {
                            jArr2 = jArr4;
                            j5 = j7;
                            i2 = i3;
                        }
                        j7 = j5 >> i2;
                        i10++;
                        i3 = i2;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i9 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i8 == length2) {
                    break;
                }
                i8++;
                jArr4 = jArr;
                i3 = 8;
            }
        }
        b0Var.c();
        androidx.collection.p pVarJ = j();
        int[] iArr3 = pVarJ.b;
        Object[] objArr = pVarJ.f2179c;
        long[] jArr6 = pVarJ.f2178a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i23 = 0;
            while (true) {
                long j11 = jArr6[i23];
                if ((((~j11) << c2) & j11 & j4) != j4) {
                    int i24 = 8 - ((~(i23 - length3)) >>> 31);
                    for (int i25 = 0; i25 < i24; i25++) {
                        if ((j11 & j3) < j2) {
                            int i26 = (i23 << 3) + i25;
                            int i27 = iArr3[i26];
                            androidx.compose.ui.semantics.t tVar2 = ((androidx.compose.ui.semantics.u) objArr[i26]).f8251a;
                            androidx.compose.ui.semantics.n nVar = tVar2.f8248d;
                            androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.f8257d;
                            if (nVar.f8241a.c(a0Var) && c0Var2.a(i27)) {
                                w(i27, 16, (String) tVar2.f8248d.c(a0Var));
                            }
                            b0Var.i(i27, new e2(tVar2, j()));
                        }
                        j11 >>= 8;
                    }
                    if (i24 != 8) {
                        break;
                    }
                }
                if (i23 == length3) {
                    break;
                } else {
                    i23++;
                }
            }
        }
        this.E = new e2(this.f8161a.getSemanticsOwner().a(), j());
    }

    public final void a(int i2, androidx.core.view.accessibility.e eVar, String str, Bundle bundle) {
        androidx.compose.ui.semantics.t tVar;
        androidx.compose.ui.graphics.z0 z0Var;
        AccessibilityNodeInfo accessibilityNodeInfo = eVar.f9883a;
        androidx.compose.ui.semantics.u uVar = (androidx.compose.ui.semantics.u) j().b(i2);
        if (uVar == null || (tVar = uVar.f8251a) == null) {
            return;
        }
        androidx.compose.ui.semantics.n nVar = tVar.f8248d;
        androidx.collection.p0 p0Var = nVar.f8241a;
        String strK = k(tVar);
        if (Intrinsics.e(str, this.A)) {
            int iD = this.y.d(i2);
            if (iD != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD);
                return;
            }
            return;
        }
        if (Intrinsics.e(str, this.B)) {
            int iD2 = this.z.d(i2);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        boolean zC = p0Var.c(androidx.compose.ui.semantics.m.f8229a);
        u uVar2 = this.f8161a;
        if (zC && bundle != null && Intrinsics.e(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i4 > 0 && i3 >= 0) {
                if (i3 < (strK != null ? strK.length() : Integer.MAX_VALUE)) {
                    androidx.compose.ui.text.x0 x0VarZ = com.facebook.appevents.c.z(nVar);
                    if (x0VarZ == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    int i5 = 0;
                    while (i5 < i4) {
                        int i6 = i3 + i5;
                        RectF rectF = null;
                        if (i6 >= x0VarZ.f8700a.f8684a.b.length()) {
                            arrayList.add(null);
                            i3 = i3;
                            i4 = i4;
                        } else {
                            androidx.compose.ui.geometry.c cVarI = x0VarZ.b(i6).i(tVar.m());
                            androidx.compose.ui.geometry.c cVarG = tVar.g();
                            androidx.compose.ui.geometry.c cVarE = cVarI.g(cVarG) ? cVarI.e(cVarG) : null;
                            if (cVarE != null) {
                                long jT = uVar2.t((((long) Float.floatToRawIntBits(cVarE.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(cVarE.f6993a)) << 32));
                                long jT2 = uVar2.t((((long) Float.floatToRawIntBits(cVarE.f6995d)) & 4294967295L) | (((long) Float.floatToRawIntBits(cVarE.f6994c)) << 32));
                                int i7 = (int) (jT >> 32);
                                int i8 = (int) (jT2 >> 32);
                                int i9 = (int) (jT & 4294967295L);
                                int i10 = (int) (jT2 & 4294967295L);
                                rectF = new RectF(Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), Math.min(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)), Math.max(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), Math.max(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)));
                            }
                            arrayList.add(rectF);
                        }
                        i5++;
                        i3 = i3;
                        i4 = i4;
                    }
                    accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.A;
        if (p0Var.c(a0Var) && bundle != null && Intrinsics.e(str, "androidx.compose.ui.semantics.testTag")) {
            String str2 = (String) androidx.compose.ui.semantics.o.e(nVar, a0Var);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (Intrinsics.e(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, tVar.f8250f);
            return;
        }
        if (Intrinsics.e(str, "androidx.compose.ui.semantics.shapeType")) {
            androidx.compose.ui.graphics.z0 z0Var2 = (androidx.compose.ui.graphics.z0) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.Q);
            if (z0Var2 != null) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                androidx.compose.ui.geometry.c cVarL = l(tVar, rect, z0Var2);
                float f2 = cVarL.b;
                float f3 = cVarL.f6993a;
                androidx.compose.ui.graphics.i0 i0VarA = z0Var2.a(cVarL.c(), tVar.f8247c.A, uVar2.getDensity());
                if (i0VarA instanceof androidx.compose.ui.graphics.p0) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", C(i0VarA, f3, f2));
                    return;
                } else if (i0VarA instanceof androidx.compose.ui.graphics.q0) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", C(i0VarA, f3, f2));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", E(i0VarA));
                    return;
                } else if (!(i0VarA instanceof androidx.compose.ui.graphics.o0)) {
                    androidx.work.impl.model.p.j();
                    return;
                } else {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", F(i0VarA, f3, f2));
                    return;
                }
            }
            return;
        }
        if (Intrinsics.e(str, "androidx.compose.ui.semantics.shapeRect")) {
            androidx.compose.ui.graphics.z0 z0Var3 = (androidx.compose.ui.graphics.z0) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.Q);
            if (z0Var3 != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                androidx.compose.ui.geometry.c cVarL2 = l(tVar, rect2, z0Var3);
                Rect rectC = C(z0Var3.a(cVarL2.c(), tVar.f8247c.A, uVar2.getDensity()), cVarL2.f6993a, cVarL2.b);
                if (rectC != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectC);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.e(str, "androidx.compose.ui.semantics.shapeCorners")) {
            androidx.compose.ui.graphics.z0 z0Var4 = (androidx.compose.ui.graphics.z0) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.Q);
            if (z0Var4 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                float[] fArrE = E(z0Var4.a(l(tVar, rect3, z0Var4).c(), tVar.f8247c.A, uVar2.getDensity()));
                if (fArrE != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrE);
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.e(str, "androidx.compose.ui.semantics.shapeRegion") || (z0Var = (androidx.compose.ui.graphics.z0) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.Q)) == null) {
            return;
        }
        Rect rect4 = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect4);
        androidx.compose.ui.geometry.c cVarL3 = l(tVar, rect4, z0Var);
        Region regionF = F(z0Var.a(cVarL3.c(), tVar.f8247c.A, uVar2.getDensity()), cVarL3.f6993a, cVarL3.b);
        if (regionF != null) {
            accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionF);
        }
    }

    public final Rect b(androidx.compose.ui.semantics.u uVar) {
        androidx.compose.ui.unit.l lVar = uVar.b;
        return D(lVar.f8734a, lVar.b, lVar.f8735c, lVar.f8736d);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x007d, B:35:0x008c, B:38:0x009b, B:39:0x00a2, B:20:0x0040, B:23:0x0047), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0078 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x007d, B:35:0x008c, B:38:0x009b, B:39:0x00a2, B:20:0x0040, B:23:0x0047), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007d A[Catch: all -> 0x0032, LOOP:0: B:33:0x007b->B:34:0x007d, LOOP_END, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x007d, B:35:0x008c, B:38:0x009b, B:39:0x00a2, B:20:0x0040, B:23:0x0047), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0099 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bb, code lost:
    
        if (kotlinx.coroutines.n.l(r7, r0) == r1) goto L41;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00bb -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ContinuationImpl continuationImpl) {
        AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1;
        androidx.collection.c0 c0Var;
        kotlinx.coroutines.channels.a aVar;
        androidx.collection.c0 c0Var2;
        kotlinx.coroutines.channels.a aVar2;
        int i2;
        int i3;
        Handler handler;
        Object objB;
        if (continuationImpl instanceof AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1) {
            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 = (AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1) continuationImpl;
            int i4 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7930e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7930e = i4 - Integer.MIN_VALUE;
            } else {
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 = new AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1(this, continuationImpl);
            }
        } else {
            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 = new AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1(this, continuationImpl);
        }
        Object obj = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7928c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7930e;
        androidx.collection.h hVar = this.s;
        try {
            if (i5 == 0) {
                kotlin.l.b(obj);
                c0Var = new androidx.collection.c0();
                kotlinx.coroutines.channels.b bVar = this.t;
                bVar.getClass();
                aVar = new kotlinx.coroutines.channels.a(bVar);
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7927a = c0Var;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.b = aVar;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7930e = 1;
                objB = aVar.b(androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1);
                if (objB == coroutineSingletons) {
                    kotlinx.coroutines.channels.a aVar3 = aVar;
                    c0Var2 = c0Var;
                    obj = objB;
                    aVar2 = aVar3;
                    if (!((Boolean) obj).booleanValue()) {
                        hVar.clear();
                        return Unit.f87273a;
                    }
                    aVar2.c();
                    if (m()) {
                        i2 = hVar.f2139c;
                        for (i3 = 0; i3 < i2; i3++) {
                            androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) hVar.b[i3];
                            z(f0Var, c0Var2);
                            A(f0Var);
                        }
                        c0Var2.b();
                        handler = this.f8161a.getHandler();
                        if (!this.F) {
                            this.F = true;
                            handler.post(this.H);
                        }
                    }
                    hVar.clear();
                    this.f8172m.c();
                    this.n.c();
                    long j2 = this.f8164e;
                    androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7927a = c0Var2;
                    androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.b = aVar2;
                    androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7930e = 2;
                }
                return coroutineSingletons;
            }
            if (i5 == 1) {
                aVar2 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.b;
                c0Var2 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7927a;
                kotlin.l.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    hVar.clear();
                    return Unit.f87273a;
                }
                aVar2.c();
                if (m()) {
                    i2 = hVar.f2139c;
                    while (i3 < i2) {
                        androidx.compose.ui.node.f0 f0Var2 = (androidx.compose.ui.node.f0) hVar.b[i3];
                        z(f0Var2, c0Var2);
                        A(f0Var2);
                    }
                    c0Var2.b();
                    handler = this.f8161a.getHandler();
                    if (!this.F && handler != null) {
                        this.F = true;
                        handler.post(this.H);
                    }
                }
                hVar.clear();
                this.f8172m.c();
                this.n.c();
                long j3 = this.f8164e;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7927a = c0Var2;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.b = aVar2;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7930e = 2;
            } else {
                if (i5 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar2 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.b;
                c0Var2 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7927a;
                kotlin.l.b(obj);
            }
            c0Var = c0Var2;
            aVar = aVar2;
            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7927a = c0Var;
            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.b = aVar;
            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7930e = 1;
            objB = aVar.b(androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1);
            if (objB == coroutineSingletons) {
                kotlinx.coroutines.channels.a aVar4 = aVar;
                c0Var2 = c0Var;
                obj = objB;
                aVar2 = aVar4;
                if (!((Boolean) obj).booleanValue()) {
                    hVar.clear();
                    return Unit.f87273a;
                }
                aVar2.c();
                if (m()) {
                    i2 = hVar.f2139c;
                    while (i3 < i2) {
                        androidx.compose.ui.node.f0 f0Var3 = (androidx.compose.ui.node.f0) hVar.b[i3];
                        z(f0Var3, c0Var2);
                        A(f0Var3);
                    }
                    c0Var2.b();
                    handler = this.f8161a.getHandler();
                    if (!this.F) {
                        this.F = true;
                        handler.post(this.H);
                    }
                }
                hVar.clear();
                this.f8172m.c();
                this.n.c();
                long j4 = this.f8164e;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7927a = c0Var2;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.b = aVar2;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.f7930e = 2;
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            hVar.clear();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    public final boolean d(long j2, int i2, boolean z) {
        androidx.compose.ui.semantics.a0 a0Var;
        int i3;
        androidx.compose.ui.semantics.l lVar;
        if (Intrinsics.e(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            androidx.collection.p pVarJ = j();
            if (!androidx.compose.ui.geometry.b.b(j2, 9205357640488583168L) && (((9223372034707292159L & j2) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                if (z) {
                    a0Var = androidx.compose.ui.semantics.w.w;
                } else {
                    if (z) {
                        androidx.work.impl.model.p.j();
                        return false;
                    }
                    a0Var = androidx.compose.ui.semantics.w.v;
                }
                Object[] objArr = pVarJ.f2179c;
                long[] jArr = pVarJ.f2178a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j3 = jArr[i4];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((255 & j3) < 128) {
                                    androidx.compose.ui.semantics.u uVar = (androidx.compose.ui.semantics.u) objArr[(i4 << 3) + i7];
                                    androidx.compose.ui.unit.l lVar2 = uVar.b;
                                    float f2 = lVar2.f8734a;
                                    i3 = i5;
                                    float f3 = lVar2.b;
                                    float f4 = lVar2.f8735c;
                                    float f5 = lVar2.f8736d;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
                                    if (((fIntBitsToFloat2 < f5) & (fIntBitsToFloat >= f2) & (fIntBitsToFloat < f4) & (fIntBitsToFloat2 >= f3)) && (lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(uVar.f8251a.f8248d, a0Var)) != null) {
                                        Function0 function0 = lVar.f8228a;
                                        if (i2 < 0) {
                                            if (((Number) function0.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                                z2 = true;
                                            }
                                        } else if (((Number) function0.invoke()).floatValue() < ((Number) lVar.b.invoke()).floatValue()) {
                                            z2 = true;
                                        }
                                    }
                                } else {
                                    i3 = i5;
                                }
                                j3 >>= i3;
                                i7++;
                                i5 = i3;
                            }
                            if (i6 != i5) {
                                return z2;
                            }
                        }
                        if (i4 == length) {
                            return z2;
                        }
                        i4++;
                    }
                }
            }
        }
        return false;
    }

    public final void e() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (m()) {
                s(this.f8161a.getSemanticsOwner().a(), this.E);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                y(j());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    H();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent f(int i2, int i3) {
        androidx.compose.ui.semantics.u uVar;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i3);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        u uVar2 = this.f8161a;
        accessibilityEventObtain.setPackageName(uVar2.getContext().getPackageName());
        accessibilityEventObtain.setSource(uVar2, i2);
        if (m() && (uVar = (androidx.compose.ui.semantics.u) j().b(i2)) != null) {
            androidx.compose.ui.semantics.t tVar = uVar.f8251a;
            accessibilityEventObtain.setPassword(tVar.f8248d.f8241a.c(androidx.compose.ui.semantics.w.L));
            in.swiggy.android.feature.home.bookinghud.f.Q(accessibilityEventObtain, Intrinsics.e(androidx.compose.ui.semantics.o.e(tVar.f8248d, androidx.compose.ui.semantics.w.o), Boolean.TRUE));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent g(int i2, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventF = f(i2, 8192);
        if (num != null) {
            accessibilityEventF.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventF.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventF.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventF.getText().add(charSequence);
        }
        return accessibilityEventF;
    }

    @Override // androidx.core.view.b
    public final androidx.core.view.accessibility.h getAccessibilityNodeProvider(View view) {
        return this.f8166g;
    }

    public final int h(androidx.compose.ui.semantics.t tVar) {
        androidx.compose.ui.semantics.n nVar = tVar.f8248d;
        if (!nVar.f8241a.c(androidx.compose.ui.semantics.w.f8255a)) {
            androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.H;
            if (nVar.f8241a.c(a0Var)) {
                return (int) (((androidx.compose.ui.text.a1) nVar.c(a0Var)).f8309a & 4294967295L);
            }
        }
        return this.q;
    }

    public final int i(androidx.compose.ui.semantics.t tVar) {
        androidx.compose.ui.semantics.n nVar = tVar.f8248d;
        if (!nVar.f8241a.c(androidx.compose.ui.semantics.w.f8255a)) {
            androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.H;
            if (nVar.f8241a.c(a0Var)) {
                return (int) (((androidx.compose.ui.text.a1) nVar.c(a0Var)).f8309a >> 32);
            }
        }
        return this.q;
    }

    public final androidx.collection.p j() {
        if (this.u) {
            this.u = false;
            u uVar = this.f8161a;
            this.w = androidx.compose.ui.semantics.o.a(uVar.getSemanticsOwner(), AndroidComposeViewAccessibilityDelegateCompat$currentSemanticsNodes$1.b);
            if (m()) {
                final androidx.collection.b0 b0Var = this.w;
                final Resources resources = uVar.getContext().getResources();
                androidx.collection.z zVar = this.y;
                zVar.a();
                androidx.collection.z zVar2 = this.z;
                zVar2.a();
                androidx.compose.ui.semantics.u uVar2 = (androidx.compose.ui.semantics.u) b0Var.b(-1);
                androidx.compose.ui.semantics.t tVar = uVar2 != null ? uVar2.f8251a : null;
                tVar.getClass();
                ArrayList arrayListB = androidx.compose.ui.semantics.c0.b(tVar, new Function1<androidx.compose.ui.semantics.t, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$setTraversalValues$semanticsOrderList$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(b0Var.a(((androidx.compose.ui.semantics.t) obj).f8250f));
                    }
                }, new Function1<androidx.compose.ui.semantics.t, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$setTraversalValues$semanticsOrderList$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(m1.b((androidx.compose.ui.semantics.t) obj, resources));
                    }
                }, kotlin.collections.z.c(tVar));
                int i2 = 1;
                int size = arrayListB.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i3 = ((androidx.compose.ui.semantics.t) arrayListB.get(i2 - 1)).f8250f;
                        int i4 = ((androidx.compose.ui.semantics.t) arrayListB.get(i2)).f8250f;
                        zVar.f(i3, i4);
                        zVar2.f(i4, i3);
                        if (i2 == size) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return this.w;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0077 A[LOOP:0: B:4:0x0016->B:36:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x007a A[EDGE_INSN: B:47:0x007a->B:37:0x007a BREAK  A[LOOP:0: B:4:0x0016->B:36:0x0077], SYNTHETIC] */
    public final androidx.compose.ui.geometry.c l(androidx.compose.ui.semantics.t tVar, Rect rect, androidx.compose.ui.graphics.z0 z0Var) {
        x xVar = new x(z0Var);
        androidx.compose.ui.node.f0 f0Var = tVar.f8247c;
        androidx.compose.ui.p pVar = (androidx.compose.ui.p) f0Var.G.f7783g;
        androidx.compose.ui.node.i iVar = null;
        if ((pVar.f7913d & 8) != 0) {
            loop0: while (pVar != null) {
                if ((pVar.f7912c & 8) == 0) {
                    if ((pVar.f7913d & 8) != 0) {
                        break;
                        break;
                    }
                    pVar = pVar.f7915f;
                } else {
                    androidx.compose.ui.p pVarC = pVar;
                    androidx.compose.runtime.collection.c cVar = null;
                    while (pVarC != null) {
                        if (pVarC instanceof androidx.compose.ui.node.x1) {
                            ((androidx.compose.ui.node.x1) pVarC).I0(xVar);
                            if (xVar.b()) {
                                iVar = pVarC;
                                break loop0;
                            }
                        } else if ((pVarC.f7912c & 8) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                            int i2 = 0;
                            for (androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                if ((pVar2.f7912c & 8) != 0) {
                                    i2++;
                                    if (i2 == 1) {
                                        pVarC = pVar2;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                        }
                                        if (pVarC != null) {
                                            cVar.b(pVarC);
                                            pVarC = null;
                                        }
                                        cVar.b(pVar2);
                                    }
                                }
                            }
                            if (i2 == 1) {
                            }
                        }
                        pVarC = androidx.compose.ui.node.k.c(cVar);
                    }
                    if ((pVar.f7913d & 8) != 0) {
                        break;
                    }
                    pVar = pVar.f7915f;
                }
            }
        }
        androidx.compose.ui.node.i iVar2 = (androidx.compose.ui.node.x1) iVar;
        if (iVar2 == null || !((androidx.compose.ui.p) iVar2).f7911a.n) {
            return com.facebook.internal.x.q((androidx.compose.ui.node.g1) f0Var.G.f7781e, false);
        }
        androidx.compose.ui.node.g1 g1VarI = androidx.compose.ui.node.k.i(iVar2);
        androidx.compose.ui.geometry.c cVarG = com.facebook.internal.x.O(g1VarI).G(g1VarI, false);
        Rect rectD = D(cVarG.f6993a, cVarG.b, cVarG.f6994c, cVarG.f6995d);
        float f2 = rectD.left - rect.left;
        float f3 = rectD.top - rect.top;
        return new androidx.compose.ui.geometry.c(f2, f3, rectD.width() + f2, rectD.height() + f3);
    }

    public final boolean m() {
        AccessibilityManager accessibilityManager = this.f8163d;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.f8165f;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.f8165f = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    public final void n(androidx.compose.ui.node.f0 f0Var) {
        if (this.s.add(f0Var)) {
            this.t.g(Unit.f87273a);
        }
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.f8165f = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.f8165f = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.f8163d;
        if (accessibilityManager.isEnabled()) {
            this.f8165f = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.f8161a.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.H);
        AccessibilityManager accessibilityManager = this.f8163d;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    public final int r(int i2) {
        if (i2 == this.f8161a.getSemanticsOwner().a().f8250f) {
            return -1;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d A[LOOP:1: B:15:0x004f->B:28:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0090 A[EDGE_INSN: B:44:0x0090->B:29:0x0090 BREAK  A[LOOP:1: B:15:0x004f->B:28:0x008d], SYNTHETIC] */
    public final void s(androidx.compose.ui.semantics.t tVar, e2 e2Var) {
        int[] iArr = androidx.collection.r.f2192a;
        androidx.collection.c0 c0Var = new androidx.collection.c0();
        List listJ = androidx.compose.ui.semantics.t.j(4, tVar);
        int size = listJ.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.compose.ui.semantics.t tVar2 = (androidx.compose.ui.semantics.t) listJ.get(i2);
            androidx.collection.p pVarJ = j();
            int i3 = tVar2.f8250f;
            if (pVarJ.a(i3)) {
                if (!e2Var.b.c(i3)) {
                    n(tVar.f8247c);
                    return;
                }
                c0Var.a(i3);
            }
        }
        androidx.collection.c0 c0Var2 = e2Var.b;
        int[] iArr2 = c0Var2.b;
        long[] jArr = c0Var2.f2106a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j2 = jArr[i4];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j2) < 128 && !c0Var.c(iArr2[(i4 << 3) + i6])) {
                            n(tVar.f8247c);
                            return;
                        }
                        j2 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        List listJ2 = androidx.compose.ui.semantics.t.j(4, tVar);
        int size2 = listJ2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            androidx.compose.ui.semantics.t tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i7);
            e2 e2Var2 = (e2) this.D.b(tVar3.f8250f);
            if (e2Var2 != null && j().a(tVar3.f8250f)) {
                s(tVar3, e2Var2);
            }
        }
    }

    public final boolean t(AccessibilityEvent accessibilityEvent) {
        if (!m()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f8171l = true;
        }
        try {
            return ((Boolean) ((AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1) this.f8162c).invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.f8171l = false;
        }
    }

    public final boolean u(int i2, int i3, Integer num, List list) {
        if (i2 == Integer.MIN_VALUE || !m()) {
            return false;
        }
        AccessibilityEvent accessibilityEventF = f(i2, i3);
        if (num != null) {
            accessibilityEventF.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventF.setContentDescription(androidx.compose.ui.util.a.b(list, ",", null, 62));
        }
        return t(accessibilityEventF);
    }

    public final void w(int i2, int i3, String str) {
        AccessibilityEvent accessibilityEventF = f(r(i2), 32);
        accessibilityEventF.setContentChangeTypes(i3);
        if (str != null) {
            accessibilityEventF.getText().add(str);
        }
        t(accessibilityEventF);
    }

    public final void x(int i2) {
        w wVar = this.v;
        if (wVar != null) {
            if (i2 != wVar.d().f8250f) {
                return;
            }
            if (SystemClock.uptimeMillis() - wVar.f() <= 1000) {
                AccessibilityEvent accessibilityEventF = f(r(wVar.d().f8250f), 131072);
                accessibilityEventF.setFromIndex(wVar.b());
                accessibilityEventF.setToIndex(wVar.e());
                accessibilityEventF.setAction(wVar.a());
                accessibilityEventF.setMovementGranularity(wVar.c());
                accessibilityEventF.getText().add(k(wVar.d()));
                t(accessibilityEventF);
            }
        }
        this.v = null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:106:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:114:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:117:0x02e6 A[LOOP:4: B:112:0x02d5->B:117:0x02e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:125:0x0308 A[LOOP:5: B:120:0x02f0->B:125:0x0308, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:129:0x0327 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x032e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0332 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0338  */
    /* JADX WARN: Code duplicated, block: B:139:0x033b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x033d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0380 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x0382  */
    /* JADX WARN: Code duplicated, block: B:148:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:149:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:151:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:153:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:159:0x041a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0425  */
    /* JADX WARN: Code duplicated, block: B:163:0x042d  */
    /* JADX WARN: Code duplicated, block: B:184:0x04d4 A[PHI: r36
  0x04d4: PHI (r36v8 boolean) = (r36v7 boolean), (r36v7 boolean), (r36v9 boolean) binds: [B:186:0x04dc, B:204:0x050a, B:183:0x04d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:203:0x0508  */
    /* JADX WARN: Code duplicated, block: B:210:0x0537  */
    /* JADX WARN: Code duplicated, block: B:235:0x0613  */
    /* JADX WARN: Code duplicated, block: B:255:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x02ef A[EDGE_INSN: B:256:0x02ef->B:119:0x02ef BREAK  A[LOOP:4: B:112:0x02d5->B:117:0x02e6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x030b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x030d A[EDGE_INSN: B:258:0x030d->B:127:0x030d BREAK  A[LOOP:5: B:120:0x02f0->B:125:0x0308], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0119  */
    /* JADX WARN: Code duplicated, block: B:47:0x0121  */
    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0132  */
    /* JADX WARN: Code duplicated, block: B:52:0x013a  */
    /* JADX WARN: Code duplicated, block: B:53:0x014d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0159  */
    /* JADX WARN: Code duplicated, block: B:59:0x017f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0187  */
    /* JADX WARN: Code duplicated, block: B:62:0x0197  */
    /* JADX WARN: Code duplicated, block: B:64:0x019f  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x01da  */
    /* JADX WARN: Code duplicated, block: B:78:0x0203  */
    /* JADX WARN: Code duplicated, block: B:79:0x0208  */
    /* JADX WARN: Code duplicated, block: B:82:0x0219  */
    /* JADX WARN: Code duplicated, block: B:83:0x0221  */
    /* JADX WARN: Code duplicated, block: B:85:0x0225  */
    /* JADX WARN: Code duplicated, block: B:87:0x022a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0237  */
    /* JADX WARN: Code duplicated, block: B:90:0x0246  */
    /* JADX WARN: Code duplicated, block: B:92:0x0263  */
    /* JADX WARN: Code duplicated, block: B:94:0x0273  */
    /* JADX WARN: Code duplicated, block: B:95:0x028d  */
    /* JADX WARN: Code duplicated, block: B:97:0x029e  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a8  */
    public final void y(androidx.collection.p pVar) {
        Integer num;
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        Integer num2;
        int i2;
        int i3;
        Integer num3;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i4;
        int i5;
        int i6;
        Integer num4;
        boolean z;
        int i7;
        androidx.compose.ui.semantics.n nVar;
        boolean z2;
        boolean z3;
        androidx.collection.p0 p0Var;
        androidx.collection.p0 p0Var2;
        int i8;
        ArrayList arrayList3;
        long j2;
        int i9;
        androidx.compose.ui.semantics.t tVar;
        int i10;
        boolean z4;
        androidx.compose.ui.semantics.a0 a0Var;
        androidx.compose.ui.semantics.a0 a0Var2;
        androidx.compose.ui.semantics.a0 a0Var3;
        String str;
        androidx.compose.ui.semantics.n nVar2;
        androidx.compose.ui.semantics.a0 a0Var4;
        d2 d2VarT;
        boolean z5;
        boolean z6;
        kotlin.f fVar;
        int i11;
        androidx.compose.ui.text.h hVar;
        String str2;
        int i12;
        androidx.compose.ui.semantics.n nVar3;
        androidx.compose.ui.text.h hVar2;
        CharSequence charSequence;
        CharSequence charSequenceG;
        int length;
        Integer num5;
        int length2;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean zC;
        boolean z7;
        boolean z8;
        AccessibilityEvent accessibilityEventG;
        androidx.compose.ui.semantics.k kVar;
        boolean z9;
        AccessibilityEvent accessibilityEventF;
        List list;
        String strB;
        List list2;
        String strB2;
        String str3;
        boolean zC2;
        int i17;
        androidx.collection.p pVar2 = pVar;
        Integer num6 = 64;
        ArrayList arrayList4 = this.I;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr3 = pVar2.b;
        long[] jArr3 = pVar2.f2178a;
        int i18 = 2;
        int length3 = jArr3.length - 2;
        int i19 = 0;
        Integer num7 = 0;
        if (length3 < 0) {
            return;
        }
        int i20 = 0;
        while (true) {
            long j3 = jArr3[i20];
            int i21 = i18;
            int i22 = length3;
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i23 = 8;
                int i24 = 8 - ((~(i20 - i22)) >>> 31);
                long j4 = j3;
                int i25 = i19;
                while (i25 < i24) {
                    if ((j4 & 255) < 128) {
                        int i26 = iArr3[(i20 << 3) + i25];
                        e2 e2Var = (e2) this.D.b(i26);
                        if (e2Var == null) {
                            i3 = i25;
                            num3 = num6;
                            arrayList2 = arrayList5;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i4 = i23;
                            i5 = i24;
                            i6 = i20;
                            num4 = num7;
                        } else {
                            androidx.compose.ui.semantics.n nVar4 = e2Var.f8035a;
                            androidx.collection.p0 p0Var3 = nVar4.f8241a;
                            androidx.compose.ui.semantics.u uVar = (androidx.compose.ui.semantics.u) pVar2.b(i26);
                            int i27 = i23;
                            androidx.compose.ui.semantics.t tVar2 = uVar != null ? uVar.f8251a : null;
                            if (tVar2 == null) {
                                throw androidx.camera.camera2.internal.l.A("no value for specified key");
                            }
                            androidx.compose.ui.semantics.n nVar5 = tVar2.f8248d;
                            int i28 = tVar2.f8250f;
                            iArr2 = iArr3;
                            androidx.collection.p0 p0Var4 = nVar5.f8241a;
                            jArr2 = jArr3;
                            Object[] objArr = p0Var4.b;
                            Object[] objArr2 = p0Var4.f2183c;
                            long[] jArr4 = p0Var4.f2182a;
                            i3 = i25;
                            int length4 = jArr4.length - 2;
                            if (length4 >= 0) {
                                androidx.collection.p0 p0Var5 = p0Var4;
                                z2 = false;
                                int i29 = 0;
                                while (true) {
                                    long j5 = jArr4[i29];
                                    i5 = i24;
                                    androidx.compose.ui.semantics.t tVar3 = tVar2;
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i30 = 8 - ((~(i29 - length4)) >>> 31);
                                        int i31 = 0;
                                        while (i31 < i30) {
                                            if ((j5 & 255) < 128) {
                                                int i32 = (i29 << 3) + i31;
                                                Object obj = objArr[i32];
                                                int i33 = length4;
                                                Object obj2 = objArr2[i32];
                                                j2 = j5;
                                                androidx.compose.ui.semantics.a0 a0Var5 = (androidx.compose.ui.semantics.a0) obj;
                                                androidx.compose.ui.semantics.a0 a0Var6 = androidx.compose.ui.semantics.w.v;
                                                if (Intrinsics.e(a0Var5, a0Var6)) {
                                                    i9 = i31;
                                                } else {
                                                    i9 = i31;
                                                    if (!Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.w)) {
                                                        z4 = false;
                                                    }
                                                    if (z4 && Intrinsics.e(obj2, androidx.compose.ui.semantics.o.e(nVar4, a0Var5))) {
                                                        p0Var3 = p0Var3;
                                                        num6 = num6;
                                                        arrayList3 = arrayList5;
                                                        i20 = i20;
                                                        p0Var5 = p0Var5;
                                                        tVar = tVar3;
                                                        num7 = num7;
                                                        nVar4 = nVar4;
                                                        i10 = i33;
                                                    } else {
                                                        a0Var = androidx.compose.ui.semantics.w.f8257d;
                                                        if (Intrinsics.e(a0Var5, a0Var)) {
                                                            obj2.getClass();
                                                            str3 = (String) obj2;
                                                            zC2 = p0Var3.c(a0Var);
                                                            i17 = i27;
                                                            if (zC2) {
                                                                w(i26, i17, str3);
                                                            }
                                                        } else if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.b)) {
                                                            v(this, r(i26), Barcode.FORMAT_PDF417, num6, 8);
                                                            v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                        } else {
                                                            arrayList3 = arrayList5;
                                                            if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.K)) {
                                                                v(this, r(i26), Barcode.FORMAT_PDF417, 8192, 8);
                                                                v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                            } else if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.M)) {
                                                                v(this, r(i26), Barcode.FORMAT_PDF417, 3072, 8);
                                                            } else if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.f8256c)) {
                                                                v(this, r(i26), Barcode.FORMAT_PDF417, num6, 8);
                                                                v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                            } else {
                                                                a0Var2 = androidx.compose.ui.semantics.w.J;
                                                                if (Intrinsics.e(a0Var5, a0Var2)) {
                                                                    kVar = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar5, androidx.compose.ui.semantics.w.z);
                                                                    if (kVar == null && kVar.f8227a == 4) {
                                                                        z9 = true;
                                                                    } else {
                                                                        z9 = false;
                                                                    }
                                                                    if (!z9) {
                                                                        v(this, r(i26), Barcode.FORMAT_PDF417, num6, 8);
                                                                        v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                                    } else if (Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar5, a0Var2), Boolean.TRUE)) {
                                                                        accessibilityEventF = f(r(i26), 4);
                                                                        androidx.compose.ui.semantics.t tVar4 = tVar3;
                                                                        androidx.compose.ui.semantics.t tVar5 = new androidx.compose.ui.semantics.t(tVar4.f8246a, true, tVar4.f8247c, nVar5);
                                                                        list = (List) androidx.compose.ui.semantics.o.e(tVar5.k(), androidx.compose.ui.semantics.w.f8255a);
                                                                        if (list != null) {
                                                                            strB = androidx.compose.ui.util.a.b(list, ",", null, 62);
                                                                        } else {
                                                                            strB = null;
                                                                        }
                                                                        list2 = (List) androidx.compose.ui.semantics.o.e(tVar5.k(), androidx.compose.ui.semantics.w.C);
                                                                        if (list2 != null) {
                                                                            strB2 = androidx.compose.ui.util.a.b(list2, ",", null, 62);
                                                                        } else {
                                                                            strB2 = null;
                                                                        }
                                                                        if (strB != null) {
                                                                            accessibilityEventF.setContentDescription(strB);
                                                                        }
                                                                        if (strB2 != null) {
                                                                            accessibilityEventF.getText().add(strB2);
                                                                        }
                                                                        t(accessibilityEventF);
                                                                    } else {
                                                                        v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                                    }
                                                                    tVar = tVar3;
                                                                    i10 = i33;
                                                                } else {
                                                                    i20 = i20;
                                                                    tVar = tVar3;
                                                                    if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.f8255a)) {
                                                                        int iR = r(i26);
                                                                        obj2.getClass();
                                                                        u(iR, Barcode.FORMAT_PDF417, 4, (List) obj2);
                                                                        num7 = num7;
                                                                        nVar4 = nVar4;
                                                                        p0Var3 = p0Var3;
                                                                        num6 = num6;
                                                                        i10 = i33;
                                                                    } else {
                                                                        a0Var3 = androidx.compose.ui.semantics.w.G;
                                                                        str = "";
                                                                        if (Intrinsics.e(a0Var5, a0Var3)) {
                                                                            p0Var5 = p0Var5;
                                                                            if (p0Var5.c(androidx.compose.ui.semantics.m.f8238k)) {
                                                                                hVar2 = (androidx.compose.ui.text.h) androidx.compose.ui.semantics.o.e(nVar4, a0Var3);
                                                                                if (hVar2 == null) {
                                                                                    hVar2 = "";
                                                                                }
                                                                                charSequence = (androidx.compose.ui.text.h) androidx.compose.ui.semantics.o.e(nVar5, a0Var3);
                                                                                if (charSequence == null) {
                                                                                    charSequence = "";
                                                                                }
                                                                                charSequenceG = G(charSequence);
                                                                                length = hVar2.length();
                                                                                num5 = num7;
                                                                                length2 = charSequence.length();
                                                                                if (length <= length2) {
                                                                                    length2 = length;
                                                                                }
                                                                                nVar3 = nVar4;
                                                                                i13 = 0;
                                                                                while (true) {
                                                                                    i14 = length2;
                                                                                    if (i13 >= length2) {
                                                                                        num6 = num6;
                                                                                        break;
                                                                                    }
                                                                                    num6 = num6;
                                                                                    if (hVar2.charAt(i13) != charSequence.charAt(i13)) {
                                                                                        break;
                                                                                    }
                                                                                    i13++;
                                                                                    length2 = i14;
                                                                                    num6 = num6;
                                                                                }
                                                                                i15 = 0;
                                                                                while (true) {
                                                                                    if (i15 >= i14 - i13) {
                                                                                        i16 = i15;
                                                                                        break;
                                                                                    }
                                                                                    i16 = i15;
                                                                                    if (hVar2.charAt((length - 1) - i15) != charSequence.charAt((length2 - 1) - i16)) {
                                                                                        break;
                                                                                    } else {
                                                                                        i15 = i16 + 1;
                                                                                    }
                                                                                }
                                                                                int i34 = (length - i16) - i13;
                                                                                int i35 = (length2 - i16) - i13;
                                                                                androidx.compose.ui.semantics.a0 a0Var7 = androidx.compose.ui.semantics.w.L;
                                                                                boolean zC3 = p0Var3.c(a0Var7);
                                                                                boolean zC4 = p0Var5.c(a0Var7);
                                                                                zC = p0Var3.c(androidx.compose.ui.semantics.w.G);
                                                                                if (zC || zC3 || !zC4) {
                                                                                    z7 = false;
                                                                                } else {
                                                                                    z7 = true;
                                                                                }
                                                                                if (zC || !zC3 || zC4) {
                                                                                    z8 = false;
                                                                                } else {
                                                                                    z8 = true;
                                                                                }
                                                                                if (!z7 || z8) {
                                                                                    int iR2 = r(i26);
                                                                                    Integer numValueOf = Integer.valueOf(length2);
                                                                                    i12 = i26;
                                                                                    num7 = num5;
                                                                                    accessibilityEventG = g(iR2, num7, num5, numValueOf, charSequenceG);
                                                                                } else {
                                                                                    accessibilityEventG = f(r(i26), 16);
                                                                                    accessibilityEventG.setFromIndex(i13);
                                                                                    accessibilityEventG.setRemovedCount(i34);
                                                                                    accessibilityEventG.setAddedCount(i35);
                                                                                    accessibilityEventG.setBeforeText(hVar2);
                                                                                    accessibilityEventG.getText().add(charSequenceG);
                                                                                    i12 = i26;
                                                                                    num7 = num5;
                                                                                }
                                                                                accessibilityEventG.setClassName("android.widget.EditText");
                                                                                t(accessibilityEventG);
                                                                                if (z7 || z8) {
                                                                                    long j6 = ((androidx.compose.ui.text.a1) nVar5.c(androidx.compose.ui.semantics.w.H)).f8309a;
                                                                                    accessibilityEventG.setFromIndex((int) (j6 >> 32));
                                                                                    accessibilityEventG.setToIndex((int) (j6 & 4294967295L));
                                                                                    t(accessibilityEventG);
                                                                                }
                                                                            } else {
                                                                                i12 = i26;
                                                                                nVar3 = nVar4;
                                                                                p0Var3 = p0Var3;
                                                                                num6 = num6;
                                                                                v(this, r(i12), Barcode.FORMAT_PDF417, Integer.valueOf(i21), 8);
                                                                            }
                                                                            i26 = i12;
                                                                            i10 = i33;
                                                                            num7 = num7;
                                                                            nVar4 = nVar3;
                                                                        } else {
                                                                            nVar2 = nVar4;
                                                                            p0Var3 = p0Var3;
                                                                            num6 = num6;
                                                                            p0Var5 = p0Var5;
                                                                            i26 = i26;
                                                                            a0Var4 = androidx.compose.ui.semantics.w.H;
                                                                            if (Intrinsics.e(a0Var5, a0Var4)) {
                                                                                hVar = (androidx.compose.ui.text.h) androidx.compose.ui.semantics.o.e(nVar5, a0Var3);
                                                                                if (hVar != null && (str2 = hVar.b) != null) {
                                                                                    str = str2;
                                                                                }
                                                                                long j7 = ((androidx.compose.ui.text.a1) nVar5.c(a0Var4)).f8309a;
                                                                                num7 = num7;
                                                                                t(g(r(i26), Integer.valueOf((int) (j7 >> 32)), Integer.valueOf((int) (j7 & 4294967295L)), Integer.valueOf(str.length()), G(str)));
                                                                                x(i28);
                                                                                i10 = i33;
                                                                                nVar4 = nVar2;
                                                                            } else {
                                                                                num7 = num7;
                                                                                i10 = i33;
                                                                                nVar4 = nVar2;
                                                                                if (!Intrinsics.e(a0Var5, a0Var6) || Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.w)) {
                                                                                    n(tVar.f8247c);
                                                                                    d2VarT = com.facebook.appevents.c.t(i26, arrayList4);
                                                                                    d2VarT.getClass();
                                                                                    d2VarT.b((androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar5, a0Var6));
                                                                                    d2VarT.c((androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar5, androidx.compose.ui.semantics.w.w));
                                                                                    if (d2VarT.b0()) {
                                                                                        this.f8161a.getSnapshotObserver().f7864a.d(new AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(d2VarT, this), d2VarT, this.J);
                                                                                    }
                                                                                } else if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.f8265l)) {
                                                                                    obj2.getClass();
                                                                                    if (((Boolean) obj2).booleanValue()) {
                                                                                        i11 = 8;
                                                                                        t(f(r(i28), 8));
                                                                                    } else {
                                                                                        i11 = 8;
                                                                                    }
                                                                                    v(this, r(i28), Barcode.FORMAT_PDF417, num7, i11);
                                                                                } else {
                                                                                    androidx.compose.ui.semantics.a0 a0Var8 = androidx.compose.ui.semantics.m.x;
                                                                                    if (Intrinsics.e(a0Var5, a0Var8)) {
                                                                                        List list3 = (List) nVar5.c(a0Var8);
                                                                                        List list4 = (List) androidx.compose.ui.semantics.o.e(nVar4, a0Var8);
                                                                                        if (list4 != null) {
                                                                                            androidx.collection.q0 q0Var = androidx.collection.x0.f2207a;
                                                                                            androidx.collection.q0 q0Var2 = new androidx.collection.q0();
                                                                                            int size = list3.size();
                                                                                            int i36 = 0;
                                                                                            while (i36 < size) {
                                                                                                q0Var2.a(((androidx.compose.ui.semantics.f) list3.get(i36)).f8220a);
                                                                                                i36++;
                                                                                                list3 = list3;
                                                                                            }
                                                                                            androidx.collection.q0 q0Var3 = new androidx.collection.q0();
                                                                                            int size2 = list4.size();
                                                                                            int i37 = 0;
                                                                                            while (i37 < size2) {
                                                                                                q0Var3.a(((androidx.compose.ui.semantics.f) list4.get(i37)).f8220a);
                                                                                                i37++;
                                                                                                list4 = list4;
                                                                                            }
                                                                                            z2 = !q0Var2.equals(q0Var3);
                                                                                        } else {
                                                                                            z5 = true;
                                                                                            if (!list3.isEmpty()) {
                                                                                                z2 = z5;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        z5 = true;
                                                                                        if (obj2 instanceof androidx.compose.ui.semantics.a) {
                                                                                            androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) obj2;
                                                                                            Object objE = androidx.compose.ui.semantics.o.e(nVar4, a0Var5);
                                                                                            if (aVar != objE) {
                                                                                                if (objE instanceof androidx.compose.ui.semantics.a) {
                                                                                                    String str4 = aVar.f8214a;
                                                                                                    androidx.compose.ui.semantics.a aVar2 = (androidx.compose.ui.semantics.a) objE;
                                                                                                    kotlin.f fVar2 = aVar2.b;
                                                                                                    z6 = Intrinsics.e(str4, aVar2.f8214a) && ((fVar = aVar.b) != null || fVar2 == null) && (fVar == null || fVar2 != null);
                                                                                                }
                                                                                            }
                                                                                            if (z6) {
                                                                                                z2 = false;
                                                                                            } else {
                                                                                                z2 = z5;
                                                                                            }
                                                                                        } else {
                                                                                            z2 = z5;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            i20 = i20;
                                                            tVar = tVar3;
                                                            i10 = i33;
                                                        }
                                                        p0Var3 = p0Var3;
                                                        num6 = num6;
                                                        arrayList3 = arrayList5;
                                                        i20 = i20;
                                                        p0Var5 = p0Var5;
                                                        tVar = tVar3;
                                                        num7 = num7;
                                                        nVar4 = nVar4;
                                                        i10 = i33;
                                                    }
                                                }
                                                d2 d2VarT2 = com.facebook.appevents.c.t(i26, arrayList5);
                                                if (d2VarT2 != null) {
                                                    z4 = false;
                                                } else {
                                                    d2VarT2 = new d2(i26, arrayList4);
                                                    z4 = true;
                                                }
                                                arrayList4.add(d2VarT2);
                                                if (z4) {
                                                    a0Var = androidx.compose.ui.semantics.w.f8257d;
                                                    if (Intrinsics.e(a0Var5, a0Var)) {
                                                        obj2.getClass();
                                                        str3 = (String) obj2;
                                                        zC2 = p0Var3.c(a0Var);
                                                        i17 = i27;
                                                        if (zC2) {
                                                            w(i26, i17, str3);
                                                        }
                                                    } else if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.b)) {
                                                        v(this, r(i26), Barcode.FORMAT_PDF417, num6, 8);
                                                        v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                    } else {
                                                        arrayList3 = arrayList5;
                                                        if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.K)) {
                                                            v(this, r(i26), Barcode.FORMAT_PDF417, 8192, 8);
                                                            v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                        } else if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.M)) {
                                                            v(this, r(i26), Barcode.FORMAT_PDF417, 3072, 8);
                                                        } else if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.f8256c)) {
                                                            v(this, r(i26), Barcode.FORMAT_PDF417, num6, 8);
                                                            v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                        } else {
                                                            a0Var2 = androidx.compose.ui.semantics.w.J;
                                                            if (Intrinsics.e(a0Var5, a0Var2)) {
                                                                kVar = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar5, androidx.compose.ui.semantics.w.z);
                                                                if (kVar == null) {
                                                                    z9 = false;
                                                                } else {
                                                                    z9 = true;
                                                                }
                                                                if (!z9) {
                                                                    v(this, r(i26), Barcode.FORMAT_PDF417, num6, 8);
                                                                    v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                                } else if (Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar5, a0Var2), Boolean.TRUE)) {
                                                                    accessibilityEventF = f(r(i26), 4);
                                                                    androidx.compose.ui.semantics.t tVar6 = tVar3;
                                                                    androidx.compose.ui.semantics.t tVar7 = new androidx.compose.ui.semantics.t(tVar6.f8246a, true, tVar6.f8247c, nVar5);
                                                                    list = (List) androidx.compose.ui.semantics.o.e(tVar7.k(), androidx.compose.ui.semantics.w.f8255a);
                                                                    if (list != null) {
                                                                        strB = androidx.compose.ui.util.a.b(list, ",", null, 62);
                                                                    } else {
                                                                        strB = null;
                                                                    }
                                                                    list2 = (List) androidx.compose.ui.semantics.o.e(tVar7.k(), androidx.compose.ui.semantics.w.C);
                                                                    if (list2 != null) {
                                                                        strB2 = androidx.compose.ui.util.a.b(list2, ",", null, 62);
                                                                    } else {
                                                                        strB2 = null;
                                                                    }
                                                                    if (strB != null) {
                                                                        accessibilityEventF.setContentDescription(strB);
                                                                    }
                                                                    if (strB2 != null) {
                                                                        accessibilityEventF.getText().add(strB2);
                                                                    }
                                                                    t(accessibilityEventF);
                                                                } else {
                                                                    v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                                }
                                                                tVar = tVar3;
                                                                i10 = i33;
                                                            } else {
                                                                i20 = i20;
                                                                tVar = tVar3;
                                                                if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.f8255a)) {
                                                                    int iR3 = r(i26);
                                                                    obj2.getClass();
                                                                    u(iR3, Barcode.FORMAT_PDF417, 4, (List) obj2);
                                                                    num7 = num7;
                                                                    nVar4 = nVar4;
                                                                    p0Var3 = p0Var3;
                                                                    num6 = num6;
                                                                    i10 = i33;
                                                                } else {
                                                                    a0Var3 = androidx.compose.ui.semantics.w.G;
                                                                    str = "";
                                                                    if (Intrinsics.e(a0Var5, a0Var3)) {
                                                                        p0Var5 = p0Var5;
                                                                        if (p0Var5.c(androidx.compose.ui.semantics.m.f8238k)) {
                                                                            hVar2 = (androidx.compose.ui.text.h) androidx.compose.ui.semantics.o.e(nVar4, a0Var3);
                                                                            if (hVar2 == null) {
                                                                                hVar2 = "";
                                                                            }
                                                                            charSequence = (androidx.compose.ui.text.h) androidx.compose.ui.semantics.o.e(nVar5, a0Var3);
                                                                            if (charSequence == null) {
                                                                                charSequence = "";
                                                                            }
                                                                            charSequenceG = G(charSequence);
                                                                            length = hVar2.length();
                                                                            num5 = num7;
                                                                            length2 = charSequence.length();
                                                                            if (length <= length2) {
                                                                                length2 = length;
                                                                            }
                                                                            nVar3 = nVar4;
                                                                            i13 = 0;
                                                                            while (true) {
                                                                                i14 = length2;
                                                                                if (i13 >= length2) {
                                                                                    num6 = num6;
                                                                                    break;
                                                                                }
                                                                                num6 = num6;
                                                                                if (hVar2.charAt(i13) != charSequence.charAt(i13)) {
                                                                                    break;
                                                                                    break;
                                                                                } else {
                                                                                    i13++;
                                                                                    length2 = i14;
                                                                                    num6 = num6;
                                                                                }
                                                                            }
                                                                            i15 = 0;
                                                                            while (true) {
                                                                                if (i15 >= i14 - i13) {
                                                                                    i16 = i15;
                                                                                    break;
                                                                                }
                                                                                i16 = i15;
                                                                                if (hVar2.charAt((length - 1) - i15) != charSequence.charAt((length2 - 1) - i16)) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                i15 = i16 + 1;
                                                                            }
                                                                            int i38 = (length - i16) - i13;
                                                                            int i39 = (length2 - i16) - i13;
                                                                            androidx.compose.ui.semantics.a0 a0Var9 = androidx.compose.ui.semantics.w.L;
                                                                            boolean zC5 = p0Var3.c(a0Var9);
                                                                            boolean zC6 = p0Var5.c(a0Var9);
                                                                            zC = p0Var3.c(androidx.compose.ui.semantics.w.G);
                                                                            if (zC) {
                                                                                z7 = false;
                                                                            } else {
                                                                                z7 = false;
                                                                            }
                                                                            if (zC) {
                                                                                z8 = false;
                                                                            } else {
                                                                                z8 = false;
                                                                            }
                                                                            if (z7) {
                                                                                int iR4 = r(i26);
                                                                                Integer numValueOf2 = Integer.valueOf(length2);
                                                                                i12 = i26;
                                                                                num7 = num5;
                                                                                accessibilityEventG = g(iR4, num7, num5, numValueOf2, charSequenceG);
                                                                            } else {
                                                                                int iR5 = r(i26);
                                                                                Integer numValueOf3 = Integer.valueOf(length2);
                                                                                i12 = i26;
                                                                                num7 = num5;
                                                                                accessibilityEventG = g(iR5, num7, num5, numValueOf3, charSequenceG);
                                                                            }
                                                                            accessibilityEventG.setClassName("android.widget.EditText");
                                                                            t(accessibilityEventG);
                                                                            if (z7) {
                                                                                long j8 = ((androidx.compose.ui.text.a1) nVar5.c(androidx.compose.ui.semantics.w.H)).f8309a;
                                                                                accessibilityEventG.setFromIndex((int) (j8 >> 32));
                                                                                accessibilityEventG.setToIndex((int) (j8 & 4294967295L));
                                                                                t(accessibilityEventG);
                                                                            } else {
                                                                                long j9 = ((androidx.compose.ui.text.a1) nVar5.c(androidx.compose.ui.semantics.w.H)).f8309a;
                                                                                accessibilityEventG.setFromIndex((int) (j9 >> 32));
                                                                                accessibilityEventG.setToIndex((int) (j9 & 4294967295L));
                                                                                t(accessibilityEventG);
                                                                            }
                                                                        } else {
                                                                            i12 = i26;
                                                                            nVar3 = nVar4;
                                                                            p0Var3 = p0Var3;
                                                                            num6 = num6;
                                                                            v(this, r(i12), Barcode.FORMAT_PDF417, Integer.valueOf(i21), 8);
                                                                        }
                                                                        i26 = i12;
                                                                        i10 = i33;
                                                                        num7 = num7;
                                                                        nVar4 = nVar3;
                                                                    } else {
                                                                        nVar2 = nVar4;
                                                                        p0Var3 = p0Var3;
                                                                        num6 = num6;
                                                                        p0Var5 = p0Var5;
                                                                        i26 = i26;
                                                                        a0Var4 = androidx.compose.ui.semantics.w.H;
                                                                        if (Intrinsics.e(a0Var5, a0Var4)) {
                                                                            hVar = (androidx.compose.ui.text.h) androidx.compose.ui.semantics.o.e(nVar5, a0Var3);
                                                                            if (hVar != null) {
                                                                                str = str2;
                                                                            }
                                                                            long j10 = ((androidx.compose.ui.text.a1) nVar5.c(a0Var4)).f8309a;
                                                                            num7 = num7;
                                                                            t(g(r(i26), Integer.valueOf((int) (j10 >> 32)), Integer.valueOf((int) (j10 & 4294967295L)), Integer.valueOf(str.length()), G(str)));
                                                                            x(i28);
                                                                            i10 = i33;
                                                                            nVar4 = nVar2;
                                                                        } else {
                                                                            num7 = num7;
                                                                            i10 = i33;
                                                                            nVar4 = nVar2;
                                                                            if (Intrinsics.e(a0Var5, a0Var6)) {
                                                                                n(tVar.f8247c);
                                                                                d2VarT = com.facebook.appevents.c.t(i26, arrayList4);
                                                                                d2VarT.getClass();
                                                                                d2VarT.b((androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar5, a0Var6));
                                                                                d2VarT.c((androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar5, androidx.compose.ui.semantics.w.w));
                                                                                if (d2VarT.b0()) {
                                                                                    this.f8161a.getSnapshotObserver().f7864a.d(new AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(d2VarT, this), d2VarT, this.J);
                                                                                }
                                                                            } else {
                                                                                n(tVar.f8247c);
                                                                                d2VarT = com.facebook.appevents.c.t(i26, arrayList4);
                                                                                d2VarT.getClass();
                                                                                d2VarT.b((androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar5, a0Var6));
                                                                                d2VarT.c((androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar5, androidx.compose.ui.semantics.w.w));
                                                                                if (d2VarT.b0()) {
                                                                                    this.f8161a.getSnapshotObserver().f7864a.d(new AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(d2VarT, this), d2VarT, this.J);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i20 = i20;
                                                        tVar = tVar3;
                                                        i10 = i33;
                                                    }
                                                    p0Var3 = p0Var3;
                                                    num6 = num6;
                                                    arrayList3 = arrayList5;
                                                    i20 = i20;
                                                    p0Var5 = p0Var5;
                                                    tVar = tVar3;
                                                    num7 = num7;
                                                    nVar4 = nVar4;
                                                    i10 = i33;
                                                } else {
                                                    a0Var = androidx.compose.ui.semantics.w.f8257d;
                                                    if (Intrinsics.e(a0Var5, a0Var)) {
                                                        obj2.getClass();
                                                        str3 = (String) obj2;
                                                        zC2 = p0Var3.c(a0Var);
                                                        i17 = i27;
                                                        if (zC2) {
                                                            w(i26, i17, str3);
                                                        }
                                                    } else if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.b)) {
                                                        v(this, r(i26), Barcode.FORMAT_PDF417, num6, 8);
                                                        v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                    } else {
                                                        arrayList3 = arrayList5;
                                                        if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.K)) {
                                                            v(this, r(i26), Barcode.FORMAT_PDF417, 8192, 8);
                                                            v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                        } else if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.M)) {
                                                            v(this, r(i26), Barcode.FORMAT_PDF417, 3072, 8);
                                                        } else if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.f8256c)) {
                                                            v(this, r(i26), Barcode.FORMAT_PDF417, num6, 8);
                                                            v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                        } else {
                                                            a0Var2 = androidx.compose.ui.semantics.w.J;
                                                            if (Intrinsics.e(a0Var5, a0Var2)) {
                                                                kVar = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar5, androidx.compose.ui.semantics.w.z);
                                                                if (kVar == null) {
                                                                    z9 = false;
                                                                } else {
                                                                    z9 = true;
                                                                }
                                                                if (!z9) {
                                                                    v(this, r(i26), Barcode.FORMAT_PDF417, num6, 8);
                                                                    v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                                } else if (Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar5, a0Var2), Boolean.TRUE)) {
                                                                    accessibilityEventF = f(r(i26), 4);
                                                                    androidx.compose.ui.semantics.t tVar8 = tVar3;
                                                                    androidx.compose.ui.semantics.t tVar9 = new androidx.compose.ui.semantics.t(tVar8.f8246a, true, tVar8.f8247c, nVar5);
                                                                    list = (List) androidx.compose.ui.semantics.o.e(tVar9.k(), androidx.compose.ui.semantics.w.f8255a);
                                                                    if (list != null) {
                                                                        strB = androidx.compose.ui.util.a.b(list, ",", null, 62);
                                                                    } else {
                                                                        strB = null;
                                                                    }
                                                                    list2 = (List) androidx.compose.ui.semantics.o.e(tVar9.k(), androidx.compose.ui.semantics.w.C);
                                                                    if (list2 != null) {
                                                                        strB2 = androidx.compose.ui.util.a.b(list2, ",", null, 62);
                                                                    } else {
                                                                        strB2 = null;
                                                                    }
                                                                    if (strB != null) {
                                                                        accessibilityEventF.setContentDescription(strB);
                                                                    }
                                                                    if (strB2 != null) {
                                                                        accessibilityEventF.getText().add(strB2);
                                                                    }
                                                                    t(accessibilityEventF);
                                                                } else {
                                                                    v(this, r(i26), Barcode.FORMAT_PDF417, num7, 8);
                                                                }
                                                                tVar = tVar3;
                                                                i10 = i33;
                                                            } else {
                                                                i20 = i20;
                                                                tVar = tVar3;
                                                                if (Intrinsics.e(a0Var5, androidx.compose.ui.semantics.w.f8255a)) {
                                                                    int iR6 = r(i26);
                                                                    obj2.getClass();
                                                                    u(iR6, Barcode.FORMAT_PDF417, 4, (List) obj2);
                                                                    num7 = num7;
                                                                    nVar4 = nVar4;
                                                                    p0Var3 = p0Var3;
                                                                    num6 = num6;
                                                                    i10 = i33;
                                                                } else {
                                                                    a0Var3 = androidx.compose.ui.semantics.w.G;
                                                                    str = "";
                                                                    if (Intrinsics.e(a0Var5, a0Var3)) {
                                                                        p0Var5 = p0Var5;
                                                                        if (p0Var5.c(androidx.compose.ui.semantics.m.f8238k)) {
                                                                            hVar2 = (androidx.compose.ui.text.h) androidx.compose.ui.semantics.o.e(nVar4, a0Var3);
                                                                            if (hVar2 == null) {
                                                                                hVar2 = "";
                                                                            }
                                                                            charSequence = (androidx.compose.ui.text.h) androidx.compose.ui.semantics.o.e(nVar5, a0Var3);
                                                                            if (charSequence == null) {
                                                                                charSequence = "";
                                                                            }
                                                                            charSequenceG = G(charSequence);
                                                                            length = hVar2.length();
                                                                            num5 = num7;
                                                                            length2 = charSequence.length();
                                                                            if (length <= length2) {
                                                                                length2 = length;
                                                                            }
                                                                            nVar3 = nVar4;
                                                                            i13 = 0;
                                                                            while (true) {
                                                                                i14 = length2;
                                                                                if (i13 >= length2) {
                                                                                    num6 = num6;
                                                                                    break;
                                                                                }
                                                                                num6 = num6;
                                                                                if (hVar2.charAt(i13) != charSequence.charAt(i13)) {
                                                                                    break;
                                                                                    break;
                                                                                } else {
                                                                                    i13++;
                                                                                    length2 = i14;
                                                                                    num6 = num6;
                                                                                }
                                                                            }
                                                                            i15 = 0;
                                                                            while (true) {
                                                                                if (i15 >= i14 - i13) {
                                                                                    i16 = i15;
                                                                                    break;
                                                                                }
                                                                                i16 = i15;
                                                                                if (hVar2.charAt((length - 1) - i15) != charSequence.charAt((length2 - 1) - i16)) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                i15 = i16 + 1;
                                                                            }
                                                                            int i310 = (length - i16) - i13;
                                                                            int i311 = (length2 - i16) - i13;
                                                                            androidx.compose.ui.semantics.a0 a0Var10 = androidx.compose.ui.semantics.w.L;
                                                                            boolean zC7 = p0Var3.c(a0Var10);
                                                                            boolean zC8 = p0Var5.c(a0Var10);
                                                                            zC = p0Var3.c(androidx.compose.ui.semantics.w.G);
                                                                            if (zC) {
                                                                                z7 = false;
                                                                            } else {
                                                                                z7 = false;
                                                                            }
                                                                            if (zC) {
                                                                                z8 = false;
                                                                            } else {
                                                                                z8 = false;
                                                                            }
                                                                            if (z7) {
                                                                                int iR7 = r(i26);
                                                                                Integer numValueOf4 = Integer.valueOf(length2);
                                                                                i12 = i26;
                                                                                num7 = num5;
                                                                                accessibilityEventG = g(iR7, num7, num5, numValueOf4, charSequenceG);
                                                                            } else {
                                                                                int iR8 = r(i26);
                                                                                Integer numValueOf5 = Integer.valueOf(length2);
                                                                                i12 = i26;
                                                                                num7 = num5;
                                                                                accessibilityEventG = g(iR8, num7, num5, numValueOf5, charSequenceG);
                                                                            }
                                                                            accessibilityEventG.setClassName("android.widget.EditText");
                                                                            t(accessibilityEventG);
                                                                            if (z7) {
                                                                                long j11 = ((androidx.compose.ui.text.a1) nVar5.c(androidx.compose.ui.semantics.w.H)).f8309a;
                                                                                accessibilityEventG.setFromIndex((int) (j11 >> 32));
                                                                                accessibilityEventG.setToIndex((int) (j11 & 4294967295L));
                                                                                t(accessibilityEventG);
                                                                            } else {
                                                                                long j12 = ((androidx.compose.ui.text.a1) nVar5.c(androidx.compose.ui.semantics.w.H)).f8309a;
                                                                                accessibilityEventG.setFromIndex((int) (j12 >> 32));
                                                                                accessibilityEventG.setToIndex((int) (j12 & 4294967295L));
                                                                                t(accessibilityEventG);
                                                                            }
                                                                        } else {
                                                                            i12 = i26;
                                                                            nVar3 = nVar4;
                                                                            p0Var3 = p0Var3;
                                                                            num6 = num6;
                                                                            v(this, r(i12), Barcode.FORMAT_PDF417, Integer.valueOf(i21), 8);
                                                                        }
                                                                        i26 = i12;
                                                                        i10 = i33;
                                                                        num7 = num7;
                                                                        nVar4 = nVar3;
                                                                    } else {
                                                                        nVar2 = nVar4;
                                                                        p0Var3 = p0Var3;
                                                                        num6 = num6;
                                                                        p0Var5 = p0Var5;
                                                                        i26 = i26;
                                                                        a0Var4 = androidx.compose.ui.semantics.w.H;
                                                                        if (Intrinsics.e(a0Var5, a0Var4)) {
                                                                            hVar = (androidx.compose.ui.text.h) androidx.compose.ui.semantics.o.e(nVar5, a0Var3);
                                                                            if (hVar != null) {
                                                                                str = str2;
                                                                            }
                                                                            long j13 = ((androidx.compose.ui.text.a1) nVar5.c(a0Var4)).f8309a;
                                                                            num7 = num7;
                                                                            t(g(r(i26), Integer.valueOf((int) (j13 >> 32)), Integer.valueOf((int) (j13 & 4294967295L)), Integer.valueOf(str.length()), G(str)));
                                                                            x(i28);
                                                                            i10 = i33;
                                                                            nVar4 = nVar2;
                                                                        } else {
                                                                            num7 = num7;
                                                                            i10 = i33;
                                                                            nVar4 = nVar2;
                                                                            if (Intrinsics.e(a0Var5, a0Var6)) {
                                                                                n(tVar.f8247c);
                                                                                d2VarT = com.facebook.appevents.c.t(i26, arrayList4);
                                                                                d2VarT.getClass();
                                                                                d2VarT.b((androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar5, a0Var6));
                                                                                d2VarT.c((androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar5, androidx.compose.ui.semantics.w.w));
                                                                                if (d2VarT.b0()) {
                                                                                    this.f8161a.getSnapshotObserver().f7864a.d(new AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(d2VarT, this), d2VarT, this.J);
                                                                                }
                                                                            } else {
                                                                                n(tVar.f8247c);
                                                                                d2VarT = com.facebook.appevents.c.t(i26, arrayList4);
                                                                                d2VarT.getClass();
                                                                                d2VarT.b((androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar5, a0Var6));
                                                                                d2VarT.c((androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar5, androidx.compose.ui.semantics.w.w));
                                                                                if (d2VarT.b0()) {
                                                                                    this.f8161a.getSnapshotObserver().f7864a.d(new AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(d2VarT, this), d2VarT, this.J);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i20 = i20;
                                                        tVar = tVar3;
                                                        i10 = i33;
                                                    }
                                                    p0Var3 = p0Var3;
                                                    num6 = num6;
                                                    arrayList3 = arrayList5;
                                                    i20 = i20;
                                                    p0Var5 = p0Var5;
                                                    tVar = tVar3;
                                                    num7 = num7;
                                                    nVar4 = nVar4;
                                                    i10 = i33;
                                                }
                                            } else {
                                                p0Var3 = p0Var3;
                                                num6 = num6;
                                                arrayList3 = arrayList5;
                                                j2 = j5;
                                                i9 = i31;
                                                i20 = i20;
                                                p0Var5 = p0Var5;
                                                tVar = tVar3;
                                                num7 = num7;
                                                i26 = i26;
                                                nVar4 = nVar4;
                                                i10 = length4;
                                            }
                                            i27 = 8;
                                            tVar3 = tVar;
                                            p0Var5 = p0Var5;
                                            i20 = i20;
                                            i31 = i9 + 1;
                                            length4 = i10;
                                            j5 = j2 >> 8;
                                            i26 = i26;
                                            p0Var3 = p0Var3;
                                            num6 = num6;
                                            nVar4 = nVar4;
                                            num7 = num7;
                                            arrayList5 = arrayList3;
                                        }
                                        p0Var = p0Var3;
                                        num3 = num6;
                                        arrayList2 = arrayList5;
                                        i6 = i20;
                                        p0Var2 = p0Var5;
                                        tVar2 = tVar3;
                                        z = true;
                                        num4 = num7;
                                        i7 = i26;
                                        nVar = nVar4;
                                        i8 = length4;
                                        if (i30 != i27) {
                                            break;
                                        }
                                    } else {
                                        p0Var = p0Var3;
                                        num3 = num6;
                                        arrayList2 = arrayList5;
                                        i6 = i20;
                                        p0Var2 = p0Var5;
                                        tVar2 = tVar3;
                                        z = true;
                                        num4 = num7;
                                        i7 = i26;
                                        nVar = nVar4;
                                        i8 = length4;
                                    }
                                    int i40 = i29;
                                    if (i40 == i8) {
                                        break;
                                    }
                                    i29 = i40 + 1;
                                    nVar4 = nVar;
                                    length4 = i8;
                                    i26 = i7;
                                    num7 = num4;
                                    p0Var5 = p0Var2;
                                    i20 = i6;
                                    i24 = i5;
                                    arrayList5 = arrayList2;
                                    p0Var3 = p0Var;
                                    num6 = num3;
                                    i27 = 8;
                                }
                            } else {
                                num3 = num6;
                                arrayList2 = arrayList5;
                                i5 = i24;
                                i6 = i20;
                                z = true;
                                num4 = num7;
                                i7 = i26;
                                nVar = nVar4;
                                z2 = false;
                            }
                            if (!z2) {
                                Iterator it = nVar.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    if (!tVar2.k().f8241a.c((androidx.compose.ui.semantics.a0) ((Map.Entry) it.next()).getKey())) {
                                        z3 = z;
                                        break;
                                    }
                                }
                                z2 = z3;
                            }
                            if (z2) {
                                i4 = 8;
                                v(this, r(i7), Barcode.FORMAT_PDF417, num4, 8);
                            } else {
                                i4 = 8;
                            }
                        }
                    } else {
                        i3 = i25;
                        num3 = num6;
                        arrayList2 = arrayList5;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i4 = i23;
                        i5 = i24;
                        i6 = i20;
                        num4 = num7;
                    }
                    j4 >>= i4;
                    i25 = i3 + 1;
                    pVar2 = pVar;
                    num7 = num4;
                    i23 = i4;
                    i20 = i6;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    i24 = i5;
                    arrayList5 = arrayList2;
                    num6 = num3;
                }
                num = num6;
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                int i41 = i20;
                num2 = num7;
                if (i24 != i23) {
                    return;
                } else {
                    i2 = i41;
                }
            } else {
                num = num6;
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                num2 = num7;
                i2 = i20;
            }
            if (i2 == i22) {
                return;
            }
            i20 = i2 + 1;
            pVar2 = pVar;
            length3 = i22;
            num7 = num2;
            i18 = i21;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList5 = arrayList;
            num6 = num;
            i19 = 0;
        }
    }

    public final void z(androidx.compose.ui.node.f0 f0Var, androidx.collection.c0 c0Var) {
        androidx.compose.ui.semantics.n nVarX;
        androidx.compose.ui.node.f0 f0VarD;
        if (f0Var.H() && !this.f8161a.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(f0Var)) {
            if (!f0Var.G.X(8)) {
                f0Var = m1.d(f0Var, AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsNode$1.b);
            }
            if (f0Var == null || (nVarX = f0Var.x()) == null) {
                return;
            }
            if (!nVarX.f8242c && (f0VarD = m1.d(f0Var, AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$1.b)) != null) {
                f0Var = f0VarD;
            }
            int i2 = f0Var.b;
            if (c0Var.a(i2)) {
                v(this, r(i2), Barcode.FORMAT_PDF417, 1, 8);
            }
        }
    }
}
