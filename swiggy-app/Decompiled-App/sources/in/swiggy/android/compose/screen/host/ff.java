package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.feature.relevance.model.MenuToggleIdentifier;

/* JADX INFO: loaded from: classes5.dex */
public final class ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final df f34940a;
    public final MenuToggleIdentifier b;

    public ff(df dfVar, MenuToggleIdentifier menuToggleIdentifier) {
        this.f34940a = dfVar;
        this.b = menuToggleIdentifier;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ff)) {
            return false;
        }
        ff ffVar = (ff) obj;
        return this.f34940a.equals(ffVar.f34940a) && this.b == ffVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f34940a.hashCode() * 31);
    }

    public final String toString() {
        return "Show(content=" + this.f34940a + ", identifier=" + this.b + ")";
    }
}
