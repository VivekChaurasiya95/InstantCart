package in.swiggy.android.imshoppinglist.fragments;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.imOverlay.multivariant.viewmodel.j;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/imshoppinglist/fragments/ShoppingListFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/imshoppinglist/viewmodels/c;", "Lin/swiggy/android/imshoppinglist/databinding/h;", "Lin/swiggy/android/composer/feature/shoppingList/data/a;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/d", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListFragment extends BaseFragment implements in.swiggy.android.composer.feature.shoppingList.data.a {
    public dagger.a A0;
    public final in.swiggy.android.commonapp.navigator.e c0;
    public final in.swiggy.android.commonapp.navigator.e p0;
    public static final /* synthetic */ k[] c1 = {new MutablePropertyReference1Impl(ShoppingListFragment.class, "listItems", "getListItems()Ljava/util/ArrayList;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, ShoppingListFragment.class, "isCameraFlow", "isCameraFlow()Z", 0)};
    public static final in.swiggy.android.commonapp.navigator.d C0 = new in.swiggy.android.commonapp.navigator.d(23);

    public ShoppingListFragment() {
        super(in.swiggy.android.imshoppinglist.e.fragment_shopping_list, q.a(in.swiggy.android.imshoppinglist.viewmodels.c.class));
        int i2 = 27;
        this.c0 = new in.swiggy.android.commonapp.navigator.e(i2);
        this.p0 = new in.swiggy.android.commonapp.navigator.e(i2);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        ComposeView composeView = (ComposeView) viewOnCreateView.findViewById(in.swiggy.android.imshoppinglist.d.composeShoppingList);
        int i2 = 0;
        if (composeView != null) {
            composeView.setViewCompositionStrategy(n2.f8101a);
            composeView.setContent(new androidx.compose.runtime.internal.f(new a(this, i2), true, -1671665242));
        }
        k[] kVarArr = c1;
        if (((Boolean) this.p0.getValue(this, kVarArr[1])).booleanValue() && ((ArrayList) this.c0.getValue(this, kVarArr[0])).isEmpty()) {
            FragmentActivity activity = getActivity();
            ShoppingListActivity shoppingListActivity = activity instanceof ShoppingListActivity ? (ShoppingListActivity) activity : null;
            if (shoppingListActivity != null) {
                Drawable drawable = shoppingListActivity.getDrawable(in.swiggy.android.imshoppinglist.c.error_hexagon);
                in.swiggy.dls.componentkit.snackbar.datamodels.b bVar = drawable != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, new j(18)) : null;
                dagger.a aVar = this.A0;
                if (aVar != null) {
                    shoppingListActivity.K0(new in.swiggy.dls.componentkit.snackbar.datamodels.g(((in.swiggy.android.mvvm.services.k) aVar.get()).getString(in.swiggy.android.imshoppinglist.f.shopping_list_error_msg), (in.swiggy.dls.componentkit.snackbar.datamodels.e) bVar, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 1500L, false, (in.swiggy.android.dls.a) null, 84));
                    return viewOnCreateView;
                }
                Intrinsics.l("resourcesService");
                throw null;
            }
        }
        return viewOnCreateView;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.imshoppinglist.viewmodels.c cVar = (in.swiggy.android.imshoppinglist.viewmodels.c) u1();
        ArrayList arrayList = (ArrayList) this.c0.getValue(this, c1[0]);
        cVar.getClass();
        cVar.f53365d.a(cVar.R3(9999, "enter-list-item", "-", p0.e(new Pair("listText", CollectionsKt.b0(arrayList, ",", null, null, null, 62)))));
    }
}
