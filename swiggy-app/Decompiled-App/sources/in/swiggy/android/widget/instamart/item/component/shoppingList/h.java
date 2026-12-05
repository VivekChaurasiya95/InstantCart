package in.swiggy.android.widget.instamart.item.component.shoppingList;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.widget.instamart.item.component.p;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f74091a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f74093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f74094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f74095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f74096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f74097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f74098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f74099j;

    public h(int i2, int i3, in.swiggy.android.dls.imageloading.e eVar, p pVar, p pVar2, String str, String str2, String str3, List list, Function0 function0) {
        this.f74091a = list;
        this.b = str;
        this.f74092c = str2;
        this.f74093d = eVar;
        this.f74094e = function0;
        this.f74095f = str3;
        this.f74096g = pVar;
        this.f74097h = pVar2;
        this.f74098i = i2;
        this.f74099j = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f74091a, hVar.f74091a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f74092c, hVar.f74092c) && Intrinsics.e(this.f74093d, hVar.f74093d) && this.f74094e.equals(hVar.f74094e) && Intrinsics.e(this.f74095f, hVar.f74095f) && Intrinsics.e(this.f74096g, hVar.f74096g) && Intrinsics.e(this.f74097h, hVar.f74097h) && this.f74098i == hVar.f74098i && this.f74099j == hVar.f74099j;
    }

    public final int hashCode() {
        List list = this.f74091a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f74092c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f74093d;
        int iE = androidx.activity.a.e(this.f74094e, (iHashCode3 + (eVar == null ? 0 : eVar.hashCode())) * 31, 31);
        String str3 = this.f74095f;
        int iHashCode4 = (iE + (str3 == null ? 0 : str3.hashCode())) * 31;
        p pVar = this.f74096g;
        int iHashCode5 = (iHashCode4 + (pVar == null ? 0 : pVar.hashCode())) * 31;
        p pVar2 = this.f74097h;
        return Integer.hashCode(this.f74099j) + l.b(this.f74098i, (iHashCode5 + (pVar2 != null ? pVar2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("MultiCategoryYmalItemDataModel(imageData=", ", title=", this.b, this.f74091a, ", subTitle=");
        sbK.append(this.f74092c);
        sbK.append(", themeImageData=");
        sbK.append(this.f74093d);
        sbK.append(", onItemClick=");
        sbK.append(this.f74094e);
        sbK.append(", backgroundColor=");
        sbK.append(this.f74095f);
        sbK.append(", backgroundGradient=");
        sbK.append(this.f74096g);
        sbK.append(", borderGradient=");
        sbK.append(this.f74097h);
        sbK.append(", dimensionWidth=");
        return androidx.compose.ui.unit.a.h(this.f74098i, this.f74099j, ", dimensionHeight=", ")", sbK);
    }
}
