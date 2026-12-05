package in.swiggy.android.widget.instamart.item.component.shoppingList;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.widget.instamart.item.component.p;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f74079a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f74081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f74082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f74083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f74084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f74085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f74086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f74087j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f74088k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p f74089l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f74090m;

    public g(List list, String str, String str2, String str3, Function0 function0, in.swiggy.android.dls.imageloading.e eVar, p pVar, int i2, int i3, b bVar, String str4, p pVar2, boolean z) {
        this.f74079a = list;
        this.b = str;
        this.f74080c = str2;
        this.f74081d = str3;
        this.f74082e = function0;
        this.f74083f = eVar;
        this.f74084g = pVar;
        this.f74085h = i2;
        this.f74086i = i3;
        this.f74087j = bVar;
        this.f74088k = str4;
        this.f74089l = pVar2;
        this.f74090m = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f74079a, gVar.f74079a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f74080c, gVar.f74080c) && Intrinsics.e(this.f74081d, gVar.f74081d) && this.f74082e.equals(gVar.f74082e) && this.f74083f.equals(gVar.f74083f) && Intrinsics.e(this.f74084g, gVar.f74084g) && this.f74085h == gVar.f74085h && this.f74086i == gVar.f74086i && Intrinsics.e(this.f74087j, gVar.f74087j) && Intrinsics.e(this.f74088k, gVar.f74088k) && Intrinsics.e(this.f74089l, gVar.f74089l) && this.f74090m == gVar.f74090m;
    }

    public final int hashCode() {
        List list = this.f74079a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f74080c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f74081d;
        int iA = o6.a(androidx.activity.a.e(this.f74082e, (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31, this.f74083f);
        p pVar = this.f74084g;
        int iB = l.b(this.f74086i, l.b(this.f74085h, (iA + (pVar == null ? 0 : pVar.hashCode())) * 31, 31), 31);
        b bVar = this.f74087j;
        int iHashCode4 = (iB + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str4 = this.f74088k;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        p pVar2 = this.f74089l;
        return Boolean.hashCode(this.f74090m) + ((iHashCode5 + (pVar2 != null ? pVar2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("MultiCategoryShoppingListItemDataModel(imageData=", ", title=", this.b, this.f74079a, ", subTitle=");
        androidx.compose.ui.unit.a.z(sbK, this.f74080c, ", cta=", this.f74081d, ", onItemClick=");
        sbK.append(this.f74082e);
        sbK.append(", backgroundImageData=");
        sbK.append(this.f74083f);
        sbK.append(", borderGradient=");
        sbK.append(this.f74084g);
        sbK.append(", dimensionWidth=");
        sbK.append(this.f74085h);
        sbK.append(", dimensionHeight=");
        sbK.append(this.f74086i);
        sbK.append(", animationConfig=");
        sbK.append(this.f74087j);
        sbK.append(", backgroundColor=");
        sbK.append(this.f74088k);
        sbK.append(", backgroundGradient=");
        sbK.append(this.f74089l);
        sbK.append(", isAnimationDisabled=");
        return w.q(sbK, this.f74090m, ")");
    }
}
