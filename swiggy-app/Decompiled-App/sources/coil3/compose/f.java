package coil3.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.graphics.painter.c f13477a;

    public f(androidx.compose.ui.graphics.painter.c cVar) {
        this.f13477a = cVar;
    }

    @Override // coil3.compose.h
    public final androidx.compose.ui.graphics.painter.c a() {
        return this.f13477a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f13477a, ((f) obj).f13477a);
    }

    public final int hashCode() {
        androidx.compose.ui.graphics.painter.c cVar = this.f13477a;
        if (cVar == null) {
            return 0;
        }
        return cVar.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.f13477a + ")";
    }
}
