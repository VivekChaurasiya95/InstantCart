package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.platform.r2;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f3363a;
    public e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h0 f3364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g0 f3365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f0 f3366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l1 f3367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.mvvm.home.e1 f3368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3369h = 9205357640488583168L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n1 f3370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k0 f3371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k0 f3372k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3373l;

    public j0(y yVar) {
        this.f3363a = yVar;
        k0 k0Var = new k0(0, false);
        k0Var.f3388c = new androidx.collection.l0();
        this.f3371j = k0Var;
        k0 k0Var2 = new k0(1, false);
        k0Var2.f3388c = new androidx.collection.d0();
        this.f3372k = k0Var2;
        this.f3373l = 0L;
    }

    public static void c(j0 j0Var, androidx.compose.ui.input.indirect.b bVar, long j2, long j3, int i2) {
        if ((i2 & 4) != 0) {
            j3 = 0;
        }
        y yVar = j0Var.f3363a;
        g0 g0Var = j0Var.f3365d;
        if (g0Var == null) {
            g0Var = new g0();
            g0Var.b = null;
            g0Var.f3353c = Long.MAX_VALUE;
            g0Var.f3354d = false;
            j0Var.f3365d = g0Var;
        }
        g0Var.b = bVar;
        g0Var.f3353c = j2;
        n1 n1Var = j0Var.f3370i;
        Orientation orientation = yVar.q;
        if (n1Var == null) {
            j0Var.f3370i = new n1(orientation);
        } else {
            n1Var.b = orientation;
            n1Var.f3402a = j3;
        }
        g0Var.f3354d = false;
        j0Var.f3367f = g0Var;
    }

    public final void a() {
        e0 e0Var = this.b;
        if (e0Var == null) {
            IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop = IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop.NotInitialized;
            e0Var = new e0();
            e0Var.b = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop;
            e0Var.f3349c = false;
            this.b = e0Var;
        }
        e0Var.b = IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop.NotInitialized;
        e0Var.f3349c = false;
        this.f3367f = e0Var;
    }

    public final void b(androidx.compose.ui.input.indirect.b bVar, long j2, n1 n1Var) {
        f0 f0Var = this.f3366e;
        if (f0Var == null) {
            f0Var = new f0();
            f0Var.b = null;
            f0Var.f3351c = Long.MAX_VALUE;
            this.f3366e = f0Var;
        }
        f0Var.b = bVar;
        f0Var.f3351c = j2;
        n1Var.f3402a = 0L;
        this.f3367f = f0Var;
    }

    public final void d(androidx.compose.foundation.lazy.staggeredgrid.j jVar, PointerEventPass pointerEventPass) {
        Object obj;
        Object obj2;
        Object obj3;
        int i2 = jVar.f4173a;
        ArrayList arrayList = (ArrayList) jVar.b;
        if (this.f3367f == null) {
            e0 e0Var = this.b;
            if (e0Var == null) {
                IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop = IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop.NotInitialized;
                e0Var = new e0();
                e0Var.b = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop;
                e0Var.f3349c = false;
                this.b = e0Var;
            }
            this.f3367f = e0Var;
        }
        l1 l1Var = this.f3367f;
        if (l1Var == null) {
            com.google.gson.internal.c.t("currentDragState should not be null");
            return;
        }
        boolean z = l1Var instanceof e0;
        y yVar = this.f3363a;
        boolean z2 = true;
        if (z) {
            e0 e0Var2 = (e0) l1Var;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (!d0.g((androidx.compose.ui.input.indirect.b) arrayList.get(i3))) {
                    return;
                }
            }
            androidx.compose.ui.input.indirect.b bVar = (androidx.compose.ui.input.indirect.b) CollectionsKt.U(arrayList);
            IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop2 = i0.f3360a[e0Var2.b.ordinal()] == 1 ? !yVar.s1() ? IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop.Yes : IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop.No : e0Var2.b;
            e0Var2.b = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop2;
            if (pointerEventPass == PointerEventPass.Initial && indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop2 == IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop.No) {
                bVar.f7463i = true;
                e0Var2.f3349c = true;
            }
            if (pointerEventPass == PointerEventPass.Main) {
                if (indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop2 == IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown$AwaitTouchSlop.Yes) {
                    c(this, bVar, bVar.f7456a, 0L, 12);
                    return;
                }
                if (e0Var2.f3349c) {
                    h(bVar, bVar, new androidx.compose.ui.input.indirect.a(i2), 0L);
                    g(bVar, new androidx.compose.ui.input.indirect.a(i2), 0L);
                    long j2 = bVar.f7456a;
                    h0 h0Var = this.f3364c;
                    if (h0Var == null) {
                        h0Var = new h0();
                        h0Var.b = Long.MAX_VALUE;
                        this.f3364c = h0Var;
                    }
                    h0Var.b = j2;
                    this.f3367f = h0Var;
                    return;
                }
                return;
            }
            return;
        }
        Object obj4 = null;
        if (!(l1Var instanceof g0)) {
            if (l1Var instanceof f0) {
                f0 f0Var = (f0) l1Var;
                if (pointerEventPass != PointerEventPass.Final) {
                    return;
                }
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    if (((androidx.compose.ui.input.indirect.b) arrayList.get(i4)).f7463i) {
                        z2 = false;
                        break;
                    }
                }
                int size3 = arrayList.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    if (((androidx.compose.ui.input.indirect.b) arrayList.get(i5)).f7458d) {
                        if (arrayList.isEmpty()) {
                            break;
                        }
                        if (z2) {
                            long jI = d0.i((androidx.compose.ui.input.indirect.b) CollectionsKt.U(arrayList), yVar.q, new androidx.compose.ui.input.indirect.a(i2));
                            androidx.compose.ui.input.indirect.b bVar2 = f0Var.b;
                            bVar2.getClass();
                            long jF = androidx.compose.ui.geometry.b.f(jI, d0.i(bVar2, yVar.q, new androidx.compose.ui.input.indirect.a(i2)));
                            androidx.compose.ui.input.indirect.b bVar3 = f0Var.b;
                            if (bVar3 != null) {
                                c(this, bVar3, f0Var.f3351c, jF, 8);
                                return;
                            } else {
                                com.google.gson.internal.c.t("AwaitGesturePickup.initialDown was not initialized.");
                                return;
                            }
                        }
                        return;
                    }
                }
                a();
                return;
            }
            if (!(l1Var instanceof h0)) {
                androidx.work.impl.model.p.j();
                return;
            }
            h0 h0Var2 = (h0) l1Var;
            if (pointerEventPass != PointerEventPass.Main) {
                return;
            }
            long j3 = h0Var2.b;
            int size4 = arrayList.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size4) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i6);
                if (in.swiggy.android.listingkit.e.x(((androidx.compose.ui.input.indirect.b) obj).f7456a, j3)) {
                    break;
                } else {
                    i6++;
                }
            }
            androidx.compose.ui.input.indirect.b bVar4 = (androidx.compose.ui.input.indirect.b) obj;
            if (bVar4 == null) {
                return;
            }
            boolean zB = d0.b(bVar4);
            q qVar = q.f3411a;
            if (!zB) {
                if (bVar4.f7463i) {
                    yVar.l1(qVar);
                    return;
                } else {
                    if (androidx.compose.ui.geometry.b.c(d0.h(bVar4, yVar.q, new androidx.compose.ui.input.indirect.a(i2), true)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        return;
                    }
                    g(bVar4, new androidx.compose.ui.input.indirect.a(i2), d0.h(bVar4, yVar.q, new androidx.compose.ui.input.indirect.a(i2), false));
                    bVar4.f7463i = true;
                    return;
                }
            }
            int size5 = arrayList.size();
            for (int i7 = 0; i7 < size5; i7++) {
                Object obj5 = arrayList.get(i7);
                if (((androidx.compose.ui.input.indirect.b) obj5).f7458d) {
                    obj4 = obj5;
                    break;
                }
            }
            androidx.compose.ui.input.indirect.b bVar5 = (androidx.compose.ui.input.indirect.b) obj4;
            if (bVar5 != null) {
                h0Var2.b = bVar5.f7456a;
                return;
            }
            if (bVar4.f7463i || !d0.b(bVar4)) {
                yVar.l1(qVar);
            } else {
                d0.a(e(), bVar4, yVar.q, new androidx.compose.ui.input.indirect.a(i2), this.f3371j, this.f3373l);
                float fE = ((r2) androidx.compose.ui.node.c0.a(yVar, androidx.compose.ui.platform.i1.t)).e();
                long jQ = e().q(com.facebook.appevents.codeless.i.k(fE, fE));
                e().D();
                yVar.l1(new t(a0.a(jQ), true));
            }
            a();
            return;
        }
        g0 g0Var = (g0) l1Var;
        if (pointerEventPass == PointerEventPass.Initial) {
            return;
        }
        int size6 = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size6) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i8);
            if (in.swiggy.android.listingkit.e.x(((androidx.compose.ui.input.indirect.b) obj2).f7456a, g0Var.f3353c)) {
                break;
            } else {
                i8++;
            }
        }
        androidx.compose.ui.input.indirect.b bVar6 = (androidx.compose.ui.input.indirect.b) obj2;
        if (bVar6 == null) {
            int size7 = arrayList.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size7) {
                    obj3 = null;
                    break;
                }
                obj3 = arrayList.get(i9);
                if (((androidx.compose.ui.input.indirect.b) obj3).f7458d) {
                    break;
                } else {
                    i9++;
                }
            }
            bVar6 = (androidx.compose.ui.input.indirect.b) obj3;
            if (bVar6 == null) {
                a();
                return;
            }
            g0Var.f3353c = bVar6.f7456a;
        }
        androidx.compose.ui.input.indirect.b bVar7 = bVar6;
        if (pointerEventPass == PointerEventPass.Main) {
            if (bVar7.f7463i) {
                androidx.compose.ui.input.indirect.b bVar8 = g0Var.b;
                if (bVar8 == null) {
                    com.google.gson.internal.c.t("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long j4 = g0Var.f3353c;
                n1 n1Var = this.f3370i;
                if (n1Var == null) {
                    com.google.gson.internal.c.t("AwaitTouchSlop.touchSlopDetector was not initialized");
                    return;
                }
                b(bVar8, j4, n1Var);
            } else if (d0.b(bVar7)) {
                int size8 = arrayList.size();
                for (int i10 = 0; i10 < size8; i10++) {
                    Object obj6 = arrayList.get(i10);
                    if (((androidx.compose.ui.input.indirect.b) obj6).f7458d) {
                        obj4 = obj6;
                        break;
                    }
                }
                androidx.compose.ui.input.indirect.b bVar9 = (androidx.compose.ui.input.indirect.b) obj4;
                if (bVar9 == null) {
                    a();
                } else {
                    g0Var.f3353c = bVar9.f7456a;
                }
            } else {
                r2 r2Var = (r2) androidx.compose.ui.node.c0.a(yVar, androidx.compose.ui.platform.i1.t);
                float f2 = w.f3473a;
                float f3 = r2Var.f();
                n1 n1Var2 = this.f3370i;
                if (n1Var2 == null) {
                    com.google.gson.internal.c.t("Touch slop detector not initialized.");
                    return;
                }
                long jE = n1Var2.E(f3, d0.h(bVar7, yVar.q, new androidx.compose.ui.input.indirect.a(i2), true), true);
                if ((9223372034707292159L & jE) != 9205357640488583168L) {
                    bVar7.f7463i = true;
                    androidx.compose.ui.input.indirect.b bVar10 = g0Var.b;
                    bVar10.getClass();
                    h(bVar10, bVar7, new androidx.compose.ui.input.indirect.a(i2), jE);
                    g(bVar7, new androidx.compose.ui.input.indirect.a(i2), jE);
                    long j5 = bVar7.f7456a;
                    h0 h0Var3 = this.f3364c;
                    if (h0Var3 == null) {
                        h0Var3 = new h0();
                        h0Var3.b = Long.MAX_VALUE;
                        this.f3364c = h0Var3;
                    }
                    h0Var3.b = j5;
                    this.f3367f = h0Var3;
                } else {
                    g0Var.f3354d = true;
                }
            }
        }
        if (pointerEventPass == PointerEventPass.Final && g0Var.f3354d) {
            if (!bVar7.f7463i) {
                g0Var.f3354d = false;
                return;
            }
            androidx.compose.ui.input.indirect.b bVar11 = g0Var.b;
            if (bVar11 == null) {
                com.google.gson.internal.c.t("AwaitTouchSlop.initialDown was not initialized");
                return;
            }
            long j6 = g0Var.f3353c;
            n1 n1Var3 = this.f3370i;
            if (n1Var3 != null) {
                b(bVar11, j6, n1Var3);
            } else {
                com.google.gson.internal.c.t("AwaitTouchSlop.touchSlopDetector was not initialized");
            }
        }
    }

    public final in.swiggy.android.mvvm.home.e1 e() {
        in.swiggy.android.mvvm.home.e1 e1Var = this.f3368g;
        if (e1Var != null) {
            return e1Var;
        }
        com.google.gson.internal.c.t("Velocity Tracker not initialized.");
        return null;
    }

    public final void f() {
        a();
        y yVar = this.f3363a;
        if (yVar.x) {
            yVar.l1(q.f3411a);
        }
        this.f3368g = null;
        k0 k0Var = this.f3372k;
        k0Var.b = 0;
        ((androidx.collection.d0) k0Var.f3388c).b = 0;
    }

    public final void g(androidx.compose.ui.input.indirect.b bVar, androidx.compose.ui.input.indirect.a aVar, long j2) {
        y yVar = this.f3363a;
        long jQ = androidx.compose.ui.node.k.i(yVar).Q(0L);
        if (!androidx.compose.ui.geometry.b.b(this.f3369h, 9205357640488583168L) && !androidx.compose.ui.geometry.b.b(jQ, this.f3369h)) {
            this.f3373l = androidx.compose.ui.geometry.b.g(this.f3373l, androidx.compose.ui.geometry.b.f(jQ, this.f3369h));
        }
        this.f3369h = jQ;
        Orientation orientation = yVar.q;
        orientation.getClass();
        kotlin.jvm.functions.c cVar = a0.f3338a;
        if (Math.abs(Float.intBitsToFloat((int) (orientation == Orientation.Vertical ? j2 & 4294967295L : j2 >> 32))) > 2.0f) {
            d0.a(e(), bVar, yVar.q, aVar, this.f3371j, this.f3373l);
            k0 k0Var = this.f3372k;
            androidx.collection.d0 d0Var = (androidx.collection.d0) k0Var.f3388c;
            int i2 = d0Var.b;
            if (i2 == 3) {
                int i3 = k0Var.b;
                k0Var.b = i3 + 1;
                if (i3 < 0 || i3 >= i2) {
                    kotlinx.io.a.i("Index must be between 0 and size");
                    return;
                } else {
                    long[] jArr = d0Var.f2114a;
                    long j3 = jArr[i3];
                    jArr[i3] = j2;
                }
            } else {
                d0Var.a(j2);
            }
            if (k0Var.b == 3) {
                k0Var.b = 0;
            }
            long[] jArr2 = d0Var.f2114a;
            int i4 = d0Var.b;
            float fIntBitsToFloat = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float fIntBitsToFloat2 = 0.0f;
            for (int i5 = 0; i5 < i4; i5++) {
                fIntBitsToFloat2 += Float.intBitsToFloat((int) (jArr2[i5] >> 32));
            }
            int i6 = d0Var.b;
            float f2 = fIntBitsToFloat2 / i6;
            long[] jArr3 = d0Var.f2114a;
            for (int i7 = 0; i7 < i6; i7++) {
                fIntBitsToFloat += Float.intBitsToFloat((int) (jArr3[i7] & 4294967295L));
            }
            yVar.l1(new r((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat / d0Var.b)) & 4294967295L), true));
        }
    }

    public final void h(androidx.compose.ui.input.indirect.b bVar, androidx.compose.ui.input.indirect.b bVar2, androidx.compose.ui.input.indirect.a aVar, long j2) {
        if (this.f3368g == null) {
            this.f3368g = new in.swiggy.android.mvvm.home.e1(11);
        }
        this.f3373l = 0L;
        in.swiggy.android.mvvm.home.e1 e1VarE = e();
        y yVar = this.f3363a;
        d0.a(e1VarE, bVar, yVar.q, aVar, this.f3371j, this.f3373l);
        long jF = androidx.compose.ui.geometry.b.f(d0.i(bVar2, yVar.q, aVar), j2);
        if (((Boolean) yVar.r.invoke(new androidx.compose.ui.input.pointer.a0(1))).booleanValue()) {
            this.f3369h = androidx.compose.ui.node.k.i(yVar).Q(0L);
            yVar.l1(new s(jF));
        }
        k0 k0Var = this.f3372k;
        k0Var.b = 0;
        ((androidx.collection.d0) k0Var.f3388c).b = 0;
    }
}
