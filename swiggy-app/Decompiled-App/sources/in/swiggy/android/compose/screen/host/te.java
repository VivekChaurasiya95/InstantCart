package in.swiggy.android.compose.screen.host;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class te implements we {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35652a;
    public final xe b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f35653c;

    public te(String str, xe xeVar) {
        this.f35652a = str;
        this.b = xeVar;
        this.f35653c = kotlin.collections.z.c(xeVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof te)) {
            return false;
        }
        te teVar = (te) obj;
        return this.f35652a.equals(teVar.f35652a) && this.b.equals(teVar.b);
    }

    @Override // in.swiggy.android.compose.screen.host.we
    public final String getKey() {
        return this.f35652a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f35652a.hashCode() * 31);
    }

    public final String toString() {
        return "C(key=" + this.f35652a + ", item=" + this.b + ")";
    }
}
