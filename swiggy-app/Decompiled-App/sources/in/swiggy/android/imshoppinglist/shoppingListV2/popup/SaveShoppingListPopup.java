package in.swiggy.android.imshoppinglist.shoppingListV2.popup;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.UpdateShoppingListModel;
import in.swiggy.android.tejas.im.userPrefrence.UpdateShoppingListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, d2 = {"Lin/swiggy/android/imshoppinglist/shoppingListV2/popup/SaveShoppingListPopup;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/popup/j;", "Lin/swiggy/android/imshoppinglist/databinding/e;", "<init>", "()V", "in/swiggy/android/orderdetails/utils/b", "Lin/swiggy/android/dls/compose/superbutton/y;", "dataModel", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SaveShoppingListPopup extends BaseBottomSheetDialogFragment<j, in.swiggy.android.imshoppinglist.databinding.e> {
    public static final /* synthetic */ int a2 = 0;
    public dagger.a Z1;

    public SaveShoppingListPopup() {
        super(in.swiggy.android.imshoppinglist.e.fragment_save_shopping_list_popup, q.a(j.class));
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        ((j) E1()).f57508a = getArguments();
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList] */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ?? arrayList;
        List list;
        view.getClass();
        super.onViewCreated(view, bundle);
        j jVar = (j) E1();
        ObservableArrayList observableArrayList = jVar.r;
        Lazy lazy = jVar.f53175l;
        UpdateShoppingListModel updateShoppingListModel = (UpdateShoppingListModel) lazy.getF87262a();
        if (updateShoppingListModel == null || (list = updateShoppingListModel.b) == null) {
            arrayList = EmptyList.f87280a;
        } else {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String imageId = ((UpdateShoppingListItem) it.next()).getImageId();
                if (imageId != null) {
                    arrayList.add(imageId);
                }
            }
        }
        Iterable iterable = (Iterable) arrayList;
        ArrayList<in.swiggy.android.dls.imageloading.e> arrayList2 = new ArrayList(b0.q(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new in.swiggy.android.dls.imageloading.e((String) it2.next(), (in.swiggy.android.dls.imageloading.h) jVar.p.getF87262a(), (in.swiggy.android.dls.imageloading.g) jVar.q.getF87262a()));
        }
        ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
        for (in.swiggy.android.dls.imageloading.e eVar : arrayList2) {
            dagger.a aVar = jVar.f53167d;
            dagger.a aVar2 = jVar.f53168e;
            int i2 = in.swiggy.dls.componentkit.e.dls_ck_dimen_60dp;
            arrayList3.add(new in.swiggy.android.mxn.instamart.imageCard.b(aVar, aVar2, eVar, i2, i2, in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp));
        }
        observableArrayList.clear();
        observableArrayList.addAll(arrayList3);
        ObservableArrayList observableArrayList2 = jVar.t;
        UpdateShoppingListModel updateShoppingListModel2 = (UpdateShoppingListModel) lazy.getF87262a();
        List list2 = updateShoppingListModel2 != null ? updateShoppingListModel2.f53090c : null;
        if (list2 == null || list2.isEmpty()) {
            observableArrayList2.clear();
        } else {
            String str = (String) CollectionsKt.firstOrNull(list2);
            if (str != null) {
                jVar.s.f(str);
            }
            jVar.R3();
            List<String> list3 = list2;
            ArrayList arrayList4 = new ArrayList(b0.q(list3, 10));
            for (String str2 : list3) {
                arrayList4.add(new in.swiggy.android.mxn.instamart.shoppingList.i(str2, new in.swiggy.android.feature.home.b(27, jVar, str2)));
            }
            observableArrayList2.addAll(arrayList4);
        }
        ((in.swiggy.android.imshoppinglist.databinding.e) D1()).B.setContent(new androidx.compose.runtime.internal.f(new e(this, 0), true, -1313007992));
        ((in.swiggy.android.imshoppinglist.databinding.e) D1()).w.requestFocus();
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SaveShoppingListPopup$collectEvents$1(this, null), 3);
    }
}
