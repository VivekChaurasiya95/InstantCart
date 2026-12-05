package in.swiggy.android.widget.delivery.rating.compose.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f70240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f70241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f70242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f70243i;

    public d(String str, String str2, String str3, in.swiggy.android.dls.imageloading.a aVar, int i2, List list, int i3) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f70237c = str;
        this.f70238d = str2;
        this.f70239e = str3;
        this.f70240f = aVar;
        this.f70241g = i2;
        this.f70242h = list;
        this.f70243i = i3;
    }

    public static d n(d dVar, int i2, ArrayList arrayList, int i3) {
        String str = dVar.f70237c;
        String str2 = dVar.f70238d;
        String str3 = dVar.f70239e;
        in.swiggy.android.dls.imageloading.a aVar = dVar.f70240f;
        if ((i3 & 16) != 0) {
            i2 = dVar.f70241g;
        }
        int i4 = dVar.f70243i;
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new d(str, str2, str3, aVar, i2, arrayList, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f70237c, dVar.f70237c) && Intrinsics.e(this.f70238d, dVar.f70238d) && Intrinsics.e(this.f70239e, dVar.f70239e) && Intrinsics.e(this.f70240f, dVar.f70240f) && this.f70241g == dVar.f70241g && Intrinsics.e(this.f70242h, dVar.f70242h) && this.f70243i == dVar.f70243i;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f70237c.hashCode() * 31, 31, this.f70238d), 31, this.f70239e);
        in.swiggy.android.dls.imageloading.a aVar = this.f70240f;
        return Integer.hashCode(this.f70243i) + l.d(l.b(this.f70241g, (iB + (aVar == null ? 0 : aVar.hashCode())) * 31, 31), 31, this.f70242h);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "delivery_rating";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f70237c;
    }

    public final String toString() {
        StringBuilder sbW = w.w("DeliveryRatingUiItem(id=", this.f70237c, ", title=", this.f70238d, ", assetId=");
        sbW.append(this.f70239e);
        sbW.append(", imageBuilder=");
        sbW.append(this.f70240f);
        sbW.append(", rating=");
        sbW.append(this.f70241g);
        sbW.append(", dispositions=");
        sbW.append(this.f70242h);
        sbW.append(", bottomCornerRadiusDp=");
        return l.r(sbW, this.f70243i, ")");
    }
}
