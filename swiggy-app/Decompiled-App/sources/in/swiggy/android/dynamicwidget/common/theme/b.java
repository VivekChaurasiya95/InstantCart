package in.swiggy.android.dynamicwidget.common.theme;

import com.google.android.exoplayer2.util.r;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f47581a;
    public final SystemTheme b;

    public b(r rVar, SystemTheme systemTheme) {
        systemTheme.getClass();
        this.f47581a = rVar;
        this.b = systemTheme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f47581a == bVar.f47581a && this.b == bVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f47581a.hashCode() * 31);
    }

    public final String toString() {
        return "DynamicWidgetThemeBindings(colorProvider=" + this.f47581a + ", systemTheme=" + this.b + ")";
    }
}
