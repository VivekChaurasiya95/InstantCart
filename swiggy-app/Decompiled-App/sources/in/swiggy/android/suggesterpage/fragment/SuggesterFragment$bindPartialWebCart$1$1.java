package in.swiggy.android.suggesterpage.fragment;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.core.view.x0;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.foodcart.e;
import in.swiggy.android.foodcart.h;
import in.swiggy.android.repositories.cart.interfaces.f;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SuggesterFragment$bindPartialWebCart$1$1 extends FunctionReferenceImpl implements Function0<Bundle> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        k2 k2VarA;
        androidx.core.graphics.c cVarG;
        Window window;
        SuggesterFragment suggesterFragment = (SuggesterFragment) this.receiver;
        int i2 = SuggesterFragment.c2;
        suggesterFragment.getClass();
        String scopeValue = MroCartScope.AIP.getScopeValue();
        IFoodCartMetadataService iFoodCartMetadataService = suggesterFragment.C0;
        if (iFoodCartMetadataService == null) {
            Intrinsics.l("foodCartMetadataService");
            throw null;
        }
        iFoodCartMetadataService.retainCartSource(scopeValue, "");
        IFoodCartMetadataService iFoodCartMetadataService2 = suggesterFragment.C0;
        if (iFoodCartMetadataService2 == null) {
            Intrinsics.l("foodCartMetadataService");
            throw null;
        }
        String value = ((in.swiggy.android.suggesterpage.viewmodel.d) suggesterFragment.u1()).W3().getValue("android_aip_cart_web_url");
        if (value == null) {
            value = "https://payments.swiggy.com/static-html/quick-checkout-main-app-cart/?state=QUICK_CHECKOUT";
        }
        in.swiggy.android.foodcart.a aVarB = e.b(scopeValue, iFoodCartMetadataService2, value);
        SharedPreferences sharedPreferences = ((in.swiggy.android.suggesterpage.viewmodel.d) suggesterFragment.u1()).t;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        in.swiggy.android.repositories.interfaces.b bVar = suggesterFragment.g1;
        if (bVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        IFeatureFlags iFeatureFlagsW3 = ((in.swiggy.android.suggesterpage.viewmodel.d) suggesterFragment.u1()).W3();
        if (suggesterFragment.e1 == null) {
            Intrinsics.l("buildConfigDataProvider");
            throw null;
        }
        IFoodCartMetadataService iFoodCartMetadataService3 = suggesterFragment.C0;
        if (iFoodCartMetadataService3 == null) {
            Intrinsics.l("foodCartMetadataService");
            throw null;
        }
        String cartSource = iFoodCartMetadataService3.getCartSource(scopeValue);
        String str = cartSource != null ? cartSource : "";
        in.swiggy.android.repositories.cart.interfaces.c cVar = suggesterFragment.p0;
        if (cVar == null) {
            Intrinsics.l("cartPrefetchService");
            throw null;
        }
        f fVar = suggesterFragment.A0;
        if (fVar == null) {
            Intrinsics.l("mroPrefetchService");
            throw null;
        }
        FragmentActivity activity = suggesterFragment.getActivity();
        View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
        float f2 = suggesterFragment.getResources().getDisplayMetrics().density;
        if (decorView != null) {
            WeakHashMap weakHashMap = x0.f10008a;
            k2VarA = p0.a(decorView);
        } else {
            k2VarA = null;
        }
        Integer numValueOf = Integer.valueOf((int) (((k2VarA == null || (cVarG = k2VarA.f9964a.g(519)) == null) ? 0 : cVarG.b) / f2));
        in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) suggesterFragment.u1();
        return h.a(sharedPreferences, bVar, iFeatureFlagsW3, "https://payments.swiggy.com/?flow=cart", str, null, cVar, fVar, aVarB, numValueOf, 0, scopeValue, dVar.A.isInitialized() ? dVar.U3().k() : EmptyList.f87280a, 2176);
    }
}
