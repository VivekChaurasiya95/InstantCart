package in.swiggy.android.mndutils.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/mndutils/datamodel/ValueSaverToolTipAssetUrls;", "Landroid/os/Parcelable;", "Companion", "in/swiggy/android/mndutils/datamodel/h", "in/swiggy/android/mndutils/datamodel/i", "mndutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class ValueSaverToolTipAssetUrls implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57114a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f57116d;

    @NotNull
    public static final i Companion = new i();

    @NotNull
    public static final Parcelable.Creator<ValueSaverToolTipAssetUrls> CREATOR = new com.google.android.material.internal.e(21);

    public /* synthetic */ ValueSaverToolTipAssetUrls(int i2, String str, String str2, String str3, String str4) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, h.f57121a.getDescriptor());
            throw null;
        }
        this.f57114a = str;
        this.b = str2;
        this.f57115c = str3;
        this.f57116d = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ValueSaverToolTipAssetUrls)) {
            return false;
        }
        ValueSaverToolTipAssetUrls valueSaverToolTipAssetUrls = (ValueSaverToolTipAssetUrls) obj;
        return Intrinsics.e(this.f57114a, valueSaverToolTipAssetUrls.f57114a) && Intrinsics.e(this.b, valueSaverToolTipAssetUrls.b) && Intrinsics.e(this.f57115c, valueSaverToolTipAssetUrls.f57115c) && Intrinsics.e(this.f57116d, valueSaverToolTipAssetUrls.f57116d);
    }

    public final int hashCode() {
        return this.f57116d.hashCode() + w.b(w.b(this.f57114a.hashCode() * 31, 31, this.b), 31, this.f57115c);
    }

    public final String toString() {
        return l.w(w.w("ValueSaverToolTipAssetUrls(backgroundOne=", this.f57114a, ", logoOne=", this.b, ", backgroundOneBlack="), this.f57115c, ", logoOneBlack=", this.f57116d, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f57114a);
        parcel.writeString(this.b);
        parcel.writeString(this.f57115c);
        parcel.writeString(this.f57116d);
    }

    public ValueSaverToolTipAssetUrls(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f57114a = str;
        this.b = str2;
        this.f57115c = str3;
        this.f57116d = str4;
    }
}
