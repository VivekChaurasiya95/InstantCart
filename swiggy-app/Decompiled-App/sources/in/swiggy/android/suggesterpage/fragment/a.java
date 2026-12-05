package in.swiggy.android.suggesterpage.fragment;

import android.view.View;
import androidx.compose.runtime.w2;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dishkit.u;
import in.swiggy.android.dishkit.w;
import in.swiggy.android.foodcart.partialcart.j;
import in.swiggy.android.partialcart.p;
import in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64677a;
    public final /* synthetic */ SuggesterFragment b;

    public /* synthetic */ a(SuggesterFragment suggesterFragment, int i2) {
        this.f64677a = i2;
        this.b = suggesterFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f64677a;
        in.swiggy.android.composer.feature.restaurantclosing.b bVar = null;
        SuggesterFragment suggesterFragment = this.b;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) obj;
                int i3 = SuggesterFragment.c2;
                function0.getClass();
                SuggesterFragment suggesterFragment2 = this.b;
                View view = ((in.swiggy.android.suggesterpage.databinding.b) suggesterFragment2.t1()).x;
                view.getClass();
                View view2 = ((in.swiggy.android.suggesterpage.databinding.b) suggesterFragment2.t1()).y;
                FragmentManager childFragmentManager = suggesterFragment2.getChildFragmentManager();
                childFragmentManager.getClass();
                in.swiggy.android.navigation.a aVar = suggesterFragment2.c0;
                if (aVar == null) {
                    Intrinsics.l("navigation");
                    throw null;
                }
                SuggesterFragment$bindPartialWebCart$1$1 suggesterFragment$bindPartialWebCart$1$1 = new SuggesterFragment$bindPartialWebCart$1$1(0, suggesterFragment2, SuggesterFragment.class, "buildPartialCartBundle", "buildPartialCartBundle()Landroid/os/Bundle;", 0);
                boolean zX3 = ((in.swiggy.android.suggesterpage.viewmodel.d) suggesterFragment2.u1()).X3();
                ICartPageLifecycleObserver iCartPageLifecycleObserver = suggesterFragment2.c1;
                if (iCartPageLifecycleObserver != null) {
                    return new j(view, view2, childFragmentManager, aVar, suggesterFragment$bindPartialWebCart$1$1, function0, zX3, null, iCartPageLifecycleObserver, null, 640);
                }
                Intrinsics.l("cartPageLifecycleObserver");
                throw null;
            case 1:
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                int i4 = SuggesterFragment.c2;
                listingCardEntity.getClass();
                if (listingCardEntity instanceof MenuComboEntity) {
                    in.swiggy.android.dodineoutwidgets.di.a.M(e.n(MenuComboPdpFragment.a2, ((MenuComboEntity) listingCardEntity).getData(), null, 6), suggesterFragment.getChildFragmentManager(), "MenuComboPdpFragment", false);
                }
                return Unit.f87273a;
            case 2:
                w wVar = (w) obj;
                int i5 = SuggesterFragment.c2;
                wVar.getClass();
                if (wVar instanceof u) {
                    suggesterFragment.Z1.invoke(((u) wVar).f43897a);
                }
                return Unit.f87273a;
            default:
                p pVar = (p) obj;
                if (pVar != null) {
                    int i6 = SuggesterFragment.c2;
                    String string = pVar.f61698a;
                    if (string == null) {
                        string = suggesterFragment.getString(in.swiggy.android.suggesterpage.d.aip_restaurant_closing_default_message);
                        string.getClass();
                    }
                    bVar = new in.swiggy.android.composer.feature.restaurantclosing.b(string, pVar.b);
                }
                ((w2) suggesterFragment.W1).setValue(bVar);
                return Unit.f87273a;
        }
    }
}
