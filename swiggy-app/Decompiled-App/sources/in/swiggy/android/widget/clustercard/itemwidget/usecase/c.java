package in.swiggy.android.widget.clustercard.itemwidget.usecase;

import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.commons.error.s;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f69419a;
    public final Throwable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f69420c;

    public c(s sVar, Exception exc, Integer num, int i2) {
        sVar = (i2 & 1) != 0 ? null : sVar;
        exc = (i2 & 2) != 0 ? null : exc;
        num = (i2 & 4) != 0 ? null : num;
        this.f69419a = sVar;
        this.b = exc;
        this.f69420c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f69419a, cVar.f69419a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f69420c, cVar.f69420c);
    }

    public final int hashCode() {
        s sVar = this.f69419a;
        int iHashCode = (sVar == null ? 0 : sVar.hashCode()) * 31;
        Throwable th = this.b;
        int iHashCode2 = (iHashCode + (th == null ? 0 : th.hashCode())) * 31;
        Integer num = this.f69420c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failure(error=");
        sb.append(this.f69419a);
        sb.append(", throwable=");
        sb.append(this.b);
        sb.append(", httpStatusCode=");
        return a1.l(sb, this.f69420c, ")");
    }
}
