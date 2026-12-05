package in.swiggy.android.couponless_offers_kit.data.discount;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.android.material.internal.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/couponless_offers_kit/data/discount/CTA;", "Landroid/os/Parcelable;", "couponless-offers-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CTA implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CTA> CREATOR = new e(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39088a;
    public final String b;

    public CTA(String str, String str2) {
        this.f39088a = str;
        this.b = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CTA)) {
            return false;
        }
        CTA cta = (CTA) obj;
        return Intrinsics.e(this.f39088a, cta.f39088a) && Intrinsics.e(this.b, cta.b);
    }

    public final int hashCode() {
        String str = this.f39088a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("CTA(text=", this.f39088a, ", action=", this.b, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f39088a);
        parcel.writeString(this.b);
    }
}
