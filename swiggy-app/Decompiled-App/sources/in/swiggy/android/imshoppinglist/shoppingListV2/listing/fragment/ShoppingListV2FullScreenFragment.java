package in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.imshoppinglist.databinding.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lin/swiggy/android/imshoppinglist/shoppingListV2/listing/fragment/ShoppingListV2FullScreenFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/listing/fragment/ShoppingListV2FragmentViewModel;", "Lin/swiggy/android/imshoppinglist/databinding/l;", "<init>", "()V", "Lin/swiggy/android/dls/compose/superbutton/y;", "dataModel", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListV2FullScreenFragment extends BaseFragment {
    public static final /* synthetic */ int p0 = 0;
    public dagger.a c0;

    public ShoppingListV2FullScreenFragment() {
        super(in.swiggy.android.imshoppinglist.e.layout_shopping_list_fragment_v2, q.a(ShoppingListV2FragmentViewModel.class));
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        ((ShoppingListV2FragmentViewModel) u1()).f57508a = getArguments();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((ShoppingListV2FragmentViewModel) u1()).T3();
        ((l) t1()).w.setContent(new androidx.compose.runtime.internal.f(new e(this, 0), true, 735611461));
        dagger.a aVar = this.c0;
        if (aVar == null) {
            Intrinsics.l("listingService");
            throw null;
        }
        ((in.swiggy.android.imshoppinglist.shoppingListV2.listing.service.b) ((in.swiggy.android.imshoppinglist.shoppingListV2.listing.service.a) aVar.get())).e(((ShoppingListV2FragmentViewModel) u1()).X);
    }
}
