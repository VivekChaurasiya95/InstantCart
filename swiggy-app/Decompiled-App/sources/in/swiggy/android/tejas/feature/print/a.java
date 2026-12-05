package in.swiggy.android.tejas.feature.print;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private c configuration;

    @NotNull
    private final String docId;

    @NotNull
    private final String name;
    private final int pageCount;

    public a(String str, String str2, int i2, c cVar) {
        str.getClass();
        str2.getClass();
        this.docId = str;
        this.name = str2;
        this.pageCount = i2;
        this.configuration = cVar;
    }

    public final c a() {
        return this.configuration;
    }

    public final String b() {
        return this.docId;
    }

    public final String c() {
        return this.name;
    }

    public final int d() {
        return this.pageCount;
    }

    public final void e(c cVar) {
        this.configuration = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.docId, aVar.docId) && Intrinsics.e(this.name, aVar.name) && this.pageCount == aVar.pageCount && Intrinsics.e(this.configuration, aVar.configuration);
    }

    public final int hashCode() {
        int iB = l.b(this.pageCount, w.b(this.docId.hashCode() * 31, 31, this.name), 31);
        c cVar = this.configuration;
        return iB + (cVar == null ? 0 : cVar.hashCode());
    }

    public final String toString() {
        String str = this.docId;
        String str2 = this.name;
        int i2 = this.pageCount;
        c cVar = this.configuration;
        StringBuilder sbW = w.w("DocumentData(docId=", str, ", name=", str2, ", pageCount=");
        sbW.append(i2);
        sbW.append(", configuration=");
        sbW.append(cVar);
        sbW.append(")");
        return sbW.toString();
    }
}
