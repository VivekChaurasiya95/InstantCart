package in.swiggy.android.mxn.grid.viewmodels.remotelottie;

import in.swiggy.android.mvvm.services.k;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59691a = 0;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f59692c;

    public /* synthetic */ c(k kVar, e eVar) {
        this.f59692c = kVar;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f59691a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                return this.f59692c.f(eVar.getPlaceHolderImageRes());
            default:
                in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(eVar.M, eVar.o, this.f59692c, eVar.f59694k.getData().getDynamicInfoV2(), null, null, new b(eVar, 1), 97);
                dVar.c();
                return dVar;
        }
    }

    public /* synthetic */ c(e eVar, k kVar) {
        this.b = eVar;
        this.f59692c = kVar;
    }
}
