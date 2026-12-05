package in.swiggy.android.widget.p003super.savings.compose;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f78770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f78771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f78772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f78773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f78774j;

    public b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        a.w(str2, str3, str4, str5, str6);
        str7.getClass();
        str8.getClass();
        this.f78767c = str;
        this.f78768d = str2;
        this.f78769e = str3;
        this.f78770f = str4;
        this.f78771g = str5;
        this.f78772h = str6;
        this.f78773i = str7;
        this.f78774j = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f78767c, bVar.f78767c) && Intrinsics.e(this.f78768d, bVar.f78768d) && Intrinsics.e(this.f78769e, bVar.f78769e) && Intrinsics.e(this.f78770f, bVar.f78770f) && Intrinsics.e(this.f78771g, bVar.f78771g) && Intrinsics.e(this.f78772h, bVar.f78772h) && Intrinsics.e(this.f78773i, bVar.f78773i) && Intrinsics.e(this.f78774j, bVar.f78774j);
    }

    public final int hashCode() {
        return this.f78774j.hashCode() + w.b(w.b(w.b(w.b(w.b(w.b(this.f78767c.hashCode() * 31, 31, this.f78768d), 31, this.f78769e), 31, this.f78770f), 31, this.f78771g), 31, this.f78772h), 31, this.f78773i);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78767c;
    }

    public final String toString() {
        StringBuilder sbW = w.w("SuperPlanValidityUIItem(id=", this.f78767c, ", superStatus=", this.f78768d, ", validityMessage=");
        a.z(sbW, this.f78769e, ", backgroundColor=", this.f78770f, ", textColor=");
        a.z(sbW, this.f78771g, ", alignment=", this.f78772h, ", superStatusTextColor=");
        return l.w(sbW, this.f78773i, ", superStatusBackgroundColor=", this.f78774j, ")");
    }
}
