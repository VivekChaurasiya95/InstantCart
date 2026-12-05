package in.swiggy.android.widget.rxcards.viewmodels.item;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ItemAdaptiveChicletViewModel$favoriteInfo$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((in.swiggy.android.rx.favorite.usecase.c) ((d) this.receiver).T2.getF87262a()).b();
        return Unit.f87273a;
    }
}
