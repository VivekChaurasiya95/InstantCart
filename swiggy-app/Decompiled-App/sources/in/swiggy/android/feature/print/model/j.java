package in.swiggy.android.feature.print.model;

import in.swiggy.android.tejas.print.data.t;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.print.data.i f49741a;
    public final ArrayList b;

    public j(in.swiggy.android.tejas.print.data.i iVar, ArrayList arrayList) {
        this.f49741a = iVar;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f49741a, jVar.f49741a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f49741a.hashCode() * 31);
    }

    public final String toString() {
        return "DocPreviewDataWithInitialOperations(documentPreviewData=" + this.f49741a + ", initialOperations=" + this.b + ")";
    }
}
