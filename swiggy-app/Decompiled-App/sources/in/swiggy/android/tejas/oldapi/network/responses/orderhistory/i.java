package in.swiggy.android.tejas.oldapi.network.responses.orderhistory;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/i;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "getDescription", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/a;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/a;", "getImage", "()Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/a;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title = "";

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    @NotNull
    private final String description = "";

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    private final a image = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.title, iVar.title) && Intrinsics.e(this.description, iVar.description) && Intrinsics.e(this.image, iVar.image);
    }

    public final int hashCode() {
        int iB = w.b(this.title.hashCode() * 31, 31, this.description);
        a aVar = this.image;
        return iB + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.description;
        a aVar = this.image;
        StringBuilder sbW = w.w("StatusCard(title=", str, ", description=", str2, ", image=");
        sbW.append(aVar);
        sbW.append(")");
        return sbW.toString();
    }
}
