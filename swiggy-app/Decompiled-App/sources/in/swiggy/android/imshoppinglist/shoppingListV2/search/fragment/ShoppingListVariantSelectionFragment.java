package in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment;

import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableArrayList;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/imshoppinglist/shoppingListV2/search/fragment/ShoppingListVariantSelectionFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/search/fragment/e;", "Lin/swiggy/android/docombinedinventory/databinding/e;", "<init>", "()V", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListVariantSelectionFragment extends BaseBottomSheetDialogFragment<e, in.swiggy.android.docombinedinventory.databinding.e> {
    public static final /* synthetic */ int Z1 = 0;

    public ShoppingListVariantSelectionFragment() {
        super(in.swiggy.android.imshoppinglist.e.instamart_shopping_list_variant_selection_layout, q.a(e.class));
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(requireContext(), in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        IMProductWithAnalytics iMProductWithAnalytics;
        IMProductWithAnalytics iMProductWithAnalytics2;
        boolean z;
        view.getClass();
        super.onViewCreated(view, bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                iMProductWithAnalytics = (IMProductWithAnalytics) arguments.getParcelable("IM_PRODUCT", IMProductWithAnalytics.class);
                iMProductWithAnalytics2 = iMProductWithAnalytics;
            } else {
                iMProductWithAnalytics2 = null;
            }
        } else {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                iMProductWithAnalytics = (IMProductWithAnalytics) arguments2.getParcelable("IM_PRODUCT");
                iMProductWithAnalytics2 = iMProductWithAnalytics;
            } else {
                iMProductWithAnalytics2 = null;
            }
        }
        if (iMProductWithAnalytics2 != null) {
            e eVar = (e) E1();
            eVar.getClass();
            eVar.f53279j.f(iMProductWithAnalytics2.getItem().getDisplayName());
            List<Variation> variations = iMProductWithAnalytics2.getItem().getVariations();
            int i2 = 0;
            if (!(variations instanceof Collection) || !variations.isEmpty()) {
                Iterator<T> it = variations.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((Variation) it.next()).isSuperSaver()) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            ObservableArrayList observableArrayList = eVar.f53277h;
            List<Variation> variations2 = iMProductWithAnalytics2.getItem().getVariations();
            ArrayList arrayList = new ArrayList(b0.q(variations2, 10));
            for (Object obj : variations2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                Variation variation = (Variation) obj;
                k kVar = eVar.f53273d;
                in.swiggy.android.commonsui.utils.dls.a aVar = eVar.f53280k;
                in.swiggy.android.commons.utils.contextservice.c cVar = eVar.f53274e;
                dagger.a aVar2 = eVar.f53276g;
                if (aVar2 == null) {
                    Intrinsics.l("searchState");
                    throw null;
                }
                in.swiggy.android.mxn.instamart.shoppingList.search.c cVar2 = new in.swiggy.android.mxn.instamart.shoppingList.search.c(iMProductWithAnalytics2, variation, z, aVar, kVar, cVar, aVar2);
                eVar.f53275f.injectMembers(cVar2);
                arrayList.add(cVar2);
                i2 = i3;
            }
            observableArrayList.addAll(arrayList);
            eVar.f53278i.f(true);
        }
    }
}
