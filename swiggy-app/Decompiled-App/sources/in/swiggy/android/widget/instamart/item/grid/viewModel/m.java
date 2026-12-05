package in.swiggy.android.widget.instamart.item.grid.viewModel;

import androidx.databinding.ObservableBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74247a;
    public final /* synthetic */ o b;

    public /* synthetic */ m(o oVar, int i2) {
        this.f74247a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f74247a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                ObservableBoolean observableBoolean = oVar.f74278k;
                observableBoolean.f(!observableBoolean.b);
                oVar.M0();
                return Unit.f87273a;
            default:
                return oVar.f74277j.f74130h.f(in.swiggy.dls.im.componentkit.c.instamart_placeholder);
        }
    }
}
