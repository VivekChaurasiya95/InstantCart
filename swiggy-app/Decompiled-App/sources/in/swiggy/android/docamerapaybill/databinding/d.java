package in.swiggy.android.docamerapaybill.databinding;

import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45381a;
    public in.swiggy.android.docamerapaybill.viewmodels.e b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f45381a) {
            case 0:
                in.swiggy.android.docamerapaybill.viewmodels.e eVar = this.b;
                String str = eVar.e4().U;
                if (str != null) {
                    eVar.j4(str, false);
                }
                break;
            default:
                in.swiggy.android.docamerapaybill.viewmodels.e eVar2 = this.b;
                eVar2.X.postValue(Boolean.TRUE);
                String str2 = eVar2.e4().T;
                if (str2 == null) {
                    str2 = "";
                }
                eVar2.b4().d(eVar2.a4("paybillViewRestaurant", p0.e(new Pair("cta", str2))));
                break;
        }
        return null;
    }
}
