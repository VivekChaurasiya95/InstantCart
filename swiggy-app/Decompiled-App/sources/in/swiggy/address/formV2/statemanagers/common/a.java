package in.swiggy.address.formV2.statemanagers.common;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27961a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final UpdateSource f27966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.facebook.appevents.ml.g f27967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f27968i;

    public /* synthetic */ a(int i2, int i3, String str, String str2) {
        this((i3 & 1) != 0 ? "" : str, str2, (i3 & 4) != 0 ? null : "Example: Take the first left next to red gate", false, (i3 & 16) != 0, (i3 & 32) != 0 ? 0 : i2, UpdateSource.USER_INPUT, y.f27998a, (i3 & 256) != 0 ? d.f27974a : b.f27970a);
    }

    public static a a(a aVar, String str, String str2, boolean z, boolean z2, UpdateSource updateSource, com.facebook.appevents.ml.g gVar, e eVar, int i2) {
        if ((i2 & 1) != 0) {
            str = aVar.f27961a;
        }
        String str3 = str;
        if ((i2 & 2) != 0) {
            str2 = aVar.b;
        }
        String str4 = str2;
        String str5 = aVar.f27962c;
        if ((i2 & 8) != 0) {
            z = aVar.f27963d;
        }
        boolean z3 = z;
        boolean z4 = (i2 & 16) != 0 ? aVar.f27964e : z2;
        int i3 = aVar.f27965f;
        UpdateSource updateSource2 = (i2 & 64) != 0 ? aVar.f27966g : updateSource;
        com.facebook.appevents.ml.g gVar2 = (i2 & 128) != 0 ? aVar.f27967h : gVar;
        e eVar2 = (i2 & 256) != 0 ? aVar.f27968i : eVar;
        aVar.getClass();
        str3.getClass();
        str4.getClass();
        updateSource2.getClass();
        gVar2.getClass();
        eVar2.getClass();
        return new a(str3, str4, str5, z3, z4, i3, updateSource2, gVar2, eVar2);
    }

    public final String b() {
        return this.f27961a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f27961a, aVar.f27961a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f27962c, aVar.f27962c) && this.f27963d == aVar.f27963d && this.f27964e == aVar.f27964e && this.f27965f == aVar.f27965f && this.f27966g == aVar.f27966g && Intrinsics.e(this.f27967h, aVar.f27967h) && Intrinsics.e(this.f27968i, aVar.f27968i);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f27961a.hashCode() * 31, 31, this.b);
        String str = this.f27962c;
        return this.f27968i.hashCode() + ((this.f27967h.hashCode() + ((this.f27966g.hashCode() + androidx.camera.camera2.internal.l.b(this.f27965f, defpackage.w.c(defpackage.w.c((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f27963d), 31, this.f27964e), 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("FieldState(value=", this.f27961a, ", placeholder=", this.b, ", hintText=");
        androidx.compose.ui.unit.a.A(sbW, this.f27962c, ", isFocused=", this.f27963d, ", isEnabled=");
        com.swiggy.gandalf.widgets.v2.h.C(sbW, this.f27964e, ", charLimit=", this.f27965f, ", updateSource=");
        sbW.append(this.f27966g);
        sbW.append(", validationState=");
        sbW.append(this.f27967h);
        sbW.append(", rhsContent=");
        sbW.append(this.f27968i);
        sbW.append(")");
        return sbW.toString();
    }

    public a(String str, String str2, String str3, boolean z, boolean z2, int i2, UpdateSource updateSource, com.facebook.appevents.ml.g gVar, e eVar) {
        str.getClass();
        updateSource.getClass();
        eVar.getClass();
        this.f27961a = str;
        this.b = str2;
        this.f27962c = str3;
        this.f27963d = z;
        this.f27964e = z2;
        this.f27965f = i2;
        this.f27966g = updateSource;
        this.f27967h = gVar;
        this.f27968i = eVar;
    }
}
