package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0004\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\b¨\u00063"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/TimelineState;", "Landroid/os/Parcelable;", "", "id", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "status", "j", "p", "type", "m", "setType", EntityTileTextContainer.TITLE, "l", "setTitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "c", "setDescription", "iconUrl", "f", "setIconUrl", "iconText", "e", "o", "Lin/swiggy/android/tejas/feature/timeline/model/DeInfo;", "deInfo", "Lin/swiggy/android/tejas/feature/timeline/model/DeInfo;", "b", "()Lin/swiggy/android/tejas/feature/timeline/model/DeInfo;", "setDeInfo", "(Lin/swiggy/android/tejas/feature/timeline/model/DeInfo;)V", "Lin/swiggy/android/tejas/feature/timeline/model/MetaInfo;", "meta", "Lin/swiggy/android/tejas/feature/timeline/model/MetaInfo;", "h", "()Lin/swiggy/android/tejas/feature/timeline/model/MetaInfo;", "setMeta", "(Lin/swiggy/android/tejas/feature/timeline/model/MetaInfo;)V", "", "uiComponents", "Ljava/util/List;", "n", "()Ljava/util/List;", "setUiComponents", "(Ljava/util/List;)V", "screenType", "i", "setScreenType", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TimelineState implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TimelineState> CREATOR = new a();

    @SerializedName("de_info")
    private DeInfo deInfo;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private String description;

    @SerializedName("icon_text")
    private String iconText;

    @SerializedName("icon_url")
    private String iconUrl;

    @SerializedName("card_id")
    private String id;

    @SerializedName("meta")
    private MetaInfo meta;

    @SerializedName("screen_type")
    private String screenType;

    @SerializedName("status")
    private String status;

    @SerializedName(EntityTileTextContainer.TITLE)
    private String title;

    @SerializedName("type")
    private String type;

    @SerializedName("ui_components")
    private List<String> uiComponents;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TimelineState(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : DeInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? MetaInfo.CREATOR.createFromParcel(parcel) : null, parcel.createStringArrayList(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TimelineState[i2];
        }
    }

    public TimelineState(String str, String str2, String str3, String str4, String str5, String str6, String str7, DeInfo deInfo, MetaInfo metaInfo, List list, String str8) {
        this.id = str;
        this.status = str2;
        this.type = str3;
        this.title = str4;
        this.description = str5;
        this.iconUrl = str6;
        this.iconText = str7;
        this.deInfo = deInfo;
        this.meta = metaInfo;
        this.uiComponents = list;
        this.screenType = str8;
    }

    public static TimelineState a(TimelineState timelineState, MetaInfo metaInfo) {
        return new TimelineState(timelineState.id, timelineState.status, "terminal_view", timelineState.title, timelineState.description, timelineState.iconUrl, timelineState.iconText, timelineState.deInfo, metaInfo, timelineState.uiComponents, "TRACKING");
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DeInfo getDeInfo() {
        return this.deInfo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIconText() {
        return this.iconText;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof TimelineState)) {
            return Intrinsics.e(((TimelineState) obj).id, this.id);
        }
        return false;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final MetaInfo getMeta() {
        return this.meta;
    }

    public final int hashCode() {
        String str = this.id;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getScreenType() {
        return this.screenType;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final List getUiComponents() {
        return this.uiComponents;
    }

    public final void o(String str) {
        this.iconText = str;
    }

    public final void p(String str) {
        this.status = str;
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.status;
        String str3 = this.type;
        String str4 = this.title;
        String str5 = this.description;
        String str6 = this.iconUrl;
        String str7 = this.iconText;
        DeInfo deInfo = this.deInfo;
        MetaInfo metaInfo = this.meta;
        List<String> list = this.uiComponents;
        String str8 = this.screenType;
        StringBuilder sbW = w.w("TimelineState(id=", str, ", status=", str2, ", type=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", title=", str4, ", description=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", iconUrl=", str6, ", iconText=");
        sbW.append(str7);
        sbW.append(", deInfo=");
        sbW.append(deInfo);
        sbW.append(", meta=");
        sbW.append(metaInfo);
        sbW.append(", uiComponents=");
        sbW.append(list);
        sbW.append(", screenType=");
        return l.v(sbW, str8, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.id);
        parcel.writeString(this.status);
        parcel.writeString(this.type);
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.iconText);
        DeInfo deInfo = this.deInfo;
        if (deInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            deInfo.writeToParcel(parcel, i2);
        }
        MetaInfo metaInfo = this.meta;
        if (metaInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            metaInfo.writeToParcel(parcel, i2);
        }
        parcel.writeStringList(this.uiComponents);
        parcel.writeString(this.screenType);
    }

    public TimelineState() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }
}
