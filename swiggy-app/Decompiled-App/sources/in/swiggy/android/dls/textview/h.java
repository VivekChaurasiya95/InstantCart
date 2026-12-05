package in.swiggy.android.dls.textview;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f45212a;
    public final List b;

    public h(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f45212a = list;
        this.b = list2;
    }

    public final List a() {
        return this.f45212a;
    }

    public final List b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f45212a, hVar.f45212a) && Intrinsics.e(this.b, hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f45212a.hashCode() * 31);
    }

    public final String toString() {
        return "GradientConfig(colors=" + this.f45212a + ", stops=" + this.b + ")";
    }
}
