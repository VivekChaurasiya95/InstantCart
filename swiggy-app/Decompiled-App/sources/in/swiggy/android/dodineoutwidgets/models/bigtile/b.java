package in.swiggy.android.dodineoutwidgets.models.bigtile;

import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f46617a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DoTextInfoV2 f46618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f46619d;

    public b(e eVar, e eVar2, DoTextInfoV2 doTextInfoV2, boolean z) {
        this.f46617a = eVar;
        this.b = eVar2;
        this.f46618c = doTextInfoV2;
        this.f46619d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f46617a, bVar.f46617a) && Intrinsics.e(this.b, bVar.b) && this.f46618c.equals(bVar.f46618c) && this.f46619d == bVar.f46619d;
    }

    public final int hashCode() {
        e eVar = this.f46617a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        e eVar2 = this.b;
        return Boolean.hashCode(this.f46619d) + n0.a(this.f46618c, (iHashCode + (eVar2 != null ? eVar2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        return "DealStripItem(logo=" + this.f46617a + ", icon=" + this.b + ", text=" + this.f46618c + ", showSeparator=" + this.f46619d + ")";
    }
}
