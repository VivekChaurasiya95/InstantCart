package in.swiggy.android.apputils.configurablerating;

import in.swiggy.android.accounts.components.ui.header.c;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f30311a;
    public final Lazy b;

    public b(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f30311a = iFeatureFlags;
        this.b = LazyKt.lazy(new c(this, 5));
    }

    public final RatingAssetBracket a(String str) {
        if (str == null || str.equals("--")) {
            return RatingAssetBracket.GREY;
        }
        if (str.equals("NEW")) {
            return RatingAssetBracket.NEW;
        }
        Map map = (Map) this.b.getF87262a();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (str.compareTo((String) entry.getKey()) >= 0) {
                    return RatingAssetBracket.valueOf((String) entry.getValue());
                }
            }
        }
        return RatingAssetBracket.EXPERIMENT_OFF;
    }
}
