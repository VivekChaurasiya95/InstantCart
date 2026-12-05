package in.swiggy.android.doeventdetail.viewmodels;

import in.swiggy.android.repositories.saveablecontexts.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47066a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f47066a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar;
        int i2 = this.f47066a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                if (((f) bVar.f4()).T()) {
                    bVar.e4();
                }
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                in.swiggy.android.doeventdetail.usecases.a aVar2 = bVar.A;
                aVar2.f47059e.f(iIntValue);
                aVar2.f47059e.b();
                break;
            default:
                if (((Integer) obj).intValue() == 0 && (aVar = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) bVar.W.b) != null) {
                    aVar.A = false;
                }
                break;
        }
        return Unit.f87273a;
    }
}
