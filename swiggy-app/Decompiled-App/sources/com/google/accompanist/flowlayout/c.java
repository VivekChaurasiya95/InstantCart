package com.google.accompanist.flowlayout;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l2;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.q;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.d;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final void a(final q qVar, final LayoutOrientation layoutOrientation, final SizeMode sizeMode, final MainAxisAlignment mainAxisAlignment, final FlowCrossAxisAlignment flowCrossAxisAlignment, final MainAxisAlignment mainAxisAlignment2, final f fVar, m mVar, final int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1567419051);
        if ((i2 & 14) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= i0Var.g(layoutOrientation) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= i0Var.g(sizeMode) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= i0Var.g(mainAxisAlignment) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= i0Var.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i3 |= i0Var.g(flowCrossAxisAlignment) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((3670016 & i2) == 0) {
            i3 |= i0Var.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 1048576 : 524288;
        }
        if ((29360128 & i2) == 0) {
            i3 |= i0Var.g(mainAxisAlignment2) ? 8388608 : 4194304;
        }
        if ((234881024 & i2) == 0) {
            i3 |= i0Var.g(fVar) ? 67108864 : 33554432;
        }
        if ((191739611 & i3) == 38347922 && i0Var.I()) {
            i0Var.c0();
        } else {
            b bVar = new b(layoutOrientation, sizeMode, mainAxisAlignment, mainAxisAlignment2, flowCrossAxisAlignment);
            i0Var.k0(-1323940314);
            d dVar = (d) i0Var.k(i1.f8066h);
            LayoutDirection layoutDirection = (LayoutDirection) i0Var.k(i1.n);
            r2 r2Var = (r2) i0Var.k(i1.t);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            f fVarD = androidx.compose.ui.layout.i0.d(qVar);
            int i4 = (((((i3 << 3) & 112) | ((i3 >> 24) & 14)) << 9) & 7168) | 6;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            i0Var.y = false;
            j.r(i0Var, bVar, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, dVar, androidx.compose.ui.node.f.f7795e);
            j.r(i0Var, layoutDirection, androidx.compose.ui.node.f.f7798h);
            j.r(i0Var, r2Var, androidx.compose.ui.node.f.f7799i);
            i0Var.r();
            fVarD.invoke(new l2(i0Var), i0Var, 0);
            i0Var.k0(2058660585);
            fVar.invoke(i0Var, Integer.valueOf((i4 >> 9) & 14));
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<m, Integer, Unit>() { // from class: com.google.accompanist.flowlayout.FlowKt$Flow$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                c.a(qVar, layoutOrientation, sizeMode, mainAxisAlignment, flowCrossAxisAlignment, mainAxisAlignment2, fVar, (m) obj, i2 | 1);
                return Unit.f87273a;
            }
        };
    }

    public static final void b(final q qVar, SizeMode sizeMode, final MainAxisAlignment mainAxisAlignment, FlowCrossAxisAlignment flowCrossAxisAlignment, MainAxisAlignment mainAxisAlignment2, final f fVar, m mVar, final int i2) {
        int i3;
        MainAxisAlignment mainAxisAlignment3;
        SizeMode sizeMode2;
        FlowCrossAxisAlignment flowCrossAxisAlignment2;
        final SizeMode sizeMode3;
        final FlowCrossAxisAlignment flowCrossAxisAlignment3;
        final MainAxisAlignment mainAxisAlignment4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-137566119);
        int i4 = i2 | (i0Var.g(qVar) ? 4 : 2) | 748592;
        if ((23967451 & i4) == 4793490 && i0Var.I()) {
            i0Var.c0();
            sizeMode3 = sizeMode;
            flowCrossAxisAlignment3 = flowCrossAxisAlignment;
            mainAxisAlignment4 = mainAxisAlignment2;
        } else {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                i3 = i4 & (-3670017);
                mainAxisAlignment3 = mainAxisAlignment;
                sizeMode2 = SizeMode.Wrap;
                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
            } else {
                i0Var.c0();
                i3 = i4 & (-3670017);
                sizeMode2 = sizeMode;
                flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                mainAxisAlignment3 = mainAxisAlignment2;
            }
            i0Var.t();
            a(qVar, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment, flowCrossAxisAlignment2, mainAxisAlignment3, fVar, i0Var, (i3 & 14) | 102460848);
            sizeMode3 = sizeMode2;
            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
            mainAxisAlignment4 = mainAxisAlignment3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<m, Integer, Unit>(sizeMode3, mainAxisAlignment, flowCrossAxisAlignment3, mainAxisAlignment4, fVar, i2) { // from class: com.google.accompanist.flowlayout.FlowKt$FlowRow$1

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ SizeMode f16546c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ MainAxisAlignment f16547d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ FlowCrossAxisAlignment f16548e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ MainAxisAlignment f16549f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ f f16550g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                f fVar2 = this.f16550g;
                c.b(this.b, this.f16546c, this.f16547d, this.f16548e, this.f16549f, fVar2, (m) obj, 12583297);
                return Unit.f87273a;
            }
        };
    }
}
