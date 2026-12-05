package in.swiggy.android.suggesterpage.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.partialcart.m;
import in.swiggy.android.searchcommons.o;
import in.swiggy.android.searchsuggestion.g0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SuggesterFragmentViewModel$onSearchQueryChanged$1 extends FunctionReferenceImpl implements Function1<o, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        d dVar = (d) this.receiver;
        dVar.getClass();
        ObservableArrayList observableArrayList = dVar.D;
        observableArrayList.clear();
        List list = oVar.f63500a;
        observableArrayList.addAll(list);
        ObservableBoolean observableBoolean = dVar.E;
        observableBoolean.f(true);
        observableBoolean.b();
        ObservableInt observableInt = dVar.F;
        int i2 = oVar.b;
        if (i2 >= list.size()) {
            i2 = 0;
        }
        observableInt.f(i2);
        observableInt.b();
        if (!dVar.B && dVar.X3()) {
            dVar.B = true;
            m.l(dVar.U3(), 2);
        }
        in.swiggy.android.searchpagecommons.o oVar2 = dVar.L;
        c cVar = dVar.I;
        if (cVar != null) {
            String str = cVar.f64692a;
            g0 g0Var = dVar.M;
            if (g0Var == null || !g0Var.U) {
                dVar.I = null;
                oVar2.A();
                if (Intrinsics.e(oVar2.l(), str)) {
                    dVar.Y3(str, cVar.b);
                }
            }
        }
        return Unit.f87273a;
    }
}
