package in.swiggy.android.dish.pdp.viewmodels;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.dishkit.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43761a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f43761a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f43761a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((Ref$BooleanRef) obj2).f87424a = ((Boolean) obj).booleanValue();
                break;
            default:
                h hVar = (h) obj2;
                ObservableInt observableInt = hVar.K;
                int i3 = observableInt.b;
                int iY3 = hVar.Y3();
                hVar.A2.f(iY3);
                if (iY3 == 1 && i3 == 0) {
                    hVar.D.f43725a.setValue(new l(n.f43890a));
                } else {
                    observableInt.f(iY3);
                }
                androidx.camera.view.c cVar = hVar.o2;
                if (cVar != null) {
                    cVar.b(hVar);
                }
                break;
        }
        return Unit.f87273a;
    }
}
