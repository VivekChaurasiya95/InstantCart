package in.swiggy.android.dochatbot.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.ViewModelKt;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ChatBotScreenFragmentViewModel$onCuratingAnimationComplete$1$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objPrevious;
        x xVar = (x) this.receiver;
        ObservableArrayList observableArrayListV3 = xVar.V3();
        ListIterator<T> listIterator = observableArrayListV3.listIterator(observableArrayListV3.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!(((in.swiggy.android.mvvm.base.a) objPrevious) instanceof j));
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) objPrevious;
        if (aVar != null) {
            j jVar = (j) aVar;
            jVar.f45656e = false;
            jVar.q.f(-2);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(xVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new ChatBotScreenFragmentViewModel$renderRemainingItems$$inlined$uiScope$1(xVar, null), 2);
        return Unit.f87273a;
    }
}
