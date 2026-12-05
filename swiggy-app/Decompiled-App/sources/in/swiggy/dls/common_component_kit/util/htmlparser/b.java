package in.swiggy.dls.common_component_kit.util.htmlparser;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79774a;

    public b(String str) {
        this.f79774a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f79774a.equals(((b) obj).f79774a);
    }

    public final int hashCode() {
        return this.f79774a.hashCode();
    }

    public final String toString() {
        return w.D("Text(content=", this.f79774a, ")");
    }
}
