package in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83207a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f83208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f83209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f83210e;

    public b(String str, String str2, String str3, Integer num, a aVar) {
        str.getClass();
        str2.getClass();
        this.f83207a = str;
        this.b = str2;
        this.f83208c = str3;
        this.f83209d = num;
        this.f83210e = aVar;
    }

    public static b a(b bVar) {
        String str = bVar.f83207a;
        String str2 = bVar.b;
        String str3 = bVar.f83208c;
        Integer num = bVar.f83209d;
        a aVar = bVar.f83210e;
        bVar.getClass();
        str.getClass();
        str2.getClass();
        return new b(str, str2, str3, num, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f83207a, bVar.f83207a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f83208c, bVar.f83208c) && Intrinsics.e(this.f83209d, bVar.f83209d) && Intrinsics.e(this.f83210e, bVar.f83210e);
    }

    public final int hashCode() {
        int iB = w.b(this.f83207a.hashCode() * 31, 31, this.b);
        String str = this.f83208c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f83209d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        a aVar = this.f83210e;
        return Boolean.hashCode(false) + ((iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CategoryItem(id=", this.f83207a, ", name=", this.b, ", imageUrl=");
        androidx.activity.a.y(this.f83209d, this.f83208c, ", imageResId=", ", cta=", sbW);
        sbW.append(this.f83210e);
        sbW.append(", isSelected=false)");
        return sbW.toString();
    }

    public /* synthetic */ b(String str, String str2, String str3, Integer num, a aVar, int i2) {
        this(str, str2, str3, (i2 & 8) != 0 ? null : num, aVar);
    }
}
