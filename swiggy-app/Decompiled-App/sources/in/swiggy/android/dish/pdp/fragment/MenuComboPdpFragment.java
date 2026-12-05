package in.swiggy.android.dish.pdp.fragment;

import android.os.Bundle;
import android.view.View;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.dish.databinding.j;
import in.swiggy.android.dish.h;
import in.swiggy.android.dish.pdp.viewmodels.a;
import in.swiggy.android.menucommons.ui.MenuNavEntryBottomSheetDialogFragment;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/dish/pdp/fragment/MenuComboPdpFragment;", "Lin/swiggy/android/menucommons/ui/MenuNavEntryBottomSheetDialogFragment;", "Lin/swiggy/android/dish/pdp/viewmodels/a;", "Lin/swiggy/android/dish/databinding/j;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", "dish"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuComboPdpFragment extends MenuNavEntryBottomSheetDialogFragment<a, j> {
    public static final e a2;
    public static final /* synthetic */ k[] b2;
    public final in.swiggy.android.commonapp.navigator.a Z1;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(MenuComboPdpFragment.class, "bundle", "getBundle()Landroid/os/Bundle;", 0);
        q.f87457a.getClass();
        b2 = new k[]{mutablePropertyReference1Impl};
        a2 = new e(7);
    }

    public MenuComboPdpFragment() {
        super(h.combo_pdp_fragment_layout, q.a(a.class));
        this.Z1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        ((a) E1()).S3().b().observe(this, new m(new in.swiggy.android.dinersone.ui.scenes.a(this, 18)));
        super.onViewCreated(view, bundle);
        if (this.P) {
            ((j) D1()).F.setVisibility(8);
            ((j) D1()).w.setVisibility(4);
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final boolean y1() {
        List<ListingMenuItem> items;
        ListingMenuItem listingMenuItem;
        MenuItem menuItem;
        Bundle bundle = (Bundle) this.Z1.getValue(this, b2[0]);
        Serializable serializable = bundle != null ? bundle.getSerializable("combo_item_data") : null;
        MenuComboItem menuComboItem = serializable instanceof MenuComboItem ? (MenuComboItem) serializable : null;
        return (menuComboItem == null || (items = menuComboItem.getItems()) == null || (listingMenuItem = (ListingMenuItem) CollectionsKt.firstOrNull(items)) == null || (menuItem = listingMenuItem.getMenuItem()) == null || !menuItem.A()) ? false : true;
    }
}
