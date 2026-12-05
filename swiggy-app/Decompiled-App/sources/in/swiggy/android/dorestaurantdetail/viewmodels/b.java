package in.swiggy.android.dorestaurantdetail.viewmodels;

import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.PopUpClickEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47267a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f47267a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar;
        int i2 = this.f47267a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                if (((PopUpClickEvent) obj).getOnButtonClickEvent()) {
                    cVar.f4(cVar.c2);
                }
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                in.swiggy.android.doeventdetail.usecases.a aVar2 = cVar.A;
                aVar2.f47059e.f(iIntValue);
                aVar2.f47059e.b();
                break;
            case 2:
                if (((Integer) obj).intValue() == 0 && (aVar = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) cVar.A1.b) != null) {
                    aVar.A = false;
                }
                break;
            default:
                if (((f) cVar.g4()).T()) {
                    cVar.f4(cVar.c2);
                }
                break;
        }
        return Unit.f87273a;
    }
}
