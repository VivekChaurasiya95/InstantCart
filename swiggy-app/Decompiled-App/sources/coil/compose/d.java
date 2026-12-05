package coil.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.graphics.painter.c f13086a;
    public final coil.request.e b;

    public d(androidx.compose.ui.graphics.painter.c cVar, coil.request.e eVar) {
        this.f13086a = cVar;
        this.b = eVar;
    }

    @Override // coil.compose.g
    public final androidx.compose.ui.graphics.painter.c a() {
        return this.f13086a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f13086a, dVar.f13086a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        androidx.compose.ui.graphics.painter.c cVar = this.f13086a;
        return this.b.hashCode() + ((cVar == null ? 0 : cVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.f13086a + ", result=" + this.b + ')';
    }
}
