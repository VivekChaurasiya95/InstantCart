package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/DocPreviewRouteItem;", "Landroid/os/Parcelable;", "Companion", "in/swiggy/android/compose/screen/host/k3", "in/swiggy/android/compose/screen/host/l3", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class DocPreviewRouteItem implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33906a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f33907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f33910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f33911g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f33912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f33913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f33914j;

    @NotNull
    public static final l3 Companion = new l3();

    @NotNull
    public static final Parcelable.Creator<DocPreviewRouteItem> CREATOR = new a(4);

    public /* synthetic */ DocPreviewRouteItem(int i2, int i3, int i4, long j2, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        if (47 != (i2 & 47)) {
            kotlinx.serialization.internal.a2.b(i2, 47, k3.f35153a.getDescriptor());
            throw null;
        }
        this.f33906a = str;
        this.b = str2;
        this.f33907c = j2;
        this.f33908d = str3;
        if ((i2 & 16) == 0) {
            this.f33909e = null;
        } else {
            this.f33909e = str4;
        }
        this.f33910f = i3;
        if ((i2 & 64) == 0) {
            this.f33911g = 1;
        } else {
            this.f33911g = i4;
        }
        if ((i2 & 128) == 0) {
            this.f33912h = null;
        } else {
            this.f33912h = str5;
        }
        if ((i2 & 256) == 0) {
            this.f33913i = null;
        } else {
            this.f33913i = str6;
        }
        if ((i2 & 512) == 0) {
            this.f33914j = false;
        } else {
            this.f33914j = z;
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
        if (!(obj instanceof DocPreviewRouteItem)) {
            return false;
        }
        DocPreviewRouteItem docPreviewRouteItem = (DocPreviewRouteItem) obj;
        return Intrinsics.e(this.f33906a, docPreviewRouteItem.f33906a) && Intrinsics.e(this.b, docPreviewRouteItem.b) && this.f33907c == docPreviewRouteItem.f33907c && Intrinsics.e(this.f33908d, docPreviewRouteItem.f33908d) && Intrinsics.e(this.f33909e, docPreviewRouteItem.f33909e) && this.f33910f == docPreviewRouteItem.f33910f && this.f33911g == docPreviewRouteItem.f33911g && Intrinsics.e(this.f33912h, docPreviewRouteItem.f33912h) && Intrinsics.e(this.f33913i, docPreviewRouteItem.f33913i) && this.f33914j == docPreviewRouteItem.f33914j;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.c(defpackage.w.b(this.f33906a.hashCode() * 31, 31, this.b), 31, this.f33907c), 31, this.f33908d);
        String str = this.f33909e;
        int iB2 = androidx.camera.camera2.internal.l.b(this.f33911g, androidx.camera.camera2.internal.l.b(this.f33910f, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.f33912h;
        int iHashCode = (iB2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f33913i;
        return Boolean.hashCode(this.f33914j) + ((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("DocPreviewRouteItem(docId=", this.f33906a, ", name=", this.b, ", size=");
        sbW.append(this.f33907c);
        sbW.append(", type=");
        sbW.append(this.f33908d);
        sbW.append(", thumbnailPath=");
        sbW.append(this.f33909e);
        sbW.append(", pageCount=");
        sbW.append(this.f33910f);
        sbW.append(", copies=");
        sbW.append(this.f33911g);
        sbW.append(", orientation=");
        sbW.append(this.f33912h);
        sbW.append(", printColor=");
        sbW.append(this.f33913i);
        sbW.append(", printBothSides=");
        sbW.append(this.f33914j);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f33906a);
        parcel.writeString(this.b);
        parcel.writeLong(this.f33907c);
        parcel.writeString(this.f33908d);
        parcel.writeString(this.f33909e);
        parcel.writeInt(this.f33910f);
        parcel.writeInt(this.f33911g);
        parcel.writeString(this.f33912h);
        parcel.writeString(this.f33913i);
        parcel.writeInt(this.f33914j ? 1 : 0);
    }

    public DocPreviewRouteItem(int i2, int i3, long j2, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f33906a = str;
        this.b = str2;
        this.f33907c = j2;
        this.f33908d = str3;
        this.f33909e = str4;
        this.f33910f = i2;
        this.f33911g = i3;
        this.f33912h = str5;
        this.f33913i = str6;
        this.f33914j = z;
    }
}
