package in.swiggy.android.tejas.oldapi.models.listing.cards;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.oldapi.models.menustory.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\nR\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006R\u001c\u0010+\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0004\u001a\u0004\b,\u0010\u0006¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/listing/cards/b;", "", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "creativeId", "getCreativeId", "setCreativeId", "(Ljava/lang/String;)V", "type", "getType", "link", "getLink", EntityTileTextContainer.TITLE, "getTitle", "setTitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "getDescription", "", "menuletCount", "Ljava/lang/Integer;", "getMenuletCount", "()Ljava/lang/Integer;", "setMenuletCount", "(Ljava/lang/Integer;)V", "Lin/swiggy/android/tejas/oldapi/models/menustory/c;", "storyStartData", "Lin/swiggy/android/tejas/oldapi/models/menustory/c;", "getStoryStartData", "()Lin/swiggy/android/tejas/oldapi/models/menustory/c;", "setStoryStartData", "(Lin/swiggy/android/tejas/oldapi/models/menustory/c;)V", "Lin/swiggy/android/tejas/oldapi/models/menustory/b;", "storyEndData", "Lin/swiggy/android/tejas/oldapi/models/menustory/b;", "getStoryEndData", "()Lin/swiggy/android/tejas/oldapi/models/menustory/b;", "setStoryEndData", "(Lin/swiggy/android/tejas/oldapi/models/menustory/b;)V", "parentCollectionId", "getParentCollectionId", "trackingId", "getTrackingId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("imageId")
    private String creativeId;

    @SerializedName("storyDepth")
    @NotNull
    private final String description;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("link")
    @NotNull
    private final String link;

    @SerializedName("menuletCount")
    private Integer menuletCount;

    @SerializedName("parentCollectionId")
    private final String parentCollectionId;

    @SerializedName("storyEndData")
    private in.swiggy.android.tejas.oldapi.models.menustory.b storyEndData;

    @SerializedName("storyStartData")
    private c storyStartData;

    @SerializedName("header")
    @NotNull
    private String title;

    @SerializedName("trackingId")
    private final String trackingId;

    @SerializedName("type")
    @NotNull
    private final String type;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.id, bVar.id) && Intrinsics.e(this.creativeId, bVar.creativeId) && Intrinsics.e(this.type, bVar.type) && Intrinsics.e(this.link, bVar.link) && Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.description, bVar.description) && Intrinsics.e(this.menuletCount, bVar.menuletCount) && Intrinsics.e(this.storyStartData, bVar.storyStartData) && Intrinsics.e(this.storyEndData, bVar.storyEndData) && Intrinsics.e(this.parentCollectionId, bVar.parentCollectionId) && Intrinsics.e(this.trackingId, bVar.trackingId);
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.creativeId;
        int iB = w.b(w.b(w.b(w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.type), 31, this.link), 31, this.title), 31, this.description);
        Integer num = this.menuletCount;
        int iHashCode2 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        c cVar = this.storyStartData;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        in.swiggy.android.tejas.oldapi.models.menustory.b bVar = this.storyEndData;
        int iHashCode4 = (iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str2 = this.parentCollectionId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.trackingId;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
