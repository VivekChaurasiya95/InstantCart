package in.swiggy.android.docamerapaybill.viewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45443a;
    public final /* synthetic */ e b;

    public /* synthetic */ b(e eVar, int i2) {
        this.f45443a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f45443a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                if (((in.swiggy.android.repositories.saveablecontexts.f) eVar.c4()).T()) {
                    in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g("-", eVar.f45446d));
                    eVar.R.f(false);
                    eVar.W3();
                }
                break;
            default:
                String str = (String) obj;
                str.getClass();
                eVar.d4().a(str, e.Y3(eVar, null, null, null, 7));
                break;
        }
        return Unit.f87273a;
    }
}
