package in.swiggy.address.ui.map.data;

import defpackage.w;
import in.swiggy.koordinates.core.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28924a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f28925c;

    public c(String str, String str2, e eVar) {
        str.getClass();
        str2.getClass();
        this.f28924a = str;
        this.b = str2;
        this.f28925c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f28924a, cVar.f28924a) && Intrinsics.e(this.b, cVar.b) && this.f28925c.equals(cVar.f28925c);
    }

    public final int hashCode() {
        return this.f28925c.hashCode() + w.b(this.f28924a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = w.w("Tower(id=", this.f28924a, ", name=", this.b, ", latLng=");
        sbW.append(this.f28925c);
        sbW.append(")");
        return sbW.toString();
    }
}
