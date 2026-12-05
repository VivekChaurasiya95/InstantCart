package in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/CardRefreshInfo;", "Landroid/os/Parcelable;", "endpoint", "", "imageUrl", "progressBarConfig", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/CardRefreshProgressBarConfig;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/CardRefreshProgressBarConfig;)V", "getEndpoint", "()Ljava/lang/String;", "getImageUrl", "getProgressBarConfig", "()Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/CardRefreshProgressBarConfig;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CardRefreshInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CardRefreshInfo> CREATOR = new Creator();

    @NotNull
    private final String endpoint;
    private final String imageUrl;
    private final CardRefreshProgressBarConfig progressBarConfig;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<CardRefreshInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CardRefreshInfo createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CardRefreshInfo(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : CardRefreshProgressBarConfig.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CardRefreshInfo[] newArray(int i2) {
            return new CardRefreshInfo[i2];
        }
    }

    public /* synthetic */ CardRefreshInfo(String str, String str2, CardRefreshProgressBarConfig cardRefreshProgressBarConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : cardRefreshProgressBarConfig);
    }

    public static /* synthetic */ CardRefreshInfo copy$default(CardRefreshInfo cardRefreshInfo, String str, String str2, CardRefreshProgressBarConfig cardRefreshProgressBarConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cardRefreshInfo.endpoint;
        }
        if ((i2 & 2) != 0) {
            str2 = cardRefreshInfo.imageUrl;
        }
        if ((i2 & 4) != 0) {
            cardRefreshProgressBarConfig = cardRefreshInfo.progressBarConfig;
        }
        return cardRefreshInfo.copy(str, str2, cardRefreshProgressBarConfig);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CardRefreshProgressBarConfig getProgressBarConfig() {
        return this.progressBarConfig;
    }

    @NotNull
    public final CardRefreshInfo copy(@NotNull String endpoint, String imageUrl, CardRefreshProgressBarConfig progressBarConfig) {
        endpoint.getClass();
        return new CardRefreshInfo(endpoint, imageUrl, progressBarConfig);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardRefreshInfo)) {
            return false;
        }
        CardRefreshInfo cardRefreshInfo = (CardRefreshInfo) other;
        return Intrinsics.e(this.endpoint, cardRefreshInfo.endpoint) && Intrinsics.e(this.imageUrl, cardRefreshInfo.imageUrl) && Intrinsics.e(this.progressBarConfig, cardRefreshInfo.progressBarConfig);
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final CardRefreshProgressBarConfig getProgressBarConfig() {
        return this.progressBarConfig;
    }

    public int hashCode() {
        int iHashCode = this.endpoint.hashCode() * 31;
        String str = this.imageUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CardRefreshProgressBarConfig cardRefreshProgressBarConfig = this.progressBarConfig;
        return iHashCode2 + (cardRefreshProgressBarConfig != null ? cardRefreshProgressBarConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.endpoint;
        String str2 = this.imageUrl;
        CardRefreshProgressBarConfig cardRefreshProgressBarConfig = this.progressBarConfig;
        StringBuilder sbW = w.w("CardRefreshInfo(endpoint=", str, ", imageUrl=", str2, ", progressBarConfig=");
        sbW.append(cardRefreshProgressBarConfig);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.endpoint);
        dest.writeString(this.imageUrl);
        CardRefreshProgressBarConfig cardRefreshProgressBarConfig = this.progressBarConfig;
        if (cardRefreshProgressBarConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cardRefreshProgressBarConfig.writeToParcel(dest, flags);
        }
    }

    public CardRefreshInfo(@NotNull String str, String str2, CardRefreshProgressBarConfig cardRefreshProgressBarConfig) {
        str.getClass();
        this.endpoint = str;
        this.imageUrl = str2;
        this.progressBarConfig = cardRefreshProgressBarConfig;
    }
}
