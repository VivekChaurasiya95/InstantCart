package in.swiggy.android.tejas.commons.listing.accessibility.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "altText", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "altTextCta", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AccessibilityData implements Serializable, Parcelable {

    @NotNull
    public static final Parcelable.Creator<AccessibilityData> CREATOR = new a();

    @SerializedName("altText")
    @NotNull
    private final String altText;

    @SerializedName("altTextCta")
    @NotNull
    private final String altTextCta;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AccessibilityData(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new AccessibilityData[i2];
        }
    }

    public AccessibilityData(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.altText = str;
        this.altTextCta = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAltText() {
        return this.altText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAltTextCta() {
        return this.altTextCta;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityData)) {
            return false;
        }
        AccessibilityData accessibilityData = (AccessibilityData) obj;
        return Intrinsics.e(this.altText, accessibilityData.altText) && Intrinsics.e(this.altTextCta, accessibilityData.altTextCta);
    }

    public final int hashCode() {
        return this.altTextCta.hashCode() + (this.altText.hashCode() * 31);
    }

    public final String toString() {
        return l.q("AccessibilityData(altText=", this.altText, ", altTextCta=", this.altTextCta, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.altText);
        parcel.writeString(this.altTextCta);
    }
}
