package in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.fragments.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ShoppingListSearchFragmentViewModel$paginationDelegate$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = (ShoppingListSearchFragmentViewModel) this.receiver;
        ObservableArrayList observableArrayList = shoppingListSearchFragmentViewModel.f53262m;
        if (shoppingListSearchFragmentViewModel.s == ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_SEARCH_RESULT) {
            observableArrayList.removeIf(new a(1, new j(21)));
            observableArrayList.removeIf(new a(0, new j(22)));
            shoppingListSearchFragmentViewModel.T3();
        }
        return Unit.f87273a;
    }
}
