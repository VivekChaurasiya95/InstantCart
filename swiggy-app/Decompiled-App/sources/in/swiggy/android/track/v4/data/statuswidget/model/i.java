package in.swiggy.android.track.v4.data.statuswidget.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66623a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final StatusBodyLayout f66627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f66628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f66629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f66630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RemoteLottieItem f66631j;

    public i(String str, String str2, String str3, String str4, String str5, StatusBodyLayout statusBodyLayout, List list, String str6, b bVar, RemoteLottieItem remoteLottieItem) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        statusBodyLayout.getClass();
        list.getClass();
        this.f66623a = str;
        this.b = str2;
        this.f66624c = str3;
        this.f66625d = str4;
        this.f66626e = str5;
        this.f66627f = statusBodyLayout;
        this.f66628g = list;
        this.f66629h = str6;
        this.f66630i = bVar;
        this.f66631j = remoteLottieItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f66623a, iVar.f66623a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f66624c, iVar.f66624c) && Intrinsics.e(this.f66625d, iVar.f66625d) && Intrinsics.e(this.f66626e, iVar.f66626e) && this.f66627f == iVar.f66627f && Intrinsics.e(this.f66628g, iVar.f66628g) && Intrinsics.e(this.f66629h, iVar.f66629h) && Intrinsics.e(this.f66630i, iVar.f66630i) && Intrinsics.e(this.f66631j, iVar.f66631j);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d((this.f66627f.hashCode() + w.b(w.b(w.b(w.b(this.f66623a.hashCode() * 31, 31, this.b), 31, this.f66624c), 31, this.f66625d), 31, this.f66626e)) * 31, 31, this.f66628g);
        String str = this.f66629h;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        b bVar = this.f66630i;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        RemoteLottieItem remoteLottieItem = this.f66631j;
        return iHashCode2 + (remoteLottieItem != null ? remoteLottieItem.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("StatusCoreSection(statusStartIconId=", this.f66623a, ", statusText=", this.b, ", statusTextColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f66624c, ", titleMessage=", this.f66625d, ", titleMessageColor=");
        sbW.append(this.f66626e);
        sbW.append(", bodyLayout=");
        sbW.append(this.f66627f);
        sbW.append(", bodyMessageList=");
        androidx.activity.a.B(sbW, this.f66628g, ", lottieUrl=", this.f66629h, ", imRatingItems=");
        sbW.append(this.f66630i);
        sbW.append(", collapsedLottieItem=");
        sbW.append(this.f66631j);
        sbW.append(")");
        return sbW.toString();
    }
}
