package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43467a;
    public final /* synthetic */ l b;

    public /* synthetic */ k(l lVar, int i2) {
        this.f43467a = i2;
        this.b = lVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f43467a;
        l lVar = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                in.swiggy.android.dls.addbutton.r rVar = in.swiggy.android.dls.addbutton.r.f43982c;
                l lVar2 = this.b;
                return new in.swiggy.android.dls.addbutton.g(rVar, new k(lVar2, 2), new k(lVar2, i3), new ComboGroupViewModel$addButtomDataModel$2$1(0, lVar2, l.class, "goToCart", "goToCart()V", 0), "", lVar2.f43477m.b, null, null, null, null, lVar2.p, null, null, null, null, null, null, 260032);
            case 1:
                ObservableInt observableInt = lVar.f43477m;
                int i4 = observableInt.b;
                if (i4 >= 1) {
                    observableInt.f(i4 - 1);
                }
                lVar.f43468d.k(observableInt.b);
                lVar.R3();
                ((MutableLiveData) lVar.f43469e.b).setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.d()));
                return Unit.f87273a;
            default:
                ObservableInt observableInt2 = lVar.f43477m;
                observableInt2.f(observableInt2.b + 1);
                lVar.f43468d.k(observableInt2.b);
                lVar.R3();
                ((MutableLiveData) lVar.f43469e.b).setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.d()));
                return Unit.f87273a;
        }
    }
}
