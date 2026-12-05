package in.swiggy.android.widget.quick.item.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76525a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final QuickDishDietaryType f76528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f76529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f76530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f76531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f76532i;

    public a(String str, String str2, String str3, String str4, QuickDishDietaryType quickDishDietaryType, boolean z, int i2, int i3, String str5) {
        quickDishDietaryType.getClass();
        str5.getClass();
        this.f76525a = str;
        this.b = str2;
        this.f76526c = str3;
        this.f76527d = str4;
        this.f76528e = quickDishDietaryType;
        this.f76529f = z;
        this.f76530g = i2;
        this.f76531h = i3;
        this.f76532i = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f76525a.equals(aVar.f76525a) && this.b.equals(aVar.b) && this.f76526c.equals(aVar.f76526c) && Intrinsics.e(this.f76527d, aVar.f76527d) && this.f76528e == aVar.f76528e && this.f76529f == aVar.f76529f && this.f76530g == aVar.f76530g && this.f76531h == aVar.f76531h && Intrinsics.e(this.f76532i, aVar.f76532i);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f76525a.hashCode() * 31, 31, this.b), 31, this.f76526c);
        String str = this.f76527d;
        return this.f76532i.hashCode() + androidx.camera.camera2.internal.l.b(this.f76531h, androidx.camera.camera2.internal.l.b(this.f76530g, w.c((this.f76528e.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.f76529f), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("QuickDishUiData(id=", this.f76525a, ", name=", this.b, ", price=");
        androidx.compose.ui.unit.a.z(sbW, this.f76526c, ", strikeThroughPrice=", this.f76527d, ", dietaryType=");
        sbW.append(this.f76528e);
        sbW.append(", isAvailable=");
        sbW.append(this.f76529f);
        sbW.append(", quantity=");
        androidx.camera.camera2.internal.l.B(this.f76530g, this.f76531h, ", maxNameLines=", ", contentDescription=", sbW);
        return androidx.camera.camera2.internal.l.v(sbW, this.f76532i, ")");
    }
}
