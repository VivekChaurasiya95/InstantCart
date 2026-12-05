package in.swiggy.dls.componentkit.dineout.rdp.datamodel;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.dagger.n0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f80870a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DoTextInfoV2 f80871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DoTextInfoV2 f80872d;

    public a(DoTextInfoV2 doTextInfoV2, int i2, DoTextInfoV2 doTextInfoV3, DoTextInfoV2 doTextInfoV4) {
        this.f80870a = doTextInfoV2;
        this.b = i2;
        this.f80871c = doTextInfoV3;
        this.f80872d = doTextInfoV4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f80870a.equals(aVar.f80870a) && this.b == aVar.b && this.f80871c.equals(aVar.f80871c) && this.f80872d.equals(aVar.f80872d);
    }

    public final int hashCode() {
        return this.f80872d.hashCode() + n0.a(this.f80871c, l.b(this.b, this.f80870a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "DlsCkTextWithLimiterInternal(text=" + this.f80870a + ", maxConciseLines=" + this.b + ", expandOption=" + this.f80871c + ", collapseOption=" + this.f80872d + ")";
    }
}
