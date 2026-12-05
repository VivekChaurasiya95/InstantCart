package in.swiggy.android.feature.vegmode;

import androidx.compose.runtime.i0;
import in.swiggy.android.commons.utils.AppType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50615a = 1;
    public final /* synthetic */ n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppType f50616c;

    public /* synthetic */ s(n nVar, AppType appType) {
        this.b = nVar;
        this.f50616c = appType;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f50615a;
        AppType appType = this.f50616c;
        n nVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                k.a.p(nVar, appType, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k.a.p(nVar, appType, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ s(n nVar, AppType appType, int i2) {
        this.b = nVar;
        this.f50616c = appType;
    }
}
