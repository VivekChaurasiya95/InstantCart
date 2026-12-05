package in.swiggy.dls.componentkit.scenes.datamodel;

import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f81951a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DoTextInfoV2 f81952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f81953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f81954e;

    public b(DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, DoTextInfoV2 doTextInfoV4, a aVar, k kVar) {
        this.f81951a = doTextInfoV2;
        this.b = doTextInfoV3;
        this.f81952c = doTextInfoV4;
        this.f81953d = aVar;
        this.f81954e = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f81951a, bVar.f81951a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f81952c, bVar.f81952c) && this.f81953d.equals(bVar.f81953d) && Intrinsics.e(this.f81954e, bVar.f81954e);
    }

    public final int hashCode() {
        DoTextInfoV2 doTextInfoV2 = this.f81951a;
        int iHashCode = (doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode()) * 31;
        DoTextInfoV2 doTextInfoV3 = this.b;
        int iHashCode2 = (iHashCode + (doTextInfoV3 == null ? 0 : doTextInfoV3.hashCode())) * 31;
        DoTextInfoV2 doTextInfoV4 = this.f81952c;
        int iHashCode3 = (this.f81953d.hashCode() + ((iHashCode2 + (doTextInfoV4 == null ? 0 : doTextInfoV4.hashCode())) * 31)) * 31;
        k kVar = this.f81954e;
        return iHashCode3 + (kVar != null ? kVar.hashCode() : 0);
    }

    public final String toString() {
        return "ContentBox(text=" + this.f81951a + ", subText=" + this.b + ", tertiaryTextInfo=" + this.f81952c + ", containerStyle=" + this.f81953d + ", borderStyle=" + this.f81954e + ")";
    }
}
