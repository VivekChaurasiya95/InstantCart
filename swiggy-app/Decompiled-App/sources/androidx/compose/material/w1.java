package androidx.compose.material;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6044a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6045c;

    public /* synthetic */ w1(int i2, Object obj, Object obj2) {
        this.f6044a = i2;
        this.b = obj;
        this.f6045c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f6044a;
        Object obj2 = this.f6045c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                g2 g2Var = (g2) obj3;
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) obj2;
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                q qVar = g2Var.f5608a;
                if (((androidx.compose.runtime.w2) qVar.f5861g).getValue() != ModalBottomSheetValue.Hidden) {
                    androidx.compose.ui.semantics.y.a(b0Var, new u1(g2Var, d0Var, 0));
                    Object value = ((androidx.compose.runtime.w2) qVar.f5861g).getValue();
                    ModalBottomSheetValue modalBottomSheetValue = ModalBottomSheetValue.HalfExpanded;
                    if (value == modalBottomSheetValue) {
                        b0Var.a(androidx.compose.ui.semantics.m.t, new androidx.compose.ui.semantics.a(null, new u1(g2Var, d0Var, 1)));
                    } else if (qVar.d().f5809a.containsKey(modalBottomSheetValue)) {
                        b0Var.a(androidx.compose.ui.semantics.m.u, new androidx.compose.ui.semantics.a(null, new u1(g2Var, d0Var, 2)));
                    }
                }
                break;
            case 1:
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                androidx.compose.ui.semantics.y.h(b0Var2, (String) obj3);
                androidx.compose.ui.semantics.y.e(b0Var2, null, new v1(0, (Function0) obj2));
                break;
            case 2:
                androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) obj3;
                androidx.compose.runtime.y2 y2Var2 = (androidx.compose.runtime.y2) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                float fV0 = dVar.v0(2.0f);
                float f2 = fV0 / 2.0f;
                androidx.compose.ui.graphics.drawscope.d.I(dVar, ((androidx.compose.ui.graphics.a0) y2Var.getValue()).f7017a, dVar.v0(w2.f6046a) - f2, 0L, new androidx.compose.ui.graphics.drawscope.h(fV0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30), PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
                if (androidx.compose.ui.unit.g.b(((androidx.compose.ui.unit.g) y2Var2.getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0) {
                    androidx.compose.ui.graphics.drawscope.d.I(dVar, ((androidx.compose.ui.graphics.a0) y2Var.getValue()).f7017a, dVar.v0(((androidx.compose.ui.unit.g) y2Var2.getValue()).f8729a) - f2, 0L, androidx.compose.ui.graphics.drawscope.g.f7088a, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
                }
                break;
            default:
                ((androidx.compose.runtime.w2) ((h2) obj3).f5631a).setValue(new androidx.compose.foundation.layout.j0((androidx.compose.foundation.layout.n0) obj2, (androidx.compose.foundation.layout.x2) obj));
                break;
        }
        return Unit.f87273a;
    }
}
