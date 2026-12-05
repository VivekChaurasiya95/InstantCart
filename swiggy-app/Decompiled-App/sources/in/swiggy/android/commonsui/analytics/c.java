package in.swiggy.android.commonsui.analytics;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f32101a;
    public float b;

    public final float a() {
        return this.f32101a;
    }

    public final float b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f32101a, cVar.f32101a) == 0 && Float.compare(this.b, cVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f32101a) * 31);
    }

    public final String toString() {
        return l.n("ItemPercent(hPerc=", this.f32101a, ", vPerc=", this.b, ")");
    }
}
