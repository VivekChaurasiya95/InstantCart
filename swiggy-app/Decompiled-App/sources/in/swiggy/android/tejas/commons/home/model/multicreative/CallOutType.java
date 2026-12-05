package in.swiggy.android.tejas.commons.home.model.multicreative;

import in.swiggy.android.tejas.feature.search.api.e;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/home/model/multicreative/CallOutType;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "CALLOUT_TYPE_INVALID", "CALLOUT_TYPE_DISH", "CALLOUT_TYPE_OUTLET", "CALLOUT_TYPE_RESTAURANT", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum CallOutType {
    CALLOUT_TYPE_INVALID("INVALID"),
    CALLOUT_TYPE_DISH(e.DISH_TAB_ID),
    CALLOUT_TYPE_OUTLET("OUTLET"),
    CALLOUT_TYPE_RESTAURANT(e.RESTAURANT_TAB_ID);

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    private final String type;

    CallOutType(String str) {
        this.type = str;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
