package in.swiggy.android.dagger;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.compose.screen.host.lc;
import in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment;
import in.swiggy.android.feature.offerPopup.OfferPopup;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;

/* JADX INFO: loaded from: classes4.dex */
public final class q8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.u1 f40204a;
    public final /* synthetic */ AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j9 f40205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.feature.menuv2.viewmodel.i f40206d;

    public q8(AppCompatActivity appCompatActivity, j9 j9Var, in.swiggy.android.feature.menuv2.viewmodel.i iVar) {
        this.b = appCompatActivity;
        this.f40205c = j9Var;
        this.f40206d = iVar;
    }

    public final void a(String str, lc lcVar) {
        str.getClass();
        AppCompatActivity appCompatActivity = this.b;
        if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity) && appCompatActivity.getSupportFragmentManager().findFragmentByTag("OfferInfoPopupFragment") == null) {
            kotlinx.coroutines.u1 u1Var = this.f40204a;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.f40204a = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1(this.f40206d, lcVar, null), 3);
            OfferPopup offerPopup = new OfferPopup(new PopupInfo(appCompatActivity.getString(in.swiggy.android.menupage.k.deals_expired_msg), null, null, new CTA(null, null, CTAData.TYPE_REFRESH_MENU_AND_RESET_OFFER_EXPIRY, null, null, null, null, null, null, null, null, null, 4091, null), 6, null), "menu", str);
            OfferInfoPopupFragment offerInfoPopupFragment = new OfferInfoPopupFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("offer_popup_data", offerPopup);
            offerInfoPopupFragment.setArguments(bundle);
            offerInfoPopupFragment.N = this.f40205c;
            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.M(offerInfoPopupFragment, supportFragmentManager, "OfferInfoPopupFragment", true);
        }
    }
}
