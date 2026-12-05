package in.swiggy.android.notificationkit.utils;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60448a;
    public final List b;

    public d(String str, List list) {
        str.getClass();
        list.getClass();
        this.f60448a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f60448a, dVar.f60448a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f60448a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("SystemPropertyRule(name=", this.f60448a, ", values=", this.b, ")");
    }
}
