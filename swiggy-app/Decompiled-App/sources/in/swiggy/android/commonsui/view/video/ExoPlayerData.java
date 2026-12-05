package in.swiggy.android.commonsui.view.video;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018JZ\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020$J\u0013\u0010%\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020$HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020$R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018¨\u0006/"}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerData;", "Landroid/os/Parcelable;", "videoId", "", "thumbnailId", "playWhenReady", "", "shouldLoop", "hideControls", "delayInitialization", "", "showCrossButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZJLjava/lang/Boolean;)V", "getVideoId", "()Ljava/lang/String;", "getThumbnailId", "getPlayWhenReady", "()Z", "getShouldLoop", "getHideControls", "getDelayInitialization", "()J", "getShowCrossButton", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;ZZZJLjava/lang/Boolean;)Lin/swiggy/android/commonsui/view/video/ExoPlayerData;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ExoPlayerData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExoPlayerData> CREATOR = new Creator();
    private final long delayInitialization;
    private final boolean hideControls;
    private final boolean playWhenReady;
    private final boolean shouldLoop;
    private final Boolean showCrossButton;
    private final String thumbnailId;
    private final String videoId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<ExoPlayerData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExoPlayerData createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z = false;
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            long j2 = parcel.readLong();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new ExoPlayerData(string, string2, z, z2, z2, j2, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExoPlayerData[] newArray(int i2) {
            return new ExoPlayerData[i2];
        }
    }

    public /* synthetic */ ExoPlayerData(String str, String str2, boolean z, boolean z2, boolean z3, long j2, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? true : z, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? false : z3, (i2 & 32) != 0 ? 300L : j2, (i2 & 64) != 0 ? Boolean.TRUE : bool);
    }

    public static /* synthetic */ ExoPlayerData copy$default(ExoPlayerData exoPlayerData, String str, String str2, boolean z, boolean z2, boolean z3, long j2, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = exoPlayerData.videoId;
        }
        if ((i2 & 2) != 0) {
            str2 = exoPlayerData.thumbnailId;
        }
        if ((i2 & 4) != 0) {
            z = exoPlayerData.playWhenReady;
        }
        if ((i2 & 8) != 0) {
            z2 = exoPlayerData.shouldLoop;
        }
        if ((i2 & 16) != 0) {
            z3 = exoPlayerData.hideControls;
        }
        if ((i2 & 32) != 0) {
            j2 = exoPlayerData.delayInitialization;
        }
        if ((i2 & 64) != 0) {
            bool = exoPlayerData.showCrossButton;
        }
        Boolean bool2 = bool;
        long j3 = j2;
        boolean z4 = z3;
        boolean z5 = z;
        return exoPlayerData.copy(str, str2, z5, z2, z4, j3, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVideoId() {
        return this.videoId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getThumbnailId() {
        return this.thumbnailId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPlayWhenReady() {
        return this.playWhenReady;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShouldLoop() {
        return this.shouldLoop;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHideControls() {
        return this.hideControls;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getDelayInitialization() {
        return this.delayInitialization;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getShowCrossButton() {
        return this.showCrossButton;
    }

    @NotNull
    public final ExoPlayerData copy(String videoId, String thumbnailId, boolean playWhenReady, boolean shouldLoop, boolean hideControls, long delayInitialization, Boolean showCrossButton) {
        return new ExoPlayerData(videoId, thumbnailId, playWhenReady, shouldLoop, hideControls, delayInitialization, showCrossButton);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExoPlayerData)) {
            return false;
        }
        ExoPlayerData exoPlayerData = (ExoPlayerData) other;
        return Intrinsics.e(this.videoId, exoPlayerData.videoId) && Intrinsics.e(this.thumbnailId, exoPlayerData.thumbnailId) && this.playWhenReady == exoPlayerData.playWhenReady && this.shouldLoop == exoPlayerData.shouldLoop && this.hideControls == exoPlayerData.hideControls && this.delayInitialization == exoPlayerData.delayInitialization && Intrinsics.e(this.showCrossButton, exoPlayerData.showCrossButton);
    }

    public final long getDelayInitialization() {
        return this.delayInitialization;
    }

    public final boolean getHideControls() {
        return this.hideControls;
    }

    public final boolean getPlayWhenReady() {
        return this.playWhenReady;
    }

    public final boolean getShouldLoop() {
        return this.shouldLoop;
    }

    public final Boolean getShowCrossButton() {
        return this.showCrossButton;
    }

    public final String getThumbnailId() {
        return this.thumbnailId;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        String str = this.videoId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.thumbnailId;
        int iC = l.c(w.c(w.c(w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.playWhenReady), 31, this.shouldLoop), 31, this.hideControls), 31, this.delayInitialization);
        Boolean bool = this.showCrossButton;
        return iC + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.videoId;
        String str2 = this.thumbnailId;
        boolean z = this.playWhenReady;
        boolean z2 = this.shouldLoop;
        boolean z3 = this.hideControls;
        long j2 = this.delayInitialization;
        Boolean bool = this.showCrossButton;
        StringBuilder sbW = w.w("ExoPlayerData(videoId=", str, ", thumbnailId=", str2, ", playWhenReady=");
        com.airbnb.lottie.compose.a.A(sbW, z, ", shouldLoop=", z2, ", hideControls=");
        sbW.append(z3);
        sbW.append(", delayInitialization=");
        sbW.append(j2);
        sbW.append(", showCrossButton=");
        sbW.append(bool);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.videoId);
        dest.writeString(this.thumbnailId);
        dest.writeInt(this.playWhenReady ? 1 : 0);
        dest.writeInt(this.shouldLoop ? 1 : 0);
        dest.writeInt(this.hideControls ? 1 : 0);
        dest.writeLong(this.delayInitialization);
        Boolean bool = this.showCrossButton;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            x0.s(dest, 1, bool);
        }
    }

    public ExoPlayerData(String str) {
        this(str, null, false, false, false, 0L, null, 126, null);
    }

    public ExoPlayerData(String str, String str2) {
        this(str, str2, false, false, false, 0L, null, 124, null);
    }

    public ExoPlayerData(String str, String str2, boolean z) {
        this(str, str2, z, false, false, 0L, null, 120, null);
    }

    public ExoPlayerData(String str, String str2, boolean z, boolean z2) {
        this(str, str2, z, z2, false, 0L, null, 112, null);
    }

    public ExoPlayerData(String str, String str2, boolean z, boolean z2, boolean z3) {
        this(str, str2, z, z2, z3, 0L, null, 96, null);
    }

    public ExoPlayerData(String str, String str2, boolean z, boolean z2, boolean z3, long j2) {
        this(str, str2, z, z2, z3, j2, null, 64, null);
    }

    public ExoPlayerData(String str, String str2, boolean z, boolean z2, boolean z3, long j2, Boolean bool) {
        this.videoId = str;
        this.thumbnailId = str2;
        this.playWhenReady = z;
        this.shouldLoop = z2;
        this.hideControls = z3;
        this.delayInitialization = j2;
        this.showCrossButton = bool;
    }

    public ExoPlayerData() {
        this(null, null, false, false, false, 0L, null, 127, null);
    }
}
