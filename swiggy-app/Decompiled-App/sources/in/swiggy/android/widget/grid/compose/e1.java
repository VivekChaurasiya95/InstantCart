package in.swiggy.android.widget.grid.compose;

import androidx.compose.runtime.y2;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71563a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f71564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f71565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f71566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f71567f;

    public /* synthetic */ e1(kotlinx.coroutines.d0 d0Var, boolean z, int i2, androidx.compose.foundation.lazy.d0 d0Var2, y2 y2Var) {
        this.f71567f = d0Var;
        this.b = z;
        this.f71564c = i2;
        this.f71565d = d0Var2;
        this.f71566e = y2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fC;
        int i2 = this.f71563a;
        Object obj = this.f71567f;
        switch (i2) {
            case 0:
                kotlinx.coroutines.n.w((kotlinx.coroutines.d0) obj, null, null, new GridRowRendererKt$GridRow$8$2$1$1$3$2$1$1(this.b, this.f71564c, this.f71565d, this.f71566e, null), 3);
                return Unit.f87273a;
            default:
                y2 y2Var = (y2) obj;
                boolean z = this.b;
                int i3 = this.f71564c;
                if (z) {
                    int i4 = i3 - 1;
                    fC = ((Number) this.f71566e.getValue()).intValue() / (i4 >= 1 ? i4 : 1);
                } else {
                    androidx.compose.foundation.lazy.d0 d0Var = this.f71565d;
                    androidx.compose.foundation.lazy.u uVarI = d0Var.i();
                    androidx.compose.foundation.lazy.z zVar = d0Var.f3759e;
                    androidx.compose.foundation.lazy.v vVar = (androidx.compose.foundation.lazy.v) CollectionsKt.firstOrNull(uVarI.f4270k);
                    int iA = zVar.a();
                    int iB = zVar.b();
                    int i5 = (vVar != null ? vVar.p : 0) + d0Var.i().q;
                    float fFloatValue = ((Number) y2Var.getValue()).floatValue();
                    boolean zB = d0Var.b();
                    boolean zD = d0Var.d();
                    if (i3 <= 1 || !zB) {
                        fC = 0.0f;
                    } else if (zD) {
                        float f2 = i5 > 0 ? iB / i5 : 0.0f;
                        float f3 = i3;
                        float fC2 = f3 - (kotlin.ranges.r.c(fFloatValue, 1.0f / f3, 1.0f) * f3);
                        if (fC2 < 1.0f) {
                            fC2 = 1.0f;
                        }
                        fC = kotlin.ranges.r.c((iA + f2) / fC2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    } else {
                        fC = 1.0f;
                    }
                }
                return Float.valueOf(fC);
        }
    }

    public /* synthetic */ e1(boolean z, int i2, androidx.compose.foundation.lazy.d0 d0Var, y2 y2Var, y2 y2Var2) {
        this.b = z;
        this.f71564c = i2;
        this.f71565d = d0Var;
        this.f71566e = y2Var;
        this.f71567f = y2Var2;
    }
}
