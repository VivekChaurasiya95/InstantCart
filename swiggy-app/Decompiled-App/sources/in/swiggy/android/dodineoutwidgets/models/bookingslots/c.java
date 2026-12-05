package in.swiggy.android.dodineoutwidgets.models.bookingslots;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46632a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f46633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f46634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f46635e;

    public c(String str, b bVar, b bVar2, j jVar, j jVar2) {
        str.getClass();
        this.f46632a = str;
        this.b = bVar;
        this.f46633c = bVar2;
        this.f46634d = jVar;
        this.f46635e = jVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f46632a, cVar.f46632a) && this.b.equals(cVar.b) && Intrinsics.e(this.f46633c, cVar.f46633c) && Intrinsics.e(this.f46634d, cVar.f46634d) && Intrinsics.e(this.f46635e, cVar.f46635e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f46632a.hashCode() * 31)) * 31;
        b bVar = this.f46633c;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        Function0 function0 = this.f46634d;
        int iHashCode3 = (iHashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0 function1 = this.f46635e;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DineoutBookingSlotUI(id=");
        sb.append(this.f46632a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", subtitle=");
        sb.append(this.f46633c);
        sb.append(", onClick=");
        sb.append(this.f46634d);
        sb.append(", onImpression=");
        return x0.o(sb, this.f46635e, ")");
    }
}
