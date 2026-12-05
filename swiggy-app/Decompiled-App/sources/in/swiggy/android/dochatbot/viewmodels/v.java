package in.swiggy.android.dochatbot.viewmodels;

import androidx.databinding.ObservableInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f45680a;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        x xVar = this.f45680a;
        ObservableInt observableInt = xVar.O;
        observableInt.f(iIntValue);
        xVar.P.f(iIntValue2);
        observableInt.b();
        return Unit.f87273a;
    }
}
