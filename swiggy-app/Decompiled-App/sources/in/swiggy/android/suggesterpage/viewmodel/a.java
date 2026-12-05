package in.swiggy.android.suggesterpage.viewmodel;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.partialcart.m;
import in.swiggy.android.repositories.cart.interfaces.f;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64690a;
    public final /* synthetic */ d b;

    public /* synthetic */ a(d dVar, int i2) {
        this.f64690a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zX3;
        int i2 = this.f64690a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                SharedPreferences sharedPreferences = dVar.t;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                IFeatureFlags iFeatureFlagsW3 = dVar.W3();
                d0 viewModelScope = ViewModelKt.getViewModelScope(dVar);
                a aVar = new a(dVar, 4);
                a aVar2 = new a(dVar, 5);
                ICartServiceProvider iCartServiceProvider = dVar.q;
                if (iCartServiceProvider == null) {
                    Intrinsics.l("scopedCartServiceProvider");
                    throw null;
                }
                IMroCartService iMroCartService = dVar.r;
                if (iMroCartService == null) {
                    Intrinsics.l("mroCartService");
                    throw null;
                }
                f fVar = dVar.s;
                if (fVar != null) {
                    return new m(sharedPreferences, iFeatureFlagsW3, viewModelScope, aVar, aVar2, iCartServiceProvider, iMroCartService, fVar, new a(dVar, 6), dVar.z, new b(dVar, 0));
                }
                Intrinsics.l("mroPrefetchService");
                throw null;
            case 1:
                return dVar.W3();
            case 2:
                zX3 = dVar.x;
                break;
            case 3:
                String value = dVar.W3().getValue("search_query_length");
                if (value == null) {
                    value = APIConstants.AUTH_OUTSIDE_PAYU;
                }
                Integer intOrNull = StringsKt.toIntOrNull(value);
                return Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 2);
            case 4:
                zX3 = dVar.X3();
                break;
            case 5:
                zX3 = dVar.y;
                break;
            default:
                MroCartScope.Companion companion = MroCartScope.INSTANCE;
                Bundle bundle = dVar.f57508a;
                return companion.normalizeScopeValue(bundle != null ? bundle.getString("extra_mro_cart_scope") : null);
        }
        return Boolean.valueOf(zX3);
    }
}
