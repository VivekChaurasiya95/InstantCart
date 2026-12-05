package coil.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.graphics.painter.c f13087a;

    public e(androidx.compose.ui.graphics.painter.c cVar) {
        this.f13087a = cVar;
    }

    @Override // coil.compose.g
    public final androidx.compose.ui.graphics.painter.c a() {
        return this.f13087a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f13087a, ((e) obj).f13087a);
    }

    public final int hashCode() {
        androidx.compose.ui.graphics.painter.c cVar = this.f13087a;
        if (cVar == null) {
            return 0;
        }
        return cVar.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.f13087a + ')';
    }
}
