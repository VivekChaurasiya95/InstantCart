package in.swiggy.android.tejas.oldapi.models.cashback;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cashback/CashbackCTA;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "landingActivity", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CashbackCTA implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CashbackCTA> CREATOR = new a();

    @SerializedName("landing_activity")
    @NotNull
    private final String landingActivity;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    @NotNull
    private final String text;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CashbackCTA(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CashbackCTA[i2];
        }
    }

    public CashbackCTA(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.text = str;
        this.landingActivity = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLandingActivity() {
        return this.landingActivity;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CashbackCTA)) {
            return false;
        }
        CashbackCTA cashbackCTA = (CashbackCTA) obj;
        return Intrinsics.e(this.text, cashbackCTA.text) && Intrinsics.e(this.landingActivity, cashbackCTA.landingActivity);
    }

    public final int hashCode() {
        return this.landingActivity.hashCode() + (this.text.hashCode() * 31);
    }

    public final String toString() {
        return l.q("CashbackCTA(text=", this.text, ", landingActivity=", this.landingActivity, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.text);
        parcel.writeString(this.landingActivity);
    }
}
