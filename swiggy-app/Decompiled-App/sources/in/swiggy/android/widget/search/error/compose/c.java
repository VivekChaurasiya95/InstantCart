package in.swiggy.android.widget.search.error.compose;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78121a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f78122c;

    public c(String str, a aVar, Function0 function0) {
        this.f78121a = str;
        this.b = aVar;
        this.f78122c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f78121a.equals(cVar.f78121a) && this.b.equals(cVar.b) && this.f78122c.equals(cVar.f78122c);
    }

    public final int hashCode() {
        return this.f78122c.hashCode() + ((this.b.hashCode() + (this.f78121a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchErrorSlotRequest(id=");
        sb.append(this.f78121a);
        sb.append(", presentation=");
        sb.append(this.b);
        sb.append(", onPrimaryCtaTapped=");
        return x0.o(sb, this.f78122c, ")");
    }
}
