package in.swiggy.localsearch.text;

import androidx.appcompat.widget.a1;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85076a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f85077c;

    public b(String str, float f2, Set set) {
        str.getClass();
        set.getClass();
        this.f85076a = str;
        this.b = f2;
        this.f85077c = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f85076a, bVar.f85076a) && Float.compare(this.b, bVar.b) == 0 && Intrinsics.e(this.f85077c, bVar.f85077c);
    }

    public final int hashCode() {
        return this.f85077c.hashCode() + a1.c(this.b, this.f85076a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Searchable(value=" + this.f85076a + ", weight=" + this.b + ", searchTypes=" + this.f85077c + ')';
    }
}
