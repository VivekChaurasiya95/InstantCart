package in.swiggy.android.commonapp.search.compose.suggestion;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31796a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f31800f;

    public q(String str, String str2, String str3, int i2, int i3, Function1 function1) {
        str.getClass();
        str2.getClass();
        this.f31796a = str;
        this.b = str2;
        this.f31797c = str3;
        this.f31798d = i2;
        this.f31799e = i3;
        this.f31800f = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f31796a, qVar.f31796a) && Intrinsics.e(this.b, qVar.b) && this.f31797c.equals(qVar.f31797c) && this.f31798d == qVar.f31798d && this.f31799e == qVar.f31799e && this.f31800f.equals(qVar.f31800f);
    }

    public final int hashCode() {
        return this.f31800f.hashCode() + androidx.camera.camera2.internal.l.b(this.f31799e, androidx.camera.camera2.internal.l.b(this.f31798d, defpackage.w.b(defpackage.w.b(this.f31796a.hashCode() * 31, 31, this.b), 31, this.f31797c), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchSuggestionEntityContext(query=", this.f31796a, ", trackingId=", this.b, ", selectedTab=");
        androidx.compose.ui.unit.a.y(sbW, this.f31797c, ", sourcePosition=", this.f31798d, ", adapterPosition=");
        sbW.append(this.f31799e);
        sbW.append(", onSuggestionSubmit=");
        sbW.append(this.f31800f);
        sbW.append(")");
        return sbW.toString();
    }
}
