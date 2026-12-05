package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/InstamartPrintUploadRoute;", "Lin/swiggy/android/compose/screen/host/ComposeHostRoute;", "Companion", "in/swiggy/android/compose/screen/host/c5", "in/swiggy/android/compose/screen/host/d5", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class InstamartPrintUploadRoute implements ComposeHostRoute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33960a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f33961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f33964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f33965g;

    @NotNull
    public static final d5 Companion = new d5();

    @NotNull
    public static final Parcelable.Creator<InstamartPrintUploadRoute> CREATOR = new a(12);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy[] f33959h = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new r1(9)), null, null, null, null};

    public /* synthetic */ InstamartPrintUploadRoute(int i2, String str, String str2, String str3, String str4, List list, boolean z, boolean z2) {
        if ((i2 & 1) == 0) {
            this.f33960a = null;
        } else {
            this.f33960a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f33961c = null;
        } else {
            this.f33961c = list;
        }
        if ((i2 & 8) == 0) {
            this.f33962d = false;
        } else {
            this.f33962d = z;
        }
        if ((i2 & 16) == 0) {
            this.f33963e = false;
        } else {
            this.f33963e = z2;
        }
        if ((i2 & 32) == 0) {
            this.f33964f = null;
        } else {
            this.f33964f = str3;
        }
        if ((i2 & 64) == 0) {
            this.f33965g = androidx.compose.ui.unit.a.g();
        } else {
            this.f33965g = str4;
        }
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getF34584d() {
        return this.f33965g;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstamartPrintUploadRoute)) {
            return false;
        }
        InstamartPrintUploadRoute instamartPrintUploadRoute = (InstamartPrintUploadRoute) obj;
        return Intrinsics.e(this.f33960a, instamartPrintUploadRoute.f33960a) && Intrinsics.e(this.b, instamartPrintUploadRoute.b) && Intrinsics.e(this.f33961c, instamartPrintUploadRoute.f33961c) && this.f33962d == instamartPrintUploadRoute.f33962d && this.f33963e == instamartPrintUploadRoute.f33963e && Intrinsics.e(this.f33964f, instamartPrintUploadRoute.f33964f) && Intrinsics.e(this.f33965g, instamartPrintUploadRoute.f33965g);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: getRequestId, reason: from getter */
    public final String getF34583c() {
        return this.f33964f;
    }

    public final int hashCode() {
        String str = this.f33960a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f33961c;
        int iC = defpackage.w.c(defpackage.w.c((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31, 31, this.f33962d), 31, this.f33963e);
        String str3 = this.f33964f;
        return this.f33965g.hashCode() + ((iC + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final ComposeHostRoute r0(String str) {
        str.getClass();
        String str2 = this.f33965g;
        str2.getClass();
        return new InstamartPrintUploadRoute(this.f33960a, this.b, this.f33961c, this.f33962d, this.f33963e, str, str2);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("InstamartPrintUploadRoute(screenName=", this.f33960a, ", storeId=", this.b, ", sharedFileUris=");
        sbW.append(this.f33961c);
        sbW.append(", isFromShare=");
        sbW.append(this.f33962d);
        sbW.append(", isAddDocumentsFlow=");
        androidx.compose.ui.unit.a.B(sbW, this.f33963e, ", requestId=", this.f33964f, ", contentKey=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f33965g, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f33960a);
        parcel.writeString(this.b);
        parcel.writeStringList(this.f33961c);
        parcel.writeInt(this.f33962d ? 1 : 0);
        parcel.writeInt(this.f33963e ? 1 : 0);
        parcel.writeString(this.f33964f);
        parcel.writeString(this.f33965g);
    }

    public InstamartPrintUploadRoute(String str, String str2, List list, boolean z, boolean z2, String str3, String str4) {
        str4.getClass();
        this.f33960a = str;
        this.b = str2;
        this.f33961c = list;
        this.f33962d = z;
        this.f33963e = z2;
        this.f33964f = str3;
        this.f33965g = str4;
    }

    public /* synthetic */ InstamartPrintUploadRoute(int i2, String str, String str2, ArrayList arrayList, boolean z) {
        this(str, str2, (i2 & 4) != 0 ? null : arrayList, (i2 & 8) != 0 ? false : z, false, null, androidx.compose.ui.unit.a.g());
    }
}
