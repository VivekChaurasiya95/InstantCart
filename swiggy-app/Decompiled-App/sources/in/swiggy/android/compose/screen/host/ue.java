package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class ue implements we {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35731a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xe f35733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f35734e;

    public ue(String str, List list, boolean z) {
        list.getClass();
        this.f35731a = str;
        this.b = list;
        this.f35732c = z;
        this.f35733d = (xe) CollectionsKt.U(list);
        this.f35734e = CollectionsKt.P(list, 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ue)) {
            return false;
        }
        ue ueVar = (ue) obj;
        return this.f35731a.equals(ueVar.f35731a) && Intrinsics.e(this.b, ueVar.b) && this.f35732c == ueVar.f35732c;
    }

    @Override // in.swiggy.android.compose.screen.host.we
    public final String getKey() {
        return this.f35731a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35732c) + androidx.camera.camera2.internal.l.d(this.f35731a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return defpackage.w.q(androidx.appcompat.widget.a1.q("D(key=", this.f35731a, ", items=", this.b, ", bigCardOnLeft="), this.f35732c, ")");
    }
}
