package androidx.core.view;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b2 extends a2 {
    public b2(k2 k2Var, WindowInsets windowInsets) {
        super(k2Var, windowInsets);
    }

    @Override // androidx.core.view.h2
    public k2 a() {
        return k2.h(null, this.f10023c.consumeDisplayCutout());
    }

    @Override // androidx.core.view.z1, androidx.core.view.h2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return Objects.equals(this.f10023c, b2Var.f10023c) && Objects.equals(this.f10027g, b2Var.f10027g) && z1.C(this.f10028h, b2Var.f10028h);
    }

    @Override // androidx.core.view.h2
    public k f() {
        DisplayCutout displayCutout = this.f10023c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new k(displayCutout);
    }

    @Override // androidx.core.view.h2
    public int hashCode() {
        return this.f10023c.hashCode();
    }

    public b2(k2 k2Var, b2 b2Var) {
        super(k2Var, b2Var);
    }
}
