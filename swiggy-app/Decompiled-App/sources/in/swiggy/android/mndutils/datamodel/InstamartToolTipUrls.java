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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/mndutils/datamodel/InstamartToolTipUrls;", "Landroid/os/Parcelable;", "Companion", "in/swiggy/android/mndutils/datamodel/a", "in/swiggy/android/mndutils/datamodel/b", "mndutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class InstamartToolTipUrls implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57095a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f57097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f57098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f57099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f57100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f57101h;

    @NotNull
    public static final b Companion = new b();

    @NotNull
    public static final Parcelable.Creator<InstamartToolTipUrls> CREATOR = new com.google.android.material.internal.f(19);

    public /* synthetic */ InstamartToolTipUrls(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, a.f57117a.getDescriptor());
            throw null;
        }
        this.f57095a = str;
        this.b = str2;
        this.f57096c = str3;
        this.f57097d = str4;
        if ((i2 & 16) == 0) {
            this.f57098e = "";
        } else {
            this.f57098e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f57099f = "";
        } else {
            this.f57099f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f57100g = "";
        } else {
            this.f57100g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f57101h = "";
        } else {
            this.f57101h = str8;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstamartToolTipUrls)) {
            return false;
        }
        InstamartToolTipUrls instamartToolTipUrls = (InstamartToolTipUrls) obj;
        return Intrinsics.e(this.f57095a, instamartToolTipUrls.f57095a) && Intrinsics.e(this.b, instamartToolTipUrls.b) && Intrinsics.e(this.f57096c, instamartToolTipUrls.f57096c) && Intrinsics.e(this.f57097d, instamartToolTipUrls.f57097d) && Intrinsics.e(this.f57098e, instamartToolTipUrls.f57098e) && Intrinsics.e(this.f57099f, instamartToolTipUrls.f57099f) && Intrinsics.e(this.f57100g, instamartToolTipUrls.f57100g) && Intrinsics.e(this.f57101h, instamartToolTipUrls.f57101h);
    }

    public final int hashCode() {
        return this.f57101h.hashCode() + w.b(w.b(w.b(w.b(w.b(w.b(this.f57095a.hashCode() * 31, 31, this.b), 31, this.f57096c), 31, this.f57097d), 31, this.f57098e), 31, this.f57099f), 31, this.f57100g);
    }

    public final String toString() {
        StringBuilder sbW = w.w("InstamartToolTipUrls(handpicked=", this.f57095a, ", gourmet=", this.b, ", maxsaverr=");
        androidx.compose.ui.unit.a.z(sbW, this.f57096c, ", instarush=", this.f57097d, ", re_x_preselect_awareness=");
        androidx.compose.ui.unit.a.z(sbW, this.f57098e, ", re_x_preselect_interaction=", this.f57099f, ", switch_background=");
        return l.w(sbW, this.f57100g, ", switch_logo=", this.f57101h, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f57095a);
        parcel.writeString(this.b);
        parcel.writeString(this.f57096c);
        parcel.writeString(this.f57097d);
        parcel.writeString(this.f57098e);
        parcel.writeString(this.f57099f);
        parcel.writeString(this.f57100g);
        parcel.writeString(this.f57101h);
    }

    public InstamartToolTipUrls(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        androidx.compose.ui.unit.a.u(str6, str7, str8);
        this.f57095a = str;
        this.b = str2;
        this.f57096c = str3;
        this.f57097d = str4;
        this.f57098e = str5;
        this.f57099f = str6;
        this.f57100g = str7;
        this.f57101h = str8;
    }
}
