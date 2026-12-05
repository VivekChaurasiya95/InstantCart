package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.widget.compose.kit.c2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchResultItemSlotFactoryImpl$getItemSlots$1$ownedSlot$1 extends FunctionReferenceImpl implements Function1<c2, Unit> {
    public SearchResultItemSlotFactoryImpl$getItemSlots$1$ownedSlot$1(in.swiggy.android.widget.compose.kit.h0 h0Var) {
        super(1, h0Var, in.swiggy.android.widget.compose.kit.h0.class, "updateUiItem", "updateUiItem(Lin/swiggy/android/widget/compose/kit/UiItem;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        c2 c2Var = (c2) obj;
        c2Var.getClass();
        ((in.swiggy.android.widget.compose.kit.h0) this.receiver).f(c2Var);
        return Unit.f87273a;
    }
}
