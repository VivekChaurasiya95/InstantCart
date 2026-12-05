package in.swiggy.android.feature.print.viewmodels;

import androidx.compose.runtime.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49795a = 0;
    public final /* synthetic */ in.swiggy.android.feature.print.model.l b;

    public /* synthetic */ d0(in.swiggy.android.feature.print.model.l lVar) {
        this.b = lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f49795a;
        in.swiggy.android.feature.print.model.l lVar = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    in.swiggy.android.composer.common.g.c(lVar.f49743a, lVar.b, lVar.f49744c, lVar.f49745d, lVar.f49746e, lVar.f49747f, null, null, i0Var, 0, 192);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                org.slf4j.helpers.g.m0(lVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d0(in.swiggy.android.feature.print.model.l lVar, int i2) {
        this.b = lVar;
    }
}
