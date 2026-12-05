package in.swiggy.dls.common_component_kit.util.htmlparser;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79773a;
    public final List b;

    public a(String str, List list) {
        list.getClass();
        this.f79773a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f79773a.equals(aVar.f79773a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f79773a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("Tag(name=", this.f79773a, ", children=", this.b, ")");
    }
}
