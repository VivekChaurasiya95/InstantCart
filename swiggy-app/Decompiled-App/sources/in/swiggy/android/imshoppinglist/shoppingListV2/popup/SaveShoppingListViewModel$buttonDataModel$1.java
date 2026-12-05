package in.swiggy.android.imshoppinglist.shoppingListV2.popup;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.dls.compose.superbutton.v;
import in.swiggy.android.dls.compose.superbutton.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SaveShoppingListViewModel$buttonDataModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        j jVar = (j) this.receiver;
        jVar.w.f(false);
        jVar.x.f("");
        CharSequence charSequence = (CharSequence) jVar.s.b;
        if (charSequence != null && !StringsKt.T(charSequence)) {
            q0 q0Var = jVar.u;
            do {
                value = q0Var.getValue();
            } while (!q0Var.j(value, y.a((y) value, null, in.swiggy.android.dls.compose.superbutton.d.f44487a, v.f44518a, null, null, 4071)));
            n.w(ViewModelKt.getViewModelScope(jVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new SaveShoppingListViewModel$onSubmit$$inlined$ioScope$1(null, jVar), 2);
        }
        return Unit.f87273a;
    }
}
