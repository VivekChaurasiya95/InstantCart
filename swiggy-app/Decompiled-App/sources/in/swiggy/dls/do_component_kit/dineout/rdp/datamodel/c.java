package in.swiggy.dls.do_component_kit.dineout.rdp.datamodel;

import in.swiggy.android.dls.imageloading.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82764a;
    public final e b;

    public c(e eVar, String str) {
        str.getClass();
        this.f82764a = str;
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f82764a, cVar.f82764a) && this.b.equals(cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f82764a.hashCode() * 31);
    }

    public final String toString() {
        return "DineoutRxFeatureItemDataModel(info=" + this.f82764a + ", icon=" + this.b + ")";
    }
}
