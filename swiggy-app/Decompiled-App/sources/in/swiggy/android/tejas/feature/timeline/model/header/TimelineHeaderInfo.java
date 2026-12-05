package in.swiggy.android.tejas.feature.timeline.model.header;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/header/TimelineHeaderInfo;", "Landroid/os/Parcelable;", "", "bgColor", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setBgColor", "(Ljava/lang/String;)V", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "c", "setText", "time", "f", "setTime", "textColor", "e", "setTextColor", "timeColor", "g", "setTimeColor", "hightlightTimeColor", "b", "setHightlightTimeColor", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TimelineHeaderInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TimelineHeaderInfo> CREATOR = new a();

    @SerializedName("bgColor")
    private String bgColor;

    @SerializedName("highlightColor")
    private String hightlightTimeColor;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private String text;

    @SerializedName("textColor")
    private String textColor;

    @SerializedName("time")
    private String time;

    @SerializedName("timeColor")
    private String timeColor;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TimelineHeaderInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TimelineHeaderInfo[i2];
        }
    }

    public TimelineHeaderInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this.bgColor = str;
        this.text = str2;
        this.time = str3;
        this.textColor = str4;
        this.timeColor = str5;
        this.hightlightTimeColor = str6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getHightlightTimeColor() {
        return this.hightlightTimeColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimelineHeaderInfo)) {
            return false;
        }
        TimelineHeaderInfo timelineHeaderInfo = (TimelineHeaderInfo) obj;
        return Intrinsics.e(this.bgColor, timelineHeaderInfo.bgColor) && Intrinsics.e(this.text, timelineHeaderInfo.text) && Intrinsics.e(this.time, timelineHeaderInfo.time) && Intrinsics.e(this.textColor, timelineHeaderInfo.textColor) && Intrinsics.e(this.timeColor, timelineHeaderInfo.timeColor) && Intrinsics.e(this.hightlightTimeColor, timelineHeaderInfo.hightlightTimeColor);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTimeColor() {
        return this.timeColor;
    }

    public final int hashCode() {
        String str = this.bgColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.time;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.timeColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.hightlightTimeColor;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        String str = this.bgColor;
        String str2 = this.text;
        String str3 = this.time;
        String str4 = this.textColor;
        String str5 = this.timeColor;
        String str6 = this.hightlightTimeColor;
        StringBuilder sbW = w.w("TimelineHeaderInfo(bgColor=", str, ", text=", str2, ", time=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", textColor=", str4, ", timeColor=");
        return l.w(sbW, str5, ", hightlightTimeColor=", str6, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.bgColor);
        parcel.writeString(this.text);
        parcel.writeString(this.time);
        parcel.writeString(this.textColor);
        parcel.writeString(this.timeColor);
        parcel.writeString(this.hightlightTimeColor);
    }

    public TimelineHeaderInfo() {
        this(null, null, null, null, null, null);
    }
}
