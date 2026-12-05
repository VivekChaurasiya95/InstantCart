package in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/CardRefreshProgressBarConfig;", "Landroid/os/Parcelable;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textColor", "progressBarColor", "progressBarBgColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextColor", "getProgressBarColor", "getProgressBarBgColor", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CardRefreshProgressBarConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CardRefreshProgressBarConfig> CREATOR = new Creator();
    private final String progressBarBgColor;
    private final String progressBarColor;
    private final String text;
    private final String textColor;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<CardRefreshProgressBarConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CardRefreshProgressBarConfig createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CardRefreshProgressBarConfig(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CardRefreshProgressBarConfig[] newArray(int i2) {
            return new CardRefreshProgressBarConfig[i2];
        }
    }

    public /* synthetic */ CardRefreshProgressBarConfig(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ CardRefreshProgressBarConfig copy$default(CardRefreshProgressBarConfig cardRefreshProgressBarConfig, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cardRefreshProgressBarConfig.text;
        }
        if ((i2 & 2) != 0) {
            str2 = cardRefreshProgressBarConfig.textColor;
        }
        if ((i2 & 4) != 0) {
            str3 = cardRefreshProgressBarConfig.progressBarColor;
        }
        if ((i2 & 8) != 0) {
            str4 = cardRefreshProgressBarConfig.progressBarBgColor;
        }
        return cardRefreshProgressBarConfig.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProgressBarColor() {
        return this.progressBarColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProgressBarBgColor() {
        return this.progressBarBgColor;
    }

    @NotNull
    public final CardRefreshProgressBarConfig copy(String text, String textColor, String progressBarColor, String progressBarBgColor) {
        return new CardRefreshProgressBarConfig(text, textColor, progressBarColor, progressBarBgColor);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardRefreshProgressBarConfig)) {
            return false;
        }
        CardRefreshProgressBarConfig cardRefreshProgressBarConfig = (CardRefreshProgressBarConfig) other;
        return Intrinsics.e(this.text, cardRefreshProgressBarConfig.text) && Intrinsics.e(this.textColor, cardRefreshProgressBarConfig.textColor) && Intrinsics.e(this.progressBarColor, cardRefreshProgressBarConfig.progressBarColor) && Intrinsics.e(this.progressBarBgColor, cardRefreshProgressBarConfig.progressBarBgColor);
    }

    public final String getProgressBarBgColor() {
        return this.progressBarBgColor;
    }

    public final String getProgressBarColor() {
        return this.progressBarColor;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.progressBarColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.progressBarBgColor;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.text;
        String str2 = this.textColor;
        return l.w(w.w("CardRefreshProgressBarConfig(text=", str, ", textColor=", str2, ", progressBarColor="), this.progressBarColor, ", progressBarBgColor=", this.progressBarBgColor, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.text);
        dest.writeString(this.textColor);
        dest.writeString(this.progressBarColor);
        dest.writeString(this.progressBarBgColor);
    }

    public CardRefreshProgressBarConfig(String str, String str2, String str3, String str4) {
        this.text = str;
        this.textColor = str2;
        this.progressBarColor = str3;
        this.progressBarBgColor = str4;
    }

    public CardRefreshProgressBarConfig() {
        this(null, null, null, null, 15, null);
    }
}
