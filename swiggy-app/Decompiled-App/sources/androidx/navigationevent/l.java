package androidx.navigationevent;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f11273a;
    public final int b;

    public l(b bVar, int i2) {
        bVar.getClass();
        this.f11273a = bVar;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return this.b == lVar.b && Intrinsics.e(this.f11273a, lVar.f11273a);
    }

    public final int hashCode() {
        return this.f11273a.hashCode() + (this.b * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InProgress(latestEvent=");
        sb.append(this.f11273a);
        sb.append(", direction=");
        return w.o(sb, this.b, ')');
    }
}
