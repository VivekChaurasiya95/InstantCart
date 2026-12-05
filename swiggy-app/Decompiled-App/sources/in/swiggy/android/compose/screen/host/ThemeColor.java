package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/ThemeColor;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ThemeColor implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ThemeColor> CREATOR = new a(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34603a;

    public ThemeColor(String str) {
        str.getClass();
        this.f34603a = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ThemeColor) && Intrinsics.e(this.f34603a, ((ThemeColor) obj).f34603a);
    }

    public final int hashCode() {
        return this.f34603a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ThemeColor(background=", this.f34603a, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34603a);
    }
}
