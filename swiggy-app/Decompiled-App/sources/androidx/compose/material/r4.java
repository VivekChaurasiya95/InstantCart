package androidx.compose.material;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r4 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5915a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f5920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f5921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f5922i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f5923j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f5924k;

    public /* synthetic */ r4(int i2, int i3, androidx.compose.ui.layout.t1 t1Var, androidx.compose.ui.layout.t1 t1Var2, androidx.compose.ui.layout.t1 t1Var3, androidx.compose.ui.layout.t1 t1Var4, androidx.compose.ui.layout.t1 t1Var5, androidx.compose.ui.layout.t1 t1Var6, n2 n2Var, androidx.compose.ui.layout.b1 b1Var) {
        this.b = i2;
        this.f5916c = i3;
        this.f5917d = t1Var;
        this.f5918e = t1Var2;
        this.f5919f = t1Var3;
        this.f5920g = t1Var4;
        this.f5921h = t1Var5;
        this.f5922i = t1Var6;
        this.f5923j = n2Var;
        this.f5924k = b1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5915a;
        int i3 = 0;
        Object obj2 = this.f5924k;
        Object obj3 = this.f5923j;
        Object obj4 = this.f5922i;
        Object obj5 = this.f5921h;
        Object obj6 = this.f5920g;
        Object obj7 = this.f5919f;
        Object obj8 = this.f5918e;
        Object obj9 = this.f5917d;
        int i4 = this.f5916c;
        int i5 = this.b;
        switch (i2) {
            case 0:
                ArrayList arrayList = (ArrayList) obj9;
                androidx.compose.ui.layout.b2 b2Var = (androidx.compose.ui.layout.b2) obj8;
                androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) obj7;
                j3 j3Var = (j3) obj5;
                androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj4;
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj3;
                Ref$IntRef ref$IntRef2 = (Ref$IntRef) obj2;
                androidx.compose.runtime.internal.f fVar2 = (androidx.compose.runtime.internal.f) obj6;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i6 = i5;
                int i7 = 0;
                while (i7 < size) {
                    int i8 = i5;
                    androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) arrayList.get(i7);
                    androidx.compose.ui.layout.s1.k(s1Var, t1Var, i6, i3);
                    arrayList2.add(new k4(b2Var.n0(i6), b2Var.n0(t1Var.f7711a)));
                    i6 += t1Var.f7711a;
                    i7++;
                    i5 = i8;
                    size = size;
                    arrayList = arrayList;
                    i3 = 0;
                }
                int i9 = i5;
                List listN = b2Var.n(TabSlots.Divider, fVar);
                int size2 = listN.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) listN.get(i10);
                    long j2 = bVar.f8722a;
                    int i11 = ref$IntRef.f87427a;
                    androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.b.b(j2, i11, i11, 0, 0, 8));
                    androidx.compose.ui.layout.s1.k(s1Var, t1VarR, 0, ref$IntRef2.f87427a - t1VarR.b);
                }
                boolean z = true;
                List listN2 = b2Var.n(TabSlots.Indicator, new androidx.compose.runtime.internal.f(new s4(fVar2, arrayList2, 1), true, -43203918));
                int size3 = listN2.size();
                int i12 = 0;
                while (i12 < size3) {
                    androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) listN2.get(i12);
                    int i13 = ref$IntRef.f87427a;
                    int i14 = ref$IntRef2.f87427a;
                    if (!((i13 >= 0 ? z : false) & (i14 >= 0 ? z : false))) {
                        androidx.compose.ui.unit.j.a("width and height must be >= 0");
                    }
                    androidx.compose.ui.layout.s1.k(s1Var, y0Var2.R(androidx.compose.ui.unit.c.h(i13, i13, i14, i14)), 0, 0);
                    i12++;
                    j3Var = j3Var;
                    z = true;
                }
                j3 j3Var2 = j3Var;
                androidx.compose.foundation.l2 l2Var = j3Var2.f5689a;
                Integer num = j3Var2.f5690c;
                if (num == null || num.intValue() != i4) {
                    j3Var2.f5690c = Integer.valueOf(i4);
                    k4 k4Var = (k4) CollectionsKt.W(i4, arrayList2);
                    if (k4Var != null) {
                        k4 k4Var2 = (k4) CollectionsKt.c0(arrayList2);
                        int iS = b2Var.S(k4Var2.f5714a + k4Var2.b) + i9;
                        int iF = iS - l2Var.f();
                        int iS2 = b2Var.S(k4Var.f5714a) - ((iF / 2) - (b2Var.S(k4Var.b) / 2));
                        int i15 = iS - iF;
                        if (i15 < 0) {
                            i15 = 0;
                        }
                        int iD = kotlin.ranges.r.d(iS2, 0, i15);
                        if (l2Var.g() != iD) {
                            kotlinx.coroutines.n.w(j3Var2.b, null, null, new ScrollableTabData$onLaidOut$1$1(j3Var2, iD, null), 3);
                        }
                    }
                }
                break;
            default:
                androidx.compose.ui.layout.t1 t1Var2 = (androidx.compose.ui.layout.t1) obj9;
                androidx.compose.ui.layout.t1 t1Var3 = (androidx.compose.ui.layout.t1) obj8;
                androidx.compose.ui.layout.t1 t1Var4 = (androidx.compose.ui.layout.t1) obj7;
                androidx.compose.ui.layout.t1 t1Var5 = (androidx.compose.ui.layout.t1) obj6;
                androidx.compose.ui.layout.t1 t1Var6 = (androidx.compose.ui.layout.t1) obj5;
                androidx.compose.ui.layout.t1 t1Var7 = (androidx.compose.ui.layout.t1) obj4;
                n2 n2Var = (n2) obj3;
                androidx.compose.ui.layout.b1 b1Var = (androidx.compose.ui.layout.b1) obj2;
                androidx.compose.ui.layout.s1 s1Var2 = (androidx.compose.ui.layout.s1) obj;
                float f2 = n2Var.b;
                float fL0 = b1Var.l0();
                LayoutDirection layoutDirection = b1Var.getLayoutDirection();
                androidx.compose.foundation.layout.a2 a2Var = n2Var.f5780c;
                int i16 = m2.f5746a;
                int iB = kotlin.math.c.b(a2Var.d() * fL0);
                int iB2 = kotlin.math.c.b(androidx.compose.foundation.layout.k.h(a2Var, layoutDirection) * fL0);
                float f3 = 12.0f * fL0;
                if (t1Var2 != null) {
                    androidx.compose.ui.layout.s1.k(s1Var2, t1Var2, 0, Math.round(((i5 - t1Var2.b) / 2.0f) * 1.0f));
                }
                if (t1Var3 != null) {
                    androidx.compose.ui.layout.s1.k(s1Var2, t1Var3, i4 - t1Var3.f7711a, Math.round(((i5 - t1Var3.b) / 2.0f) * 1.0f));
                }
                if (t1Var5 != null) {
                    androidx.compose.ui.layout.s1.k(s1Var2, t1Var5, kotlin.math.c.b(t1Var2 == null ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : (1.0f - f2) * (t1Var2.f7711a - f3)) + iB2, in.swiggy.android.widget.list.expandable.cta.di.a.I(f2, iB, -(t1Var5.b / 2)));
                }
                androidx.compose.ui.layout.s1.k(s1Var2, t1Var4, t1Var2 != null ? t1Var2.f7711a : 0, Math.max(iB, (t1Var5 != null ? t1Var5.b : 0) / 2));
                if (t1Var6 != null) {
                    androidx.compose.ui.layout.s1.k(s1Var2, t1Var6, t1Var2 != null ? t1Var2.f7711a : 0, Math.max(iB, (t1Var5 != null ? t1Var5.b : 0) / 2));
                }
                androidx.compose.ui.layout.s1.i(s1Var2, t1Var7, 0L);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ r4(int i2, ArrayList arrayList, androidx.compose.ui.layout.b2 b2Var, androidx.compose.runtime.internal.f fVar, j3 j3Var, int i3, androidx.compose.ui.unit.b bVar, Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2, androidx.compose.runtime.internal.f fVar2) {
        this.b = i2;
        this.f5917d = arrayList;
        this.f5918e = b2Var;
        this.f5919f = fVar;
        this.f5921h = j3Var;
        this.f5916c = i3;
        this.f5922i = bVar;
        this.f5923j = ref$IntRef;
        this.f5924k = ref$IntRef2;
        this.f5920g = fVar2;
    }
}
