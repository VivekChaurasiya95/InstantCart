package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46463a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ n(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f46463a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f46463a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                r rVar = (r) aVar;
                String str = (String) obj;
                str.getClass();
                ObservableArrayList observableArrayList = rVar.f46487m;
                observableArrayList.clear();
                rVar.p.f(false);
                ObservableInt observableInt = rVar.t;
                observableInt.f(-1);
                observableInt.f(0);
                observableInt.b();
                if (StringsKt.u0(str).toString().length() >= ((Number) rVar.u.getF87262a()).intValue()) {
                    String string = StringsKt.u0(str).toString();
                    string.getClass();
                    u1 u1Var = rVar.v;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    observableArrayList.clear();
                    rVar.v = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(rVar), null, null, new DoDigitalMenuSearchViewModel$fetchSearchData$1(rVar, string, null), 3);
                }
                break;
            case 1:
                Float f2 = (Float) obj;
                f2.getClass();
                s sVar = ((m0) aVar).f46457h;
                if (sVar != null) {
                    sVar.invoke(f2);
                }
                break;
            default:
                v0 v0Var = (v0) aVar;
                ((String) obj).getClass();
                s sVar2 = v0Var.f46507g;
                if (sVar2 != null) {
                    sVar2.invoke(v0Var.f46504d);
                }
                break;
        }
        return Unit.f87273a;
    }
}
