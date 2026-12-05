package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class re implements we {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35522a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xe f35524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f35525e;

    /* JADX WARN: Multi-variable type inference failed */
    public re(String str, List list, boolean z) {
        list.getClass();
        this.f35522a = str;
        this.b = list;
        this.f35523c = z;
        this.f35524d = (xe) list.get(!z ? 1 : 0);
        this.f35525e = z ? list.subList(1, 3) : kotlin.collections.a0.j(list.get(0), list.get(2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof re)) {
            return false;
        }
        re reVar = (re) obj;
        return this.f35522a.equals(reVar.f35522a) && Intrinsics.e(this.b, reVar.b) && this.f35523c == reVar.f35523c;
    }

    @Override // in.swiggy.android.compose.screen.host.we
    public final String getKey() {
        return this.f35522a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35523c) + androidx.camera.camera2.internal.l.d(this.f35522a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return defpackage.w.q(androidx.appcompat.widget.a1.q("A(key=", this.f35522a, ", items=", this.b, ", largeCardOnLeft="), this.f35523c, ")");
    }
}
