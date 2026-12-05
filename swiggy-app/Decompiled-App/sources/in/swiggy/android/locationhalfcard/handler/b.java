package in.swiggy.android.locationhalfcard.handler;

import in.swiggy.android.commons.utils.l;
import in.swiggy.android.mndutils.navigation.b1;
import in.swiggy.koordinates.addressDefaulting.models.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55502a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f55503c;

    public /* synthetic */ b(c cVar, i iVar, int i2) {
        this.f55502a = i2;
        this.b = cVar;
        this.f55503c = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f55502a;
        i iVar = this.f55503c;
        c cVar = this.b;
        switch (i2) {
            case 0:
                iVar.getClass();
                cVar.f55512j.setValue(new l(new b1(iVar, cVar.f55504a.c())));
                break;
            case 1:
                cVar.d(iVar, cVar.x);
                break;
            default:
                cVar.s = false;
                cVar.e(iVar);
                break;
        }
        return Unit.f87273a;
    }
}
