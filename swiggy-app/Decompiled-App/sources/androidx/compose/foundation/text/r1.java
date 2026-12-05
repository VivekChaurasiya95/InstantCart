package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5028a = 0;
    public final /* synthetic */ androidx.compose.ui.text.input.y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5032f;

    public /* synthetic */ r1(androidx.compose.foundation.text.input.internal.j jVar, androidx.compose.ui.text.input.r rVar, androidx.compose.ui.text.input.y yVar, i1 i1Var, androidx.compose.ui.graphics.w wVar) {
        this.f5029c = jVar;
        this.f5030d = rVar;
        this.b = yVar;
        this.f5031e = i1Var;
        this.f5032f = wVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5028a;
        Object obj2 = this.f5032f;
        Object obj3 = this.f5031e;
        Object obj4 = this.f5030d;
        Object obj5 = this.f5029c;
        androidx.compose.ui.text.input.y yVar = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.text.input.r rVar = (androidx.compose.ui.text.input.r) obj4;
                i1 i1Var = (i1) obj3;
                androidx.compose.ui.graphics.w wVar = (androidx.compose.ui.graphics.w) obj2;
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                h0Var.a();
                float fI = ((androidx.compose.foundation.text.input.internal.j) obj5).f4806c.i();
                if (fI != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    long j2 = yVar.b;
                    int i3 = androidx.compose.ui.text.a1.f8308c;
                    int iB = rVar.b((int) (j2 >> 32));
                    m2 m2VarD = i1Var.d();
                    androidx.compose.ui.geometry.c cVarC = m2VarD != null ? m2VarD.f4920a.c(iB) : new androidx.compose.ui.geometry.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    float fFloor = (float) Math.floor(h0Var.v0(2.0f));
                    float f2 = fFloor < 1.0f ? 1.0f : fFloor;
                    float f3 = f2 / 2.0f;
                    float f4 = cVarC.f6993a + f3;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (h0Var.f7814a.h() >> 32)) - f3;
                    if (f4 > fIntBitsToFloat) {
                        f4 = fIntBitsToFloat;
                    }
                    if (f4 >= f3) {
                        f3 = f4;
                    }
                    float fFloor2 = ((int) f2) % 2 == 1 ? ((float) Math.floor(f3)) + 0.5f : (float) Math.rint(f3);
                    androidx.compose.ui.graphics.drawscope.d.K(h0Var, wVar, (((long) Float.floatToRawIntBits(cVarC.b)) & 4294967295L) | (Float.floatToRawIntBits(fFloor2) << 32), (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(cVarC.f6995d)) & 4294967295L), f2, fI, 432);
                }
                break;
            default:
                androidx.compose.foundation.text.input.internal.t tVar = (androidx.compose.foundation.text.input.internal.t) obj;
                androidx.compose.foundation.text.input.internal.p pVar = ((androidx.compose.foundation.text.input.internal.b) obj5).f4791a;
                tVar.f4832h = yVar;
                tVar.f4833i = (androidx.compose.ui.text.input.j) obj4;
                tVar.f4827c = (e0) obj3;
                tVar.f4828d = (Function1) obj2;
                tVar.f4829e = pVar != null ? pVar.p : null;
                tVar.f4830f = pVar != null ? pVar.q : null;
                tVar.f4831g = pVar != null ? (androidx.compose.ui.platform.r2) androidx.compose.ui.node.c0.a(pVar, androidx.compose.ui.platform.i1.t) : null;
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ r1(androidx.compose.ui.text.input.y yVar, androidx.compose.foundation.text.input.internal.b bVar, androidx.compose.ui.text.input.j jVar, e0 e0Var, Function1 function1) {
        this.b = yVar;
        this.f5029c = bVar;
        this.f5030d = jVar;
        this.f5031e = e0Var;
        this.f5032f = function1;
    }
}
