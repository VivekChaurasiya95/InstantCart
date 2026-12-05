package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/InstamartPrintPreviewRoute;", "Lin/swiggy/android/compose/screen/host/ComposeHostRoute;", "Companion", "in/swiggy/android/compose/screen/host/a5", "in/swiggy/android/compose/screen/host/b5", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class InstamartPrintPreviewRoute implements ComposeHostRoute {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy[] f33953g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33954a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f33955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f33956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f33958f;

    @NotNull
    public static final b5 Companion = new b5();

    @NotNull
    public static final Parcelable.Creator<InstamartPrintPreviewRoute> CREATOR = new a(11);

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f33953g = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r1(7)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r1(8)), null, null};
    }

    public InstamartPrintPreviewRoute(int i2, String str, String str2, List list, List list2, String str3, String str4) {
        if ((i2 & 1) == 0) {
            this.f33954a = null;
        } else {
            this.f33954a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f33955c = EmptyList.f87280a;
        } else {
            this.f33955c = list;
        }
        if ((i2 & 8) == 0) {
            this.f33956d = EmptyList.f87280a;
        } else {
            this.f33956d = list2;
        }
        if ((i2 & 16) == 0) {
            this.f33957e = null;
        } else {
            this.f33957e = str3;
        }
        if ((i2 & 32) == 0) {
            this.f33958f = androidx.compose.ui.unit.a.g();
        } else {
            this.f33958f = str4;
        }
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getF33958f() {
        return this.f33958f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstamartPrintPreviewRoute)) {
            return false;
        }
        InstamartPrintPreviewRoute instamartPrintPreviewRoute = (InstamartPrintPreviewRoute) obj;
        return Intrinsics.e(this.f33954a, instamartPrintPreviewRoute.f33954a) && Intrinsics.e(this.b, instamartPrintPreviewRoute.b) && Intrinsics.e(this.f33955c, instamartPrintPreviewRoute.f33955c) && Intrinsics.e(this.f33956d, instamartPrintPreviewRoute.f33956d) && Intrinsics.e(this.f33957e, instamartPrintPreviewRoute.f33957e) && Intrinsics.e(this.f33958f, instamartPrintPreviewRoute.f33958f);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: getRequestId, reason: from getter */
    public final String getF33957e() {
        return this.f33957e;
    }

    public final int hashCode() {
        String str = this.f33954a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f33955c), 31, this.f33956d);
        String str3 = this.f33957e;
        return this.f33958f.hashCode() + ((iD + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final ComposeHostRoute r0(String str) {
        str.getClass();
        List list = this.f33955c;
        list.getClass();
        List list2 = this.f33956d;
        list2.getClass();
        String str2 = this.f33958f;
        str2.getClass();
        return new InstamartPrintPreviewRoute(this.f33954a, this.b, list, list2, str, str2);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("InstamartPrintPreviewRoute(storeId=", this.f33954a, ", docIdInFocus=", this.b, ", documents=");
        com.google.android.gms.internal.ads.a.y(sbW, this.f33955c, ", uploadStatuses=", this.f33956d, ", requestId=");
        return androidx.camera.camera2.internal.l.w(sbW, this.f33957e, ", contentKey=", this.f33958f, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f33954a);
        parcel.writeString(this.b);
        Iterator itR = com.swiggy.assure.v1.x0.r(this.f33955c, parcel);
        while (itR.hasNext()) {
            ((DocPreviewRouteItem) itR.next()).writeToParcel(parcel, i2);
        }
        Iterator itR2 = com.swiggy.assure.v1.x0.r(this.f33956d, parcel);
        while (itR2.hasNext()) {
            ((DocUploadStatusRouteItem) itR2.next()).writeToParcel(parcel, i2);
        }
        parcel.writeString(this.f33957e);
        parcel.writeString(this.f33958f);
    }

    public InstamartPrintPreviewRoute(String str, String str2, ArrayList arrayList, List list, int i2) {
        this(str, str2, arrayList, (i2 & 8) != 0 ? EmptyList.f87280a : list, null, androidx.compose.ui.unit.a.g());
    }

    public InstamartPrintPreviewRoute(String str, String str2, List list, List list2, String str3, String str4) {
        list.getClass();
        list2.getClass();
        str4.getClass();
        this.f33954a = str;
        this.b = str2;
        this.f33955c = list;
        this.f33956d = list2;
        this.f33957e = str3;
        this.f33958f = str4;
    }
}
