package in.swiggy.android.blpathways.datamodel;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f30590a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f30591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f30592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f30593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f30594f = "";

    public g(a aVar, e eVar, c cVar, Function0 function0, Function0 function1) {
        this.f30590a = aVar;
        this.b = eVar;
        this.f30591c = cVar;
        this.f30592d = function0;
        this.f30593e = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f30590a, gVar.f30590a) && this.b.equals(gVar.b) && Intrinsics.e(this.f30591c, gVar.f30591c) && this.f30592d.equals(gVar.f30592d) && this.f30593e.equals(gVar.f30593e);
    }

    public final int hashCode() {
        c cVar = this.f30590a;
        int iHashCode = (this.b.hashCode() + ((cVar == null ? 0 : cVar.hashCode()) * 31)) * 31;
        c cVar2 = this.f30591c;
        return this.f30593e.hashCode() + androidx.activity.a.e(this.f30592d, (iHashCode + (cVar2 != null ? cVar2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlPathwaysViewDataModel(prefixAsset=");
        sb.append(this.f30590a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", suffixAsset=");
        sb.append(this.f30591c);
        sb.append(", onImpression=");
        sb.append(this.f30592d);
        sb.append(", handleFrequencyCapping=");
        return x0.o(sb, this.f30593e, ")");
    }
}
