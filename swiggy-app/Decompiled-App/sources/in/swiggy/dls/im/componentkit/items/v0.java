package in.swiggy.dls.im.componentkit.items;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84177a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f84178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.g f84179d;

    public v0(String str, String str2, in.swiggy.android.commonsui.utils.dls.a aVar, in.swiggy.android.commonsui.utils.dls.g gVar) {
        this.f84177a = str;
        this.b = str2;
        this.f84178c = aVar;
        this.f84179d = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v0) {
            v0 v0Var = (v0) obj;
            return Intrinsics.e(this.f84177a, v0Var.f84177a) && this.b.equals(v0Var.b) && this.f84178c == v0Var.f84178c && this.f84179d == v0Var.f84179d;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f84177a;
        return this.f84179d.hashCode() + ((this.f84178c.hashCode() + defpackage.w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("RxTag(description=", this.f84177a, ", icon=", this.b, ", urlBuilder=");
        sbW.append(this.f84178c);
        sbW.append(", imageLoader=");
        sbW.append(this.f84179d);
        sbW.append(")");
        return sbW.toString();
    }
}
