package in.swiggy.android.tejas.commons.feature.fyibanner.model;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/fyibanner/model/FYIBannerTypes;", "", "<init>", "(Ljava/lang/String;I)V", "FYI_BANNER_TYPE_INVALID", "FYI_BANNER_TYPE_OFFER_BUNDLE", "FYI_BANNER_TYPE_SWIGGY_LITE", "FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP", "FYI_BANNER_TYPE_CHURN_MANAGEMENT", "FYI_BANNER_TYPE_ORDER_TRACKING", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum FYIBannerTypes {
    FYI_BANNER_TYPE_INVALID,
    FYI_BANNER_TYPE_OFFER_BUNDLE,
    FYI_BANNER_TYPE_SWIGGY_LITE,
    FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP,
    FYI_BANNER_TYPE_CHURN_MANAGEMENT,
    FYI_BANNER_TYPE_ORDER_TRACKING;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
