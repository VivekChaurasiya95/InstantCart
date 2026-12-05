package in.swiggy.android.commonsui.view.video;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J[\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010%\u001a\u00020&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020&HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012¨\u00062"}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerEventData;", "Landroid/os/Parcelable;", "genericEventData", "Lin/swiggy/android/commonsui/view/video/GenericEventData;", "playEvent", "", "completedEvent", "inCompleteEvent", "fullScreenEvent", "muteEvent", "sendTimeEvent", "<init>", "(Lin/swiggy/android/commonsui/view/video/GenericEventData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGenericEventData", "()Lin/swiggy/android/commonsui/view/video/GenericEventData;", "getPlayEvent", "()Ljava/lang/String;", "setPlayEvent", "(Ljava/lang/String;)V", "getCompletedEvent", "setCompletedEvent", "getInCompleteEvent", "setInCompleteEvent", "getFullScreenEvent", "setFullScreenEvent", "getMuteEvent", "setMuteEvent", "getSendTimeEvent", "setSendTimeEvent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ExoPlayerEventData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExoPlayerEventData> CREATOR = new Creator();
    private String completedEvent;
    private String fullScreenEvent;

    @NotNull
    private final GenericEventData genericEventData;
    private String inCompleteEvent;
    private String muteEvent;
    private String playEvent;
    private String sendTimeEvent;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<ExoPlayerEventData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExoPlayerEventData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ExoPlayerEventData(GenericEventData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExoPlayerEventData[] newArray(int i2) {
            return new ExoPlayerEventData[i2];
        }
    }

    public /* synthetic */ ExoPlayerEventData(GenericEventData genericEventData, String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(genericEventData, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6);
    }

    public static /* synthetic */ ExoPlayerEventData copy$default(ExoPlayerEventData exoPlayerEventData, GenericEventData genericEventData, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            genericEventData = exoPlayerEventData.genericEventData;
        }
        if ((i2 & 2) != 0) {
            str = exoPlayerEventData.playEvent;
        }
        if ((i2 & 4) != 0) {
            str2 = exoPlayerEventData.completedEvent;
        }
        if ((i2 & 8) != 0) {
            str3 = exoPlayerEventData.inCompleteEvent;
        }
        if ((i2 & 16) != 0) {
            str4 = exoPlayerEventData.fullScreenEvent;
        }
        if ((i2 & 32) != 0) {
            str5 = exoPlayerEventData.muteEvent;
        }
        if ((i2 & 64) != 0) {
            str6 = exoPlayerEventData.sendTimeEvent;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return exoPlayerEventData.copy(genericEventData, str, str10, str3, str9, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GenericEventData getGenericEventData() {
        return this.genericEventData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlayEvent() {
        return this.playEvent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCompletedEvent() {
        return this.completedEvent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInCompleteEvent() {
        return this.inCompleteEvent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFullScreenEvent() {
        return this.fullScreenEvent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMuteEvent() {
        return this.muteEvent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSendTimeEvent() {
        return this.sendTimeEvent;
    }

    @NotNull
    public final ExoPlayerEventData copy(@NotNull GenericEventData genericEventData, String playEvent, String completedEvent, String inCompleteEvent, String fullScreenEvent, String muteEvent, String sendTimeEvent) {
        genericEventData.getClass();
        return new ExoPlayerEventData(genericEventData, playEvent, completedEvent, inCompleteEvent, fullScreenEvent, muteEvent, sendTimeEvent);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExoPlayerEventData)) {
            return false;
        }
        ExoPlayerEventData exoPlayerEventData = (ExoPlayerEventData) other;
        return Intrinsics.e(this.genericEventData, exoPlayerEventData.genericEventData) && Intrinsics.e(this.playEvent, exoPlayerEventData.playEvent) && Intrinsics.e(this.completedEvent, exoPlayerEventData.completedEvent) && Intrinsics.e(this.inCompleteEvent, exoPlayerEventData.inCompleteEvent) && Intrinsics.e(this.fullScreenEvent, exoPlayerEventData.fullScreenEvent) && Intrinsics.e(this.muteEvent, exoPlayerEventData.muteEvent) && Intrinsics.e(this.sendTimeEvent, exoPlayerEventData.sendTimeEvent);
    }

    public final String getCompletedEvent() {
        return this.completedEvent;
    }

    public final String getFullScreenEvent() {
        return this.fullScreenEvent;
    }

    @NotNull
    public final GenericEventData getGenericEventData() {
        return this.genericEventData;
    }

    public final String getInCompleteEvent() {
        return this.inCompleteEvent;
    }

    public final String getMuteEvent() {
        return this.muteEvent;
    }

    public final String getPlayEvent() {
        return this.playEvent;
    }

    public final String getSendTimeEvent() {
        return this.sendTimeEvent;
    }

    public int hashCode() {
        int iHashCode = this.genericEventData.hashCode() * 31;
        String str = this.playEvent;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.completedEvent;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.inCompleteEvent;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fullScreenEvent;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.muteEvent;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.sendTimeEvent;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setCompletedEvent(String str) {
        this.completedEvent = str;
    }

    public final void setFullScreenEvent(String str) {
        this.fullScreenEvent = str;
    }

    public final void setInCompleteEvent(String str) {
        this.inCompleteEvent = str;
    }

    public final void setMuteEvent(String str) {
        this.muteEvent = str;
    }

    public final void setPlayEvent(String str) {
        this.playEvent = str;
    }

    public final void setSendTimeEvent(String str) {
        this.sendTimeEvent = str;
    }

    @NotNull
    public String toString() {
        GenericEventData genericEventData = this.genericEventData;
        String str = this.playEvent;
        String str2 = this.completedEvent;
        String str3 = this.inCompleteEvent;
        String str4 = this.fullScreenEvent;
        String str5 = this.muteEvent;
        String str6 = this.sendTimeEvent;
        StringBuilder sb = new StringBuilder("ExoPlayerEventData(genericEventData=");
        sb.append(genericEventData);
        sb.append(", playEvent=");
        sb.append(str);
        sb.append(", completedEvent=");
        androidx.compose.ui.unit.a.z(sb, str2, ", inCompleteEvent=", str3, ", fullScreenEvent=");
        androidx.compose.ui.unit.a.z(sb, str4, ", muteEvent=", str5, ", sendTimeEvent=");
        return l.v(sb, str6, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        this.genericEventData.writeToParcel(dest, flags);
        dest.writeString(this.playEvent);
        dest.writeString(this.completedEvent);
        dest.writeString(this.inCompleteEvent);
        dest.writeString(this.fullScreenEvent);
        dest.writeString(this.muteEvent);
        dest.writeString(this.sendTimeEvent);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExoPlayerEventData(@NotNull GenericEventData genericEventData, String str) {
        this(genericEventData, str, null, null, null, null, null, 124, null);
        genericEventData.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExoPlayerEventData(@NotNull GenericEventData genericEventData, String str, String str2) {
        this(genericEventData, str, str2, null, null, null, null, 120, null);
        genericEventData.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExoPlayerEventData(@NotNull GenericEventData genericEventData, String str, String str2, String str3) {
        this(genericEventData, str, str2, str3, null, null, null, 112, null);
        genericEventData.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExoPlayerEventData(@NotNull GenericEventData genericEventData, String str, String str2, String str3, String str4) {
        this(genericEventData, str, str2, str3, str4, null, null, 96, null);
        genericEventData.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExoPlayerEventData(@NotNull GenericEventData genericEventData, String str, String str2, String str3, String str4, String str5) {
        this(genericEventData, str, str2, str3, str4, str5, null, 64, null);
        genericEventData.getClass();
    }

    public ExoPlayerEventData(@NotNull GenericEventData genericEventData, String str, String str2, String str3, String str4, String str5, String str6) {
        genericEventData.getClass();
        this.genericEventData = genericEventData;
        this.playEvent = str;
        this.completedEvent = str2;
        this.inCompleteEvent = str3;
        this.fullScreenEvent = str4;
        this.muteEvent = str5;
        this.sendTimeEvent = str6;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExoPlayerEventData(@NotNull GenericEventData genericEventData) {
        this(genericEventData, null, null, null, null, null, null, 126, null);
        genericEventData.getClass();
    }
}
