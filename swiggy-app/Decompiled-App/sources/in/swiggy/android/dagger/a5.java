package in.swiggy.android.dagger;

import in.swiggy.android.activities.RequestAddressActivity;
import in.swiggy.android.activities.SearchActivity;
import in.swiggy.android.activities.SearchLocationActivityV3;
import in.swiggy.android.activities.SettingsActivity;
import in.swiggy.android.activities.SettingsUpdateActivity;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.discovery.reorder.SearchOnReorderActivity;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.android.feature.themedrop.ThemeDropPopupDialog;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.ShoppingListV2Activity;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.ShoppingListSearchActivity;
import in.swiggy.android.nux.activities.SignUpActivityV2;
import in.swiggy.android.reels.activity.ReelsActivity;
import in.swiggy.android.referral.ReferralActivity;
import in.swiggy.android.referral.ReferralSearchActivity;
import in.swiggy.android.referral.xml.ReferralXMLActivity;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.track.activities.TrackOrderActivity;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final class a5 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39321a;
    public final w1 b;

    public /* synthetic */ a5(w1 w1Var, int i2) {
        this.f39321a = i2;
        this.b = w1Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39321a;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                RatingSampleHalfCardFragment ratingSampleHalfCardFragment = (RatingSampleHalfCardFragment) obj;
                ratingSampleHalfCardFragment.getClass();
                return new b5(w1Var, ratingSampleHalfCardFragment);
            case 1:
                ReelsActivity reelsActivity = (ReelsActivity) obj;
                reelsActivity.getClass();
                return new n(w1Var, reelsActivity);
            case 2:
                ((ReferralActivity) obj).getClass();
                return new q(w1Var, new in.swiggy.android.mxn_common.helpers.b(2));
            case 3:
                ((ReferralSearchActivity) obj).getClass();
                return new a0(w1Var, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(3));
            case 4:
                ((ReferralXMLActivity) obj).getClass();
                return new c5(w1Var);
            case 5:
                ((RequestAddressActivity) obj).getClass();
                return new k4(w1Var, 16);
            case 6:
                ((ScratchCardsActivity) obj).getClass();
                return new w0(w1Var);
            case 7:
                SearchActivity searchActivity = (SearchActivity) obj;
                searchActivity.getClass();
                return new y0(w1Var, new com.moengage.core.internal.repository.e(), searchActivity);
            case 8:
                ((SearchLocationActivityV3) obj).getClass();
                return new l2(w1Var);
            case 9:
                SearchOnReorderActivity searchOnReorderActivity = (SearchOnReorderActivity) obj;
                searchOnReorderActivity.getClass();
                return new x5(w1Var, searchOnReorderActivity);
            case 10:
                ((SeoDeeplinkCoordinatorActivity) obj).getClass();
                return new y(w1Var, 9);
            case 11:
                ((SettingsActivity) obj).getClass();
                return new j5(w1Var);
            case 12:
                ((SettingsUpdateActivity) obj).getClass();
                return new y(w1Var, 10);
            case 13:
                ShoppingListActivity shoppingListActivity = (ShoppingListActivity) obj;
                shoppingListActivity.getClass();
                return new c2(w1Var, shoppingListActivity);
            case 14:
                ShoppingListSearchActivity shoppingListSearchActivity = (ShoppingListSearchActivity) obj;
                shoppingListSearchActivity.getClass();
                return new p4(w1Var, shoppingListSearchActivity);
            case 15:
                ShoppingListV2Activity shoppingListV2Activity = (ShoppingListV2Activity) obj;
                shoppingListV2Activity.getClass();
                return new c2(w1Var, shoppingListV2Activity);
            case 16:
                ((SignUpActivityV2) obj).getClass();
                return new a0(w1Var, 28);
            case 17:
                SuggesterActivity suggesterActivity = (SuggesterActivity) obj;
                suggesterActivity.getClass();
                return new c6(w1Var, new com.moengage.core.internal.repository.e(), suggesterActivity);
            case 18:
                ((SystemCheckActivity) obj).getClass();
                return new m5(w1Var);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((ThemeDropPopupDialog) obj).getClass();
                return new y(w1Var, 11);
            case 20:
                TrackOrderActivity trackOrderActivity = (TrackOrderActivity) obj;
                trackOrderActivity.getClass();
                return new g6(w1Var, new com.moengage.core.internal.repository.e(), trackOrderActivity);
            case 21:
                UserPhoneNumberConsentActivity userPhoneNumberConsentActivity = (UserPhoneNumberConsentActivity) obj;
                userPhoneNumberConsentActivity.getClass();
                return new q(w1Var, userPhoneNumberConsentActivity);
            case 22:
                ViewCartLynxActivity viewCartLynxActivity = (ViewCartLynxActivity) obj;
                viewCartLynxActivity.getClass();
                return new l6(w1Var, viewCartLynxActivity);
            default:
                ((WebviewActivity) obj).getClass();
                return new y(w1Var, 12);
        }
    }
}
