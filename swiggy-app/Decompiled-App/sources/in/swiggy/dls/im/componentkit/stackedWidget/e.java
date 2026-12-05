package in.swiggy.dls.im.componentkit.stackedWidget;

import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84298a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f84299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f84303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f84304h;

    public e(String str, String str2, in.swiggy.android.dls.imageloading.e eVar, String str3, String str4, String str5, String str6, String str7) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        this.f84298a = str;
        this.b = str2;
        this.f84299c = eVar;
        this.f84300d = str3;
        this.f84301e = str4;
        this.f84302f = str5;
        this.f84303g = str6;
        this.f84304h = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f84298a, eVar.f84298a) && Intrinsics.e(this.b, eVar.b) && this.f84299c.equals(eVar.f84299c) && Intrinsics.e(this.f84300d, eVar.f84300d) && Intrinsics.e(this.f84301e, eVar.f84301e) && Intrinsics.e(this.f84302f, eVar.f84302f) && Intrinsics.e(this.f84303g, eVar.f84303g) && Intrinsics.e(this.f84304h, eVar.f84304h);
    }

    public final int hashCode() {
        return this.f84304h.hashCode() + w.b(w.b(w.b(w.b(o6.a(w.b(this.f84298a.hashCode() * 31, 31, this.b), 31, this.f84299c), 31, this.f84300d), 31, this.f84301e), 31, this.f84302f), 31, this.f84303g);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ThemedImageWithTextBelowTabModel(id=", this.f84298a, ", title=", this.b, ", image=");
        sbW.append(this.f84299c);
        sbW.append(", selectedTextColor=");
        sbW.append(this.f84300d);
        sbW.append(", unselectedTextColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f84301e, ", selectedBgColor=", this.f84302f, ", unselectedBgColor=");
        return androidx.camera.camera2.internal.l.w(sbW, this.f84303g, ", selectedBorderColor=", this.f84304h, ")");
    }
}
