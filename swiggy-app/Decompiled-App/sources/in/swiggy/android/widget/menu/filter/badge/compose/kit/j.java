package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75258a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f75260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f75261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f75262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f75263g;

    public j(String str, boolean z, String str2, boolean z2, boolean z3, List list, t tVar) {
        str.getClass();
        str2.getClass();
        this.f75258a = str;
        this.b = z;
        this.f75259c = str2;
        this.f75260d = z2;
        this.f75261e = z3;
        this.f75262f = list;
        this.f75263g = tVar;
    }

    public static j a(j jVar, ArrayList arrayList, t tVar, int i2) {
        String str = jVar.f75258a;
        boolean z = jVar.b;
        String str2 = jVar.f75259c;
        boolean z2 = jVar.f75260d;
        boolean z3 = jVar.f75261e;
        List list = arrayList;
        if ((i2 & 32) != 0) {
            list = jVar.f75262f;
        }
        List list2 = list;
        if ((i2 & 64) != 0) {
            tVar = jVar.f75263g;
        }
        jVar.getClass();
        str.getClass();
        str2.getClass();
        return new j(str, z, str2, z2, z3, list2, tVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f75258a, jVar.f75258a) && this.b == jVar.b && Intrinsics.e(this.f75259c, jVar.f75259c) && this.f75260d == jVar.f75260d && this.f75261e == jVar.f75261e && this.f75262f.equals(jVar.f75262f) && Intrinsics.e(this.f75263g, jVar.f75263g);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(w.c(w.c(w.b(w.c(this.f75258a.hashCode() * 31, 31, this.b), 31, this.f75259c), 31, this.f75260d), 31, this.f75261e), 31, this.f75262f);
        t tVar = this.f75263g;
        return iD + (tVar == null ? 0 : tVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("MenuFilterBadgeUiData(menuTitle=", this.f75258a, ", showMenuTitle=", this.b, ", searchPlaceholder=");
        androidx.compose.ui.unit.a.A(sbR, this.f75259c, ", showSearchBar=", this.f75260d, ", showMicrophoneIcon=");
        com.airbnb.lottie.compose.a.z(sbR, this.f75261e, ", chips=", this.f75262f, ", tooltip=");
        sbR.append(this.f75263g);
        sbR.append(")");
        return sbR.toString();
    }
}
