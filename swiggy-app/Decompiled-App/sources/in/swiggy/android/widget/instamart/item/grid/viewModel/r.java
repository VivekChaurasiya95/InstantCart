package in.swiggy.android.widget.instamart.item.grid.viewModel;

import androidx.databinding.ObservableBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74282a;
    public final /* synthetic */ t b;

    public /* synthetic */ r(t tVar, int i2) {
        this.f74282a = i2;
        this.b = tVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f74282a;
        t tVar = this.b;
        switch (i2) {
            case 0:
                return tVar.f74277j.f74130h.f(in.swiggy.dls.im.componentkit.c.instamart_placeholder);
            default:
                if (tVar.f74269a.getToggledState() != null) {
                    ObservableBoolean observableBoolean = tVar.f74278k;
                    if (!observableBoolean.b) {
                        if (tVar.r) {
                            observableBoolean.f(true);
                        } else {
                            tVar.q = true;
                        }
                    }
                }
                tVar.M0();
                return Unit.f87273a;
        }
    }
}
