package in.swiggy.android.tejas.oldapi.models.superplans;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\"\u0010\u001c\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/superplans/g;", "", "<init>", "()V", "Lin/swiggy/android/tejas/oldapi/models/superplans/b;", "ctaData", "Lin/swiggy/android/tejas/oldapi/models/superplans/b;", "getCtaData", "()Lin/swiggy/android/tejas/oldapi/models/superplans/b;", "", "Lin/swiggy/android/tejas/oldapi/models/superplans/c;", "planElementData", "Ljava/util/List;", "getPlanElementData", "()Ljava/util/List;", "", "icon", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "iconText", "getIconText", EntityTileTextContainer.TITLE, "getTitle", "userStatus", "getUserStatus", "savingsType", "getSavingsType", "savingsTitle", "getSavingsTitle", "setSavingsTitle", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class g {

    @SerializedName("cta")
    private final b ctaData;

    @SerializedName("icon")
    private final String icon;

    @SerializedName("iconText")
    private final String iconText;

    @SerializedName("planElement")
    private final List<c> planElementData;

    @SerializedName("newCardTitle")
    @NotNull
    private String savingsTitle = "";

    @SerializedName("savingsType")
    private final String savingsType;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("userStatus")
    private final String userStatus;

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
