package in.swiggy.android.widget.instamart.item.component;

import in.swiggy.android.compose.screen.host.o6;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f74001a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f74003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f74004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f74005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f74006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f74007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f74008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p f74009j;

    public r(int i2, int i3, in.swiggy.android.dls.imageloading.e eVar, p pVar, p pVar2, String str, String str2, String str3, List list, Function0 function0) {
        this.f74001a = list;
        this.b = str;
        this.f74002c = str2;
        this.f74003d = function0;
        this.f74004e = eVar;
        this.f74005f = pVar;
        this.f74006g = i2;
        this.f74007h = i3;
        this.f74008i = str3;
        this.f74009j = pVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f74001a, rVar.f74001a) && Intrinsics.e(this.b, rVar.b) && Intrinsics.e(this.f74002c, rVar.f74002c) && this.f74003d.equals(rVar.f74003d) && this.f74004e.equals(rVar.f74004e) && Intrinsics.e(this.f74005f, rVar.f74005f) && this.f74006g == rVar.f74006g && this.f74007h == rVar.f74007h && Intrinsics.e(this.f74008i, rVar.f74008i) && Intrinsics.e(this.f74009j, rVar.f74009j);
    }

    public final int hashCode() {
        List list = this.f74001a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f74002c;
        int iA = o6.a(androidx.activity.a.e(this.f74003d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.f74004e);
        p pVar = this.f74005f;
        int iB = androidx.camera.camera2.internal.l.b(this.f74007h, androidx.camera.camera2.internal.l.b(this.f74006g, (iA + (pVar == null ? 0 : pVar.hashCode())) * 31, 31), 31);
        String str3 = this.f74008i;
        int iHashCode3 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        p pVar2 = this.f74009j;
        return iHashCode3 + (pVar2 != null ? pVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("MultiCategoryYGTIItemDataModel(imageData=", ", title=", this.b, this.f74001a, ", subTitle=");
        sbK.append(this.f74002c);
        sbK.append(", onItemClick=");
        sbK.append(this.f74003d);
        sbK.append(", backgroundImageData=");
        sbK.append(this.f74004e);
        sbK.append(", borderGradient=");
        sbK.append(this.f74005f);
        sbK.append(", dimensionWidth=");
        androidx.camera.camera2.internal.l.B(this.f74006g, this.f74007h, ", dimensionHeight=", ", backgroundColor=", sbK);
        sbK.append(this.f74008i);
        sbK.append(", backgroundGradient=");
        sbK.append(this.f74009j);
        sbK.append(")");
        return sbK.toString();
    }
}
