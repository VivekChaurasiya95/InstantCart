package in.swiggy.dls.do_component_kit.dineout.edp.datamodel;

import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f82714a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f82715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DoTextInfoV2 f82716d;

    public e(DoTextInfoV2 doTextInfoV2, String str, a aVar, DoTextInfoV2 doTextInfoV3) {
        this.f82714a = doTextInfoV2;
        this.b = str;
        this.f82715c = aVar;
        this.f82716d = doTextInfoV3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f82714a.equals(eVar.f82714a) && Intrinsics.e(this.b, eVar.b) && this.f82715c.equals(eVar.f82715c) && this.f82716d.equals(eVar.f82716d);
    }

    public final int hashCode() {
        int iHashCode = this.f82714a.hashCode() * 31;
        String str = this.b;
        return this.f82716d.hashCode() + ((this.f82715c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "OfferDetails(title=" + this.f82714a + ", imageId=" + this.b + ", imageStyle=" + this.f82715c + ", subtitle=" + this.f82716d + ")";
    }
}
