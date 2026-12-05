package in.swiggy.android.gridsectionfactory.prefetch;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/gridsectionfactory/prefetch/PreFetchMapKey;", "", "<init>", "(Ljava/lang/String;I)V", "FOOD_PARENT", "FOOD_SCROLL", "SEARCH_PARENT", "SEARCH_SCROLL", "SEARCH_SUGGESTION", "COLLECTION_PARENT", "COLLECTION_CHILD_PARENT", "IRCTC_LAUNCH", "BOLT_COLLECTION_PARENT", "DINEOUT_LAUNCH", "DINEOUT_SCROLL", "IM_SEARCH_PARENT", "IM_SEARCH_SCROLL", "IM_HOME_LAUNCH", "IM_MXN_LAUNCH", "IM_MXN_SCROLL", "IM_COLLECTION_LAUNCH", "IM_COLLECTION_SCROLL", "IM_SPLIT_LAUNCH", "IM_SPLIT_SCROLL", "MENU_PARENT", "MENU_SCROLL", "IM_PDP", "grid-section-factory-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum PreFetchMapKey {
    FOOD_PARENT,
    FOOD_SCROLL,
    SEARCH_PARENT,
    SEARCH_SCROLL,
    SEARCH_SUGGESTION,
    COLLECTION_PARENT,
    COLLECTION_CHILD_PARENT,
    IRCTC_LAUNCH,
    BOLT_COLLECTION_PARENT,
    DINEOUT_LAUNCH,
    DINEOUT_SCROLL,
    IM_SEARCH_PARENT,
    IM_SEARCH_SCROLL,
    IM_HOME_LAUNCH,
    IM_MXN_LAUNCH,
    IM_MXN_SCROLL,
    IM_COLLECTION_LAUNCH,
    IM_COLLECTION_SCROLL,
    IM_SPLIT_LAUNCH,
    IM_SPLIT_SCROLL,
    MENU_PARENT,
    MENU_SCROLL,
    IM_PDP;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
