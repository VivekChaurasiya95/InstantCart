package in.swiggy.dls.do_component_kit.toptoolbarwidget.model;

import in.swiggy.android.dodigitalmenu.viewmodel.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83237a;
    public final n b;

    public b(String str, n nVar) {
        str.getClass();
        this.f83237a = str;
        this.b = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return Intrinsics.e(this.f83237a, bVar.f83237a) && this.b == bVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f83237a.hashCode() * 31);
    }

    public final String toString() {
        return "TablePinDataModel(tablePin=" + this.f83237a + ", onTablePinClick=" + this.b + ")";
    }
}
