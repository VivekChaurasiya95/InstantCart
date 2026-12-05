package in.swiggy.dls.do_component_kit.toptoolbarwidget.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83247a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f83248c;

    public d(String str, String str2, a aVar) {
        str.getClass();
        str2.getClass();
        this.f83247a = str;
        this.b = str2;
        this.f83248c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f83247a, dVar.f83247a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f83248c, dVar.f83248c);
    }

    public final int hashCode() {
        int iB = w.b(this.f83247a.hashCode() * 31, 31, this.b);
        a aVar = this.f83248c;
        return (iB + (aVar == null ? 0 : aVar.hashCode())) * 31;
    }

    public final String toString() {
        StringBuilder sbW = w.w("TopToolbarItem(id=", this.f83247a, ", label=", this.b, ", icon=");
        sbW.append(this.f83248c);
        sbW.append(", cta=null)");
        return sbW.toString();
    }
}
