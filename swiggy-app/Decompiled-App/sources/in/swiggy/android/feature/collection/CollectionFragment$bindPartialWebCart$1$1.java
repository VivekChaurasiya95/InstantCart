package in.swiggy.android.feature.collection;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.h2;
import androidx.core.view.k2;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionFragment$bindPartialWebCart$1$1 extends FunctionReferenceImpl implements Function0<Bundle> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Pair pair;
        CollectionFragment collectionFragment = (CollectionFragment) this.receiver;
        int i2 = CollectionFragment.w2;
        String strM5 = ((k0) collectionFragment.u1()).M5();
        dagger.a aVar = ((k0) collectionFragment.u1()).z5;
        if (aVar == null) {
            Intrinsics.l("foodCartMetadataService");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        IFoodCartMetadataService iFoodCartMetadataService = (IFoodCartMetadataService) obj;
        iFoodCartMetadataService.retainCartSource(strM5, "");
        String value = ((k0) collectionFragment.u1()).m4().getValue("android_aip_cart_web_url");
        if (value == null) {
            value = "https://payments.swiggy.com/static-html/quick-checkout-main-app-cart/?state=QUICK_CHECKOUT";
        }
        in.swiggy.android.foodcart.a aVarB = in.swiggy.android.foodcart.e.b(strM5, iFoodCartMetadataService, value);
        float f2 = collectionFragment.getResources().getDisplayMetrics().density;
        View decorView = collectionFragment.requireActivity().getWindow().getDecorView();
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        k2 k2VarA = androidx.core.view.p0.a(decorView);
        if (k2VarA != null) {
            h2 h2Var = k2VarA.f9964a;
            androidx.core.graphics.c cVarG = h2Var.g(519);
            pair = new Pair(Integer.valueOf((int) (Math.max(cVarG.b, com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128).b) / f2)), 0);
        } else {
            int i3 = (int) (((k0) collectionFragment.u1()).f3.b / f2);
            pair = new Pair(Integer.valueOf(i3 >= 0 ? i3 : 0), 0);
        }
        int iIntValue = ((Number) pair.f87263a).intValue();
        int iIntValue2 = ((Number) pair.b).intValue();
        SharedPreferences sharedPreferencesV6 = ((k0) collectionFragment.u1()).V6();
        in.swiggy.android.repositories.interfaces.b bVarG4 = ((k0) collectionFragment.u1()).g4();
        IFeatureFlags iFeatureFlagsM4 = ((k0) collectionFragment.u1()).m4();
        dagger.a aVar2 = collectionFragment.Z1;
        if (aVar2 == null) {
            Intrinsics.l("buildConfigDataProvider");
            throw null;
        }
        ((in.swiggy.android.commoninterfaces.d) aVar2.get()).getClass();
        String cartSource = iFoodCartMetadataService.getCartSource(strM5);
        String str = cartSource != null ? cartSource : "";
        FlowContext flowContextX4 = ((k0) collectionFragment.u1()).X4();
        dagger.a aVar3 = ((k0) collectionFragment.u1()).A5;
        if (aVar3 == null) {
            Intrinsics.l("cartPrefetchService");
            throw null;
        }
        in.swiggy.android.repositories.cart.interfaces.c cVar = (in.swiggy.android.repositories.cart.interfaces.c) aVar3.get();
        in.swiggy.android.repositories.cart.interfaces.f fVarN6 = ((k0) collectionFragment.u1()).N6();
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer numValueOf2 = Integer.valueOf(iIntValue2);
        k0 k0Var = (k0) collectionFragment.u1();
        List listK = (k0Var.w5 != null && k0Var.D6.isInitialized()) ? k0Var.r6().k() : EmptyList.f87280a;
        return in.swiggy.android.foodcart.h.a(sharedPreferencesV6, bVarG4, iFeatureFlagsM4, "https://payments.swiggy.com/?flow=cart", str, flowContextX4, cVar, fVarN6, aVarB, numValueOf, numValueOf2, strM5, listK, 2176);
    }
}
