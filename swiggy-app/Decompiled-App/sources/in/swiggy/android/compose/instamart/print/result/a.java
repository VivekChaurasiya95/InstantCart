package in.swiggy.android.compose.instamart.print.result;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f33589a;
    public final List b;

    public a(ArrayList arrayList, List list) {
        list.getClass();
        this.f33589a = arrayList;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f33589a.equals(aVar.f33589a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f33589a.hashCode() * 31);
    }

    public final String toString() {
        return "PrintUploadResult(documents=" + this.f33589a + ", uploadStatuses=" + this.b + ")";
    }
}
