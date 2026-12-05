package in.swiggy.android.nux.loginsignup.giftreveal.viewmodel;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GiftIntrigueFragmentViewModel$baseInit$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        b bVar = (b) this.receiver;
        bVar.r.f(8);
        n.w(ViewModelKt.getViewModelScope(bVar), null, null, new GiftIntrigueFragmentViewModel$fetchGiftIntrigueApi$1(bVar, bVar.t, bVar.s, null), 3);
        return Unit.f87273a;
    }
}
