package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42801a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ d0(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f42801a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f42801a;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i2) {
            case 0:
                o0 o0Var = (o0) aVar;
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                ObservableInt observableInt = o0Var.B4;
                observableInt.f(iIntValue);
                o0Var.G4.f(iIntValue2);
                observableInt.b();
                break;
            default:
                q0 q0Var = (q0) aVar;
                String str = (String) obj;
                ((Boolean) obj2).getClass();
                str.getClass();
                q0Var.f42949f.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.l1(str, (String) q0Var.f42951h.getF87262a())));
                break;
        }
        return Unit.f87273a;
    }
}
