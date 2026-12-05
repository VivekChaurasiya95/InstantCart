package in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.imshoppinglist.databinding.m;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lin/swiggy/android/imshoppinglist/shoppingListV2/listing/fragment/ShoppingListV2HalfCard;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/listing/fragment/ShoppingListV2FragmentViewModel;", "Lin/swiggy/android/imshoppinglist/databinding/m;", "<init>", "()V", "Lin/swiggy/android/dls/compose/superbutton/y;", "dataModel", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListV2HalfCard extends BaseBottomSheetDialogFragment<ShoppingListV2FragmentViewModel, m> {
    public static final /* synthetic */ int a2 = 0;
    public dagger.a Z1;

    public ShoppingListV2HalfCard() {
        super(in.swiggy.android.imshoppinglist.e.layout_shopping_list_fragment_v2_half_card, q.a(ShoppingListV2FragmentViewModel.class));
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        ((ShoppingListV2FragmentViewModel) E1()).f57508a = getArguments();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((ShoppingListV2FragmentViewModel) E1()).T3();
        int i2 = 0;
        this.Y = false;
        this.X = false;
        dagger.a aVar = this.Z1;
        if (aVar == null) {
            Intrinsics.l("listingService");
            throw null;
        }
        ((in.swiggy.android.imshoppinglist.shoppingListV2.listing.service.b) ((in.swiggy.android.imshoppinglist.shoppingListV2.listing.service.a) aVar.get())).e(((ShoppingListV2FragmentViewModel) E1()).X);
        try {
            k kVar = Result.b;
            ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = (ShoppingListV2FragmentViewModel) E1();
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = ((m) D1()).z;
            swiggyCommonRecyclerView.getClass();
            shoppingListV2FragmentViewModel.W3(swiggyCommonRecyclerView);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            new Result.Failure(th);
        }
        ((m) D1()).w.setContent(new androidx.compose.runtime.internal.f(new f(this, i2), true, -1167487896));
    }
}
