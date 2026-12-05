package in.swiggy.android.doeventdetail.ui;

import androidx.databinding.ObservableInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47049a;
    public final /* synthetic */ EventsDetailFragment b;

    public /* synthetic */ c(EventsDetailFragment eventsDetailFragment, int i2) {
        this.f47049a = i2;
        this.b = eventsDetailFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ObservableInt observableInt;
        ObservableInt observableInt2;
        int i2 = this.f47049a;
        EventsDetailFragment eventsDetailFragment = this.b;
        Integer num = (Integer) obj;
        switch (i2) {
            case 0:
                num.getClass();
                int i3 = EventsDetailFragment.A1;
                in.swiggy.android.doeventdetail.viewmodels.b bVar = (in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1();
                bVar.a4(bVar.z);
                bVar.f46727m.f(false);
                bVar.e4();
                break;
            default:
                int iIntValue = num.intValue();
                int i4 = EventsDetailFragment.A1;
                in.swiggy.android.doeventdetail.usecases.a aVar = ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1()).A;
                if (aVar != null && (observableInt2 = aVar.f47059e) != null) {
                    observableInt2.f(iIntValue);
                }
                in.swiggy.android.doeventdetail.usecases.a aVar2 = ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1()).A;
                if (aVar2 != null && (observableInt = aVar2.f47059e) != null) {
                    observableInt.b();
                }
                break;
        }
        return Unit.f87273a;
    }
}
