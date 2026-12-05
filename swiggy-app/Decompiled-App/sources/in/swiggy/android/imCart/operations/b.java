package in.swiggy.android.imCart.operations;

import androidx.camera.camera2.internal.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f52410a;
    public final BulkAdditionType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52411c;

    public b(ArrayList arrayList, BulkAdditionType bulkAdditionType, String str) {
        bulkAdditionType.getClass();
        this.f52410a = arrayList;
        this.b = bulkAdditionType;
        this.f52411c = str;
    }

    public final List a() {
        return this.f52410a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f52410a.equals(bVar.f52410a) && this.b == bVar.b && this.f52411c.equals(bVar.f52411c);
    }

    public final int hashCode() {
        return this.f52411c.hashCode() + ((this.b.hashCode() + (this.f52410a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BulkAddition(cartItems=");
        sb.append(this.f52410a);
        sb.append(", additionType=");
        sb.append(this.b);
        sb.append(", screenName=");
        return l.v(sb, this.f52411c, ")");
    }
}
