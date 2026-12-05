package in.swiggy.android.fragments.combinedinventory;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.c;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.dialog.OfferAlertConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51373a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f51373a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f51373a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                MutableLiveData mutableLiveData = bVar.f51376e;
                Unit unit = Unit.f87273a;
                mutableLiveData.setValue(unit);
                bVar.f51377f.setValue(Boolean.TRUE);
                return unit;
            case 1:
                k[] kVarArr = b.f51374h;
                return new c(ButtonType.Primary, ((OfferAlertConfig) bVar.f51375d.getValue(bVar, b.f51374h[0])).f82650c, null, null, true, null, 224);
            default:
                bVar.f51377f.setValue(Boolean.TRUE);
                return Unit.f87273a;
        }
    }
}
