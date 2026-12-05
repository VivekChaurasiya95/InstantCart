package in.swiggy.dls.common_component_kit.model;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f79683a;
    public final in.swiggy.android.dls.imageloading.e b;

    public s(DoTextInfoV2 doTextInfoV2, in.swiggy.android.dls.imageloading.e eVar) {
        this.f79683a = doTextInfoV2;
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f79683a.equals(sVar.f79683a) && this.b.equals(sVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f79683a.hashCode() * 31);
    }

    public final String toString() {
        return "TimerContent(text=" + this.f79683a + ", logo=" + this.b + ")";
    }
}
