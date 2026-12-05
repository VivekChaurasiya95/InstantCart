package in.swiggy.android.tejas.feature.listing.navigation.model;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/navigation/model/NavigationViewType;", "", "<init>", "(Ljava/lang/String;I)V", "NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS", "NAVIGATION_VIEW_TYPE_VERTICAL_TABS", "NAVIGATION_VIEW_TYPE_INVALID_TABS", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum NavigationViewType {
    NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS,
    NAVIGATION_VIEW_TYPE_VERTICAL_TABS,
    NAVIGATION_VIEW_TYPE_INVALID_TABS;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
