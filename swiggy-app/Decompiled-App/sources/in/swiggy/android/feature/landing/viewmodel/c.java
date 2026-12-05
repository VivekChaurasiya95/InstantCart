package in.swiggy.android.feature.landing.viewmodel;

import androidx.databinding.ObservableInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49361a;
    public final /* synthetic */ f b;

    public /* synthetic */ c(f fVar, int i2) {
        this.f49361a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f49361a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                ObservableInt observableInt = fVar.U1;
                observableInt.f(iIntValue);
                fVar.V1.f(iIntValue2);
                observableInt.b();
                break;
            default:
                ((Boolean) obj2).getClass();
                ((u) fVar).K5((String) obj);
                break;
        }
        return Unit.f87273a;
    }
}
