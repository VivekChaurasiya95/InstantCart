package in.swiggy.address.searchLocation.ui.dialog;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.android.feature.home.bookinghud.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28740a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.searchLocation.actionHandler.a f28741c;

    public /* synthetic */ a(c cVar, in.swiggy.address.searchLocation.actionHandler.a aVar) {
        this.f28740a = 0;
        this.b = cVar;
        this.f28741c = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28740a;
        in.swiggy.address.searchLocation.actionHandler.a aVar = this.f28741c;
        c cVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    f.f(cVar, aVar, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                num.getClass();
                f.e(cVar, aVar, mVar, j.t(65));
                break;
            default:
                num.getClass();
                f.f(cVar, aVar, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(c cVar, in.swiggy.address.searchLocation.actionHandler.a aVar, int i2, int i3) {
        this.f28740a = i3;
        this.b = cVar;
        this.f28741c = aVar;
    }
}
