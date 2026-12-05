package in.swiggy.android.track.v4.data.toolbarwidget.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66682a;
    public final in.swiggy.android.tejas.commons.gradient.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f66685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f66686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f66687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f66688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f66689i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f66690j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f66691k;

    public d(String str, in.swiggy.android.tejas.commons.gradient.b bVar, String str2, String str3, boolean z, b bVar2, List list, String str4, a aVar, ArrayList arrayList, String str5) {
        list.getClass();
        this.f66682a = str;
        this.b = bVar;
        this.f66683c = str2;
        this.f66684d = str3;
        this.f66685e = z;
        this.f66686f = bVar2;
        this.f66687g = list;
        this.f66688h = str4;
        this.f66689i = aVar;
        this.f66690j = arrayList;
        this.f66691k = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f66682a, dVar.f66682a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f66683c, dVar.f66683c) && Intrinsics.e(this.f66684d, dVar.f66684d) && this.f66685e == dVar.f66685e && this.f66686f.equals(dVar.f66686f) && Intrinsics.e(this.f66687g, dVar.f66687g) && Intrinsics.e(this.f66688h, dVar.f66688h) && this.f66689i.equals(dVar.f66689i) && this.f66690j.equals(dVar.f66690j) && Intrinsics.e(this.f66691k, dVar.f66691k);
    }

    public final int hashCode() {
        String str = this.f66682a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        in.swiggy.android.tejas.commons.gradient.b bVar = this.b;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str2 = this.f66683c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f66684d;
        int iD = l.d((this.f66686f.hashCode() + w.c((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f66685e)) * 31, 31, this.f66687g);
        String str4 = this.f66688h;
        int iC = androidx.activity.a.c(this.f66690j, (this.f66689i.hashCode() + ((iD + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31, 31);
        String str5 = this.f66691k;
        return iC + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackToolbarWidgetData(statusBarColor=");
        sb.append(this.f66682a);
        sb.append(", toolbarGradient=");
        sb.append(this.b);
        sb.append(", toolbarTitle=");
        androidx.compose.ui.unit.a.z(sb, this.f66683c, ", toolbarSubtitle=", this.f66684d, ", isDarkThemeEnabled=");
        sb.append(this.f66685e);
        sb.append(", hamburgerMenu=");
        sb.append(this.f66686f);
        sb.append(", availableOrderIds=");
        androidx.activity.a.B(sb, this.f66687g, ", orderId=", this.f66688h, ", toolTip=");
        sb.append(this.f66689i);
        sb.append(", liveOrders=");
        sb.append(this.f66690j);
        sb.append(", headerImageUrl=");
        return l.v(sb, this.f66691k, ")");
    }
}
