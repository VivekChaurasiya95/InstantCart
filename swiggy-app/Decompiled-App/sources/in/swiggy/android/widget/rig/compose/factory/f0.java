package in.swiggy.android.widget.rig.compose.factory;

import android.content.SharedPreferences;
import androidx.compose.foundation.lazy.layout.r1;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f77491a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.apputils.configurablerating.b f77492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f77493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f77494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f77495f;

    public f0(in.swiggy.android.mvvm.services.k kVar, SharedPreferences sharedPreferences, in.swiggy.android.apputils.configurablerating.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar) {
        kVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        iVar.getClass();
        jVar.getClass();
        this.f77491a = kVar;
        this.b = sharedPreferences;
        this.f77492c = bVar;
        this.f77493d = iFeatureFlags;
        this.f77494e = iVar;
        this.f77495f = jVar;
    }

    public static in.swiggy.android.widget.rig.compose.kit.e a(f0 f0Var, String str, String str2, boolean z, Integer num, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, boolean z2, int i2) {
        return new in.swiggy.android.widget.rig.compose.kit.e(str, new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(f0Var.f77495f, (i2 & 4) != 0 ? false : z, null, null, false, (i2 & 32) != 0, 494), new r1(f0Var, (i2 & 64) != 0 ? true : z2, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? BucketKey$BucketKeyValue.AGGRESSIVE : bucketKey$BucketKeyValue)), str2);
    }

    public static AggregatedDiscountInfoV3 c(Restaurant restaurant) {
        List discountInfosList;
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
        Object obj = null;
        if (aggregatedDiscountInfoV4 == null || (discountInfosList = aggregatedDiscountInfoV4.getDiscountInfosList()) == null) {
            return null;
        }
        for (Object obj2 : discountInfosList) {
            if (((AggregatedDiscountInfoV3) obj2).getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO) {
                obj = obj2;
                break;
            }
        }
        return (AggregatedDiscountInfoV3) obj;
    }

    public static AggregatedDiscountInfoV3 d(Restaurant restaurant) {
        List discountInfosList;
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
        Object obj = null;
        if (aggregatedDiscountInfoV4 == null || (discountInfosList = aggregatedDiscountInfoV4.getDiscountInfosList()) == null) {
            return null;
        }
        for (Object obj2 : discountInfosList) {
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) obj2;
            if (aggregatedDiscountInfoV3.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO && aggregatedDiscountInfoV3.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREEBIE && aggregatedDiscountInfoV3.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT && aggregatedDiscountInfoV3.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREE_DELIVERY) {
                obj = obj2;
                break;
            }
        }
        return (AggregatedDiscountInfoV3) obj;
    }

    public final in.swiggy.android.widget.rig.compose.kit.q0 b(String str, String str2, in.swiggy.android.widget.rig.compose.kit.o0 o0Var, boolean z) {
        return new in.swiggy.android.widget.rig.compose.kit.q0(str, a(this, str2, o0Var != null ? o0Var.b : null, z, Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_placeholder_vertical_listing), BucketKey$BucketKeyValue.MODERATE_HIGH, false, 32), o0Var);
    }
}
