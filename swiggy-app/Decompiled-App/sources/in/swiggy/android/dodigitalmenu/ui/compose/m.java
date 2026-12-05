package in.swiggy.android.dodigitalmenu.ui.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.d f46185a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f46186c;

    public m(in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.d dVar, int i2, boolean z) {
        this.f46185a = dVar;
        this.b = i2;
        this.f46186c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f46185a, mVar.f46185a) && this.b == mVar.b && this.f46186c == mVar.f46186c;
    }

    public final int hashCode() {
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.d dVar = this.f46185a;
        return Boolean.hashCode(this.f46186c) + androidx.camera.camera2.internal.l.b(this.b, (dVar == null ? 0 : dVar.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TooltipState(tooltipData=");
        sb.append(this.f46185a);
        sb.append(", tooltipItemIndex=");
        sb.append(this.b);
        sb.append(", isVisible=");
        return w.q(sb, this.f46186c, ")");
    }
}
