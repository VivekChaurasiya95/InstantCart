package in.swiggy.android.compose.instamart.print.composable;

import androidx.compose.runtime.i0;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33515a;
    public final /* synthetic */ in.swiggy.android.compose.instamart.print.viewmodel.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f33516c;

    public /* synthetic */ a(in.swiggy.android.compose.instamart.print.viewmodel.k kVar, y yVar) {
        this.f33515a = 0;
        this.b = kVar;
        this.f33516c = yVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33515a;
        y yVar = this.f33516c;
        in.swiggy.android.compose.instamart.print.viewmodel.k kVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q.g(kVar, yVar, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                num.getClass();
                q.h(kVar, yVar, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                num.getClass();
                q.g(kVar, yVar, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(in.swiggy.android.compose.instamart.print.viewmodel.k kVar, y yVar, int i2, int i3) {
        this.f33515a = i3;
        this.b = kVar;
        this.f33516c = yVar;
    }
}
