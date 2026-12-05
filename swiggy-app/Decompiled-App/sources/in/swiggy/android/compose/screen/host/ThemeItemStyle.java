package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/ThemeItemStyle;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ThemeItemStyle implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ThemeItemStyle> CREATOR = new a(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GiftDimension f34604a;
    public final GiftDimension b;

    public ThemeItemStyle(GiftDimension giftDimension, GiftDimension giftDimension2) {
        this.f34604a = giftDimension;
        this.b = giftDimension2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThemeItemStyle)) {
            return false;
        }
        ThemeItemStyle themeItemStyle = (ThemeItemStyle) obj;
        return Intrinsics.e(this.f34604a, themeItemStyle.f34604a) && Intrinsics.e(this.b, themeItemStyle.b);
    }

    public final int hashCode() {
        GiftDimension giftDimension = this.f34604a;
        int iHashCode = (giftDimension == null ? 0 : giftDimension.hashCode()) * 31;
        GiftDimension giftDimension2 = this.b;
        return iHashCode + (giftDimension2 != null ? giftDimension2.hashCode() : 0);
    }

    public final String toString() {
        return "ThemeItemStyle(width=" + this.f34604a + ", height=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeParcelable(this.f34604a, i2);
        parcel.writeParcelable(this.b, i2);
    }
}
