package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/primaryfilter/FacetSelectionBehaviour;", "", "<init>", "(Ljava/lang/String;I)V", "FACET_SELECTION_BEHAVIOUR_INVALID", "FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum FacetSelectionBehaviour {
    FACET_SELECTION_BEHAVIOUR_INVALID,
    FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
