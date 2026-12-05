package in.swiggy.dls.do_component_kit.dineout.rdp.datamodel;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82765a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DoTextInfoV2 f82766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DoTextInfoV2 f82767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f82768e;

    public d(String str, e eVar, DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, g gVar) {
        str.getClass();
        this.f82765a = str;
        this.b = eVar;
        this.f82766c = doTextInfoV2;
        this.f82767d = doTextInfoV3;
        this.f82768e = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f82765a, dVar.f82765a) && this.b.equals(dVar.b) && this.f82766c.equals(dVar.f82766c) && this.f82767d.equals(dVar.f82767d) && this.f82768e.equals(dVar.f82768e);
    }

    public final int hashCode() {
        return this.f82768e.hashCode() + n0.a(this.f82767d, n0.a(this.f82766c, o6.a(this.f82765a.hashCode() * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        return "DineoutRxFeatureItemDataModelV2(info=" + this.f82765a + ", icon=" + this.b + ", title=" + this.f82766c + ", subtitle=" + this.f82767d + ", iconDimension=" + this.f82768e + ")";
    }
}
