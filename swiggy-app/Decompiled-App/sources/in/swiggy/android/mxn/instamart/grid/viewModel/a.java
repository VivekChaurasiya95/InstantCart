package in.swiggy.android.mxn.instamart.grid.viewModel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59817a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f59817a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f59817a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                cVar.W3();
                cVar.r.postValue(Boolean.TRUE);
                break;
            default:
                cVar.W3();
                cVar.r.postValue(Boolean.TRUE);
                break;
        }
        return Unit.f87273a;
    }
}
