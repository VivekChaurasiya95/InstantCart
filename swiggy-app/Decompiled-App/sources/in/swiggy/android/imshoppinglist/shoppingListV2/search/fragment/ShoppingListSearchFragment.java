package in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.data.f;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/imshoppinglist/shoppingListV2/search/fragment/ShoppingListSearchFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/search/fragment/ShoppingListSearchFragmentViewModel;", "Lin/swiggy/android/docombinedinventory/databinding/e;", "<init>", "()V", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListSearchFragment extends BaseFragment {
    public ShoppingListSearchFragment() {
        super(in.swiggy.android.imshoppinglist.e.fragment_shopping_list_search, q.a(ShoppingListSearchFragmentViewModel.class));
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((ShoppingListSearchFragmentViewModel) u1()).onCleared();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        e0 e0Var;
        view.getClass();
        super.onViewCreated(view, bundle);
        ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = (ShoppingListSearchFragmentViewModel) u1();
        Bundle arguments = getArguments();
        shoppingListSearchFragmentViewModel.f57508a = arguments;
        Object obj = arguments != null ? arguments.get("shopping_list_search_fragment_name") : null;
        ShoppingListSearchFragmentName shoppingListSearchFragmentName = obj instanceof ShoppingListSearchFragmentName ? (ShoppingListSearchFragmentName) obj : null;
        if (shoppingListSearchFragmentName == null) {
            shoppingListSearchFragmentName = ShoppingListSearchFragmentName.NONE;
        }
        shoppingListSearchFragmentViewModel.s = shoppingListSearchFragmentName;
        shoppingListSearchFragmentViewModel.t = arguments != null ? arguments.getString("shopping_list_search_query") : null;
        ShoppingListSearchFragmentName shoppingListSearchFragmentName2 = shoppingListSearchFragmentViewModel.s;
        if (shoppingListSearchFragmentName2 == ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_SEARCH_RESULT) {
            n.w(ViewModelKt.getViewModelScope(shoppingListSearchFragmentViewModel), null, null, new ShoppingListSearchFragmentViewModel$initResultsDataCollectors$1(shoppingListSearchFragmentViewModel, null), 3);
            n.w(ViewModelKt.getViewModelScope(shoppingListSearchFragmentViewModel), null, null, new ShoppingListSearchFragmentViewModel$initResultsDataCollectors$2(shoppingListSearchFragmentViewModel, null), 3);
            return;
        }
        int i2 = c.f53271a[shoppingListSearchFragmentName2.ordinal()];
        if (i2 == 1) {
            e0Var = ((f) shoppingListSearchFragmentViewModel.S3().get()).f53241c;
        } else if (i2 != 2) {
            return;
        } else {
            e0Var = ((f) shoppingListSearchFragmentViewModel.S3().get()).f53243e;
        }
        n.w(ViewModelKt.getViewModelScope(shoppingListSearchFragmentViewModel), null, null, new ShoppingListSearchFragmentViewModel$initOtherDataCollectors$1(e0Var, shoppingListSearchFragmentViewModel, null), 3);
    }
}
