package in.swiggy.android.web.tejas.resources;

import androidx.appcompat.widget.a1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68641a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f68642c;

    public p(String str, List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f68641a = str;
        this.b = list;
        this.f68642c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f68641a, pVar.f68641a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f68642c, pVar.f68642c);
    }

    public final int hashCode() {
        String str = this.f68641a;
        return this.f68642c.hashCode() + androidx.camera.camera2.internal.l.d((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        return a1.m(a1.q("WebResourceResponse(version=", this.f68641a, ", assets=", this.b, ", mapping="), this.f68642c, ")");
    }
}
