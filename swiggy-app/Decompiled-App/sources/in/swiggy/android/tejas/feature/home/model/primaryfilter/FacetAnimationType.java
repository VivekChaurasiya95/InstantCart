package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/primaryfilter/FacetAnimationType;", "", "<init>", "(Ljava/lang/String;I)V", "ANIMATION_TYPE_INVALID", "ANIMATION_TYPE_HIDE_SHIMMER", "ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION", "ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum FacetAnimationType {
    ANIMATION_TYPE_INVALID,
    ANIMATION_TYPE_HIDE_SHIMMER,
    ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION,
    ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
