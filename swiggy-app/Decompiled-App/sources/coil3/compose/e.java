package coil3.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.graphics.painter.c f13476a;
    public final coil3.request.b b;

    public e(androidx.compose.ui.graphics.painter.c cVar, coil3.request.b bVar) {
        this.f13476a = cVar;
        this.b = bVar;
    }

    @Override // coil3.compose.h
    public final androidx.compose.ui.graphics.painter.c a() {
        return this.f13476a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f13476a, eVar.f13476a) && this.b.equals(eVar.b);
    }

    public final int hashCode() {
        androidx.compose.ui.graphics.painter.c cVar = this.f13476a;
        return this.b.hashCode() + ((cVar == null ? 0 : cVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.f13476a + ", result=" + this.b + ")";
    }
}
