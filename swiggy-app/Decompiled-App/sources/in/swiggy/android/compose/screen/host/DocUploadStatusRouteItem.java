package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/DocUploadStatusRouteItem;", "Landroid/os/Parcelable;", "Companion", "in/swiggy/android/compose/screen/host/m3", "in/swiggy/android/compose/screen/host/n3", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class DocUploadStatusRouteItem implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33915a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f33919f;

    @NotNull
    public static final n3 Companion = new n3();

    @NotNull
    public static final Parcelable.Creator<DocUploadStatusRouteItem> CREATOR = new a(5);

    public /* synthetic */ DocUploadStatusRouteItem(String str, String str2, int i2, String str3, boolean z, String str4, String str5) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, m3.f35227a.getDescriptor());
            throw null;
        }
        this.f33915a = str;
        this.b = z;
        if ((i2 & 4) == 0) {
            this.f33916c = null;
        } else {
            this.f33916c = str2;
        }
        if ((i2 & 8) == 0) {
            this.f33917d = null;
        } else {
            this.f33917d = str3;
        }
        if ((i2 & 16) == 0) {
            this.f33918e = null;
        } else {
            this.f33918e = str4;
        }
        if ((i2 & 32) == 0) {
            this.f33919f = null;
        } else {
            this.f33919f = str5;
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
        if (!(obj instanceof DocUploadStatusRouteItem)) {
            return false;
        }
        DocUploadStatusRouteItem docUploadStatusRouteItem = (DocUploadStatusRouteItem) obj;
        return Intrinsics.e(this.f33915a, docUploadStatusRouteItem.f33915a) && this.b == docUploadStatusRouteItem.b && Intrinsics.e(this.f33916c, docUploadStatusRouteItem.f33916c) && Intrinsics.e(this.f33917d, docUploadStatusRouteItem.f33917d) && Intrinsics.e(this.f33918e, docUploadStatusRouteItem.f33918e) && Intrinsics.e(this.f33919f, docUploadStatusRouteItem.f33919f);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(this.f33915a.hashCode() * 31, 31, this.b);
        String str = this.f33916c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33917d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f33918e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f33919f;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("DocUploadStatusRouteItem(fileName=", this.f33915a, ", isSuccess=", this.b, ", errorMessage=");
        androidx.compose.ui.unit.a.z(sbR, this.f33916c, ", docId=", this.f33917d, ", docType=");
        return androidx.camera.camera2.internal.l.w(sbR, this.f33918e, ", errorType=", this.f33919f, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f33915a);
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeString(this.f33916c);
        parcel.writeString(this.f33917d);
        parcel.writeString(this.f33918e);
        parcel.writeString(this.f33919f);
    }

    public DocUploadStatusRouteItem(String str, String str2, String str3, String str4, boolean z, String str5) {
        str.getClass();
        this.f33915a = str;
        this.b = z;
        this.f33916c = str2;
        this.f33917d = str3;
        this.f33918e = str4;
        this.f33919f = str5;
    }
}
