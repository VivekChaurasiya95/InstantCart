package in.swiggy.dls.componentkit.addressSelector.datamodel;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f79967a;
    public final in.swiggy.android.discovery.viewmodels.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.a f79968c;

    public l(in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.discovery.viewmodels.f fVar, in.swiggy.android.dls.a aVar) {
        this.f79967a = eVar;
        this.b = fVar;
        this.f79968c = aVar;
    }

    public final Function0 a() {
        return this.b;
    }

    public final in.swiggy.android.dls.a b() {
        return this.f79968c;
    }

    public final in.swiggy.android.dls.imageloading.e c() {
        return this.f79967a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f79967a.equals(lVar.f79967a) && this.b == lVar.b && this.f79968c.equals(lVar.f79968c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f79968c.hashCode() + ((this.b.hashCode() + (this.f79967a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Enabled(imageData=" + this.f79967a + ", clickListener=" + this.b + ", componentAccessibilityInfo=" + this.f79968c + ")";
    }
}
