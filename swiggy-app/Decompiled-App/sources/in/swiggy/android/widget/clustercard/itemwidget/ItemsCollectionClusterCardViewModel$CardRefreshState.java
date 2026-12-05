package in.swiggy.android.widget.clustercard.itemwidget;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"in/swiggy/android/widget/clustercard/itemwidget/ItemsCollectionClusterCardViewModel$CardRefreshState", "", "Lin/swiggy/android/widget/clustercard/itemwidget/ItemsCollectionClusterCardViewModel$CardRefreshState;", "<init>", "(Ljava/lang/String;I)V", "IDLE", "STAGGERING", "READY", "FETCHING", "ERROR", "LAST_DEAL", "widget-cluster-card"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ItemsCollectionClusterCardViewModel$CardRefreshState {
    IDLE,
    STAGGERING,
    READY,
    FETCHING,
    ERROR,
    LAST_DEAL;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
