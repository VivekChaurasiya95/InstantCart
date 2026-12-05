package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/CornerRadius;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CornerRadius implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CornerRadius> CREATOR = new a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f33897a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f33898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f33899d;

    public CornerRadius(float f2, float f3, float f4, float f5) {
        this.f33897a = f2;
        this.b = f3;
        this.f33898c = f4;
        this.f33899d = f5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CornerRadius)) {
            return false;
        }
        CornerRadius cornerRadius = (CornerRadius) obj;
        return Float.compare(this.f33897a, cornerRadius.f33897a) == 0 && Float.compare(this.b, cornerRadius.b) == 0 && Float.compare(this.f33898c, cornerRadius.f33898c) == 0 && Float.compare(this.f33899d, cornerRadius.f33899d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f33899d) + androidx.appcompat.widget.a1.c(this.f33898c, androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f33897a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(defpackage.w.t("CornerRadius(topLeft=", this.f33897a, ", topRight=", this.b, ", bottomLeft="), this.f33898c, ", bottomRight=", this.f33899d, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeFloat(this.f33897a);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.f33898c);
        parcel.writeFloat(this.f33899d);
    }
}
