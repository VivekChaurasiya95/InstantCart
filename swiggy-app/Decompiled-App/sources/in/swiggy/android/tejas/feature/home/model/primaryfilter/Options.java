package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/primaryfilter/Options;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "actionDeeplink", "a", "transitionAssetId", "e", "darkThemeTransitionAssetId", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Options implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Options> CREATOR = new a();

    @NotNull
    private final String actionDeeplink;

    @NotNull
    private final String darkThemeTransitionAssetId;

    @NotNull
    private final String text;

    @NotNull
    private final String transitionAssetId;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Options(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Options[i2];
        }
    }

    public Options(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.text = str;
        this.actionDeeplink = str2;
        this.transitionAssetId = str3;
        this.darkThemeTransitionAssetId = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getActionDeeplink() {
        return this.actionDeeplink;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDarkThemeTransitionAssetId() {
        return this.darkThemeTransitionAssetId;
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
    public final String getTransitionAssetId() {
        return this.transitionAssetId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Options)) {
            return false;
        }
        Options options = (Options) obj;
        return Intrinsics.e(this.text, options.text) && Intrinsics.e(this.actionDeeplink, options.actionDeeplink) && Intrinsics.e(this.transitionAssetId, options.transitionAssetId) && Intrinsics.e(this.darkThemeTransitionAssetId, options.darkThemeTransitionAssetId);
    }

    public final int hashCode() {
        return this.darkThemeTransitionAssetId.hashCode() + w.b(w.b(this.text.hashCode() * 31, 31, this.actionDeeplink), 31, this.transitionAssetId);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.actionDeeplink;
        return l.w(w.w("Options(text=", str, ", actionDeeplink=", str2, ", transitionAssetId="), this.transitionAssetId, ", darkThemeTransitionAssetId=", this.darkThemeTransitionAssetId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.text);
        parcel.writeString(this.actionDeeplink);
        parcel.writeString(this.transitionAssetId);
        parcel.writeString(this.darkThemeTransitionAssetId);
    }
}
