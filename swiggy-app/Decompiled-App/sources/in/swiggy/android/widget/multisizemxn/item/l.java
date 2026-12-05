package in.swiggy.android.widget.multisizemxn.item;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75963a;
    public final /* synthetic */ o b;

    public /* synthetic */ l(o oVar, int i2) {
        this.f75963a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f75963a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.listingkit.actions.c cVar = (in.swiggy.android.listingkit.actions.c) obj;
                cVar.getClass();
                in.swiggy.android.listingkit.handlers.c cVar2 = oVar.p;
                if (cVar2 != null) {
                    cVar2.I2(cVar, oVar);
                }
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                ObservableBoolean observableBoolean = oVar.G;
                boolean z = false;
                if (1 <= iIntValue && iIntValue < 96) {
                    z = true;
                }
                observableBoolean.f(!z);
                w.e("StaggeredImageItemViewModel", "Lottie progress: " + iIntValue + " " + observableBoolean.b);
                break;
        }
        return Unit.f87273a;
    }
}
