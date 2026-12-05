package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CategoryType;", "", "<init>", "(Ljava/lang/String;I)V", "CATEGORY_TYPE_INVALID", "CATEGORY_TYPE_FOOD", "CATEGORY_TYPE_DINECASH_OFFER", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum CategoryType {
    CATEGORY_TYPE_INVALID,
    CATEGORY_TYPE_FOOD,
    CATEGORY_TYPE_DINECASH_OFFER;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
