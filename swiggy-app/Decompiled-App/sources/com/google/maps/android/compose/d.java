package com.google.maps.android.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static final void a(final LatLng latLng, final long j2, final double d2, long j3, float f2, final float f3, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(139485030);
        androidx.compose.runtime.a aVar = i0Var.f6539a;
        long j4 = (i3 & 16) != 0 ? a0.b : j3;
        boolean z = aVar instanceof m;
        final float f4 = (i3 & 64) != 0 ? 10.0f : f2;
        final long j5 = j4;
        final CircleKt$Circle$2 circleKt$Circle$2 = new CircleKt$Circle$2(z ? (m) aVar : null, latLng, j2, d2, j5, f4, f3);
        i0Var.k0(1886828752);
        if (!z) {
            androidx.compose.runtime.t.m();
            throw null;
        }
        i0Var.h0();
        if (i0Var.S) {
            i0Var.l(new Function0<e>() { // from class: com.google.maps.android.compose.CircleKt$Circle-rQ_Q3OA$$inlined$ComposeNode$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ((CircleKt$Circle$2) circleKt$Circle$2).invoke();
                }
            });
        } else {
            i0Var.w0();
        }
        androidx.compose.runtime.j.s(i0Var, CircleKt$Circle$1.b, CircleKt$Circle$3$1.b);
        androidx.compose.runtime.j.r(i0Var, latLng, CircleKt$Circle$3$2.b);
        androidx.compose.runtime.j.r(i0Var, false, CircleKt$Circle$3$3.b);
        androidx.compose.runtime.j.r(i0Var, new a0(j2), CircleKt$Circle$3$4.b);
        androidx.compose.runtime.j.r(i0Var, Double.valueOf(d2), CircleKt$Circle$3$5.b);
        androidx.compose.runtime.j.r(i0Var, new a0(j5), CircleKt$Circle$3$6.b);
        androidx.compose.runtime.j.r(i0Var, null, CircleKt$Circle$3$7.b);
        androidx.compose.runtime.j.r(i0Var, Float.valueOf(f4), CircleKt$Circle$3$8.b);
        androidx.compose.runtime.j.r(i0Var, null, CircleKt$Circle$3$9.b);
        androidx.compose.runtime.j.r(i0Var, true, CircleKt$Circle$3$10.b);
        androidx.compose.runtime.j.r(i0Var, Float.valueOf(f3), CircleKt$Circle$3$11.b);
        i0Var.s(true);
        i0Var.s(false);
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: com.google.maps.android.compose.CircleKt$Circle$4

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ Function1 f23292h = CircleKt$Circle$1.b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                d.a(latLng, j2, d2, j5, f4, f3, (androidx.compose.runtime.m) obj, i2 | 1, i3);
                return Unit.f87273a;
            }
        };
    }

    public static final void b(final ArrayList arrayList, final long j2, final long j3, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-52967640);
        androidx.compose.runtime.a aVar = i0Var.f6539a;
        final EmptyList emptyList = EmptyList.f87280a;
        final PolygonKt$Polygon$2 polygonKt$Polygon$2 = new PolygonKt$Polygon$2((m) aVar, arrayList, j2, emptyList, j3);
        i0Var.k0(1886828752);
        if (!(aVar instanceof m)) {
            androidx.compose.runtime.t.m();
            throw null;
        }
        i0Var.h0();
        if (i0Var.S) {
            i0Var.l(new Function0<w>() { // from class: com.google.maps.android.compose.PolygonKt$Polygon-qT8xWJw$$inlined$ComposeNode$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ((PolygonKt$Polygon$2) polygonKt$Polygon$2).invoke();
                }
            });
        } else {
            i0Var.w0();
        }
        androidx.compose.runtime.j.s(i0Var, PolygonKt$Polygon$1.b, PolygonKt$Polygon$3$1.b);
        androidx.compose.runtime.j.r(i0Var, arrayList, PolygonKt$Polygon$3$2.b);
        androidx.compose.runtime.j.r(i0Var, false, PolygonKt$Polygon$3$3.b);
        androidx.compose.runtime.j.r(i0Var, new a0(j2), PolygonKt$Polygon$3$4.b);
        androidx.compose.runtime.j.r(i0Var, false, PolygonKt$Polygon$3$5.b);
        androidx.compose.runtime.j.r(i0Var, emptyList, PolygonKt$Polygon$3$6.b);
        androidx.compose.runtime.j.r(i0Var, new a0(j3), PolygonKt$Polygon$3$7.b);
        if (i0Var.S || !Intrinsics.e(i0Var.U(), 0)) {
            i0Var.t0(0);
            i0Var.b(0, PolygonKt$Polygon$3$8.b);
        }
        androidx.compose.runtime.j.r(i0Var, null, PolygonKt$Polygon$3$9.b);
        androidx.compose.runtime.j.r(i0Var, Float.valueOf(4.0f), PolygonKt$Polygon$3$10.b);
        androidx.compose.runtime.j.r(i0Var, null, PolygonKt$Polygon$3$11.b);
        androidx.compose.runtime.j.r(i0Var, true, PolygonKt$Polygon$3$12.b);
        androidx.compose.runtime.j.r(i0Var, Float.valueOf(2.0f), PolygonKt$Polygon$3$13.b);
        i0Var.s(true);
        i0Var.s(false);
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(i2, j2, j3, arrayList, emptyList) { // from class: com.google.maps.android.compose.PolygonKt$Polygon$4
            public final /* synthetic */ ArrayList b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ long f23382c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ List f23383d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ long f23384e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ Function1 f23385f = PolygonKt$Polygon$1.b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.b = arrayList;
                this.f23382c = j2;
                this.f23383d = emptyList;
                this.f23384e = j3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                long j4 = this.f23384e;
                d.b(this.b, this.f23382c, j4, (androidx.compose.runtime.m) obj, 100663297);
                return Unit.f87273a;
            }
        };
    }

    public static final u c(List list, com.google.android.gms.maps.model.e eVar) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            o oVar = (o) next;
            if ((oVar instanceof u) && ((u) oVar).b.equals(eVar)) {
                break;
            }
        }
        if (next instanceof u) {
            return (u) next;
        }
        return null;
    }
}
