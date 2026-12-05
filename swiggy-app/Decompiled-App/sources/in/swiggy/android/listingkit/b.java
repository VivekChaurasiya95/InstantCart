package in.swiggy.android.listingkit;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.analytics.g;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.List;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f55427m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(List list, String str, in.swiggy.android.commonsui.lifecycle.a aVar, boolean z) {
        super(list, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, false, BusinessLine.Instamart, aVar, z);
        list.getClass();
        str.getClass();
        this.f55427m = str;
    }

    @Override // in.swiggy.android.listingkit.f
    public final boolean d() {
        return z.c("store-menu-instamart").contains(this.f55427m) && j.O(null, j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    @Override // in.swiggy.android.listingkit.f
    public final g e() {
        return e.C("{\"hPerc\":100,\"vPerc\":100}", d());
    }
}
