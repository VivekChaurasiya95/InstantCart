package in.swiggy.dls.componentkit.rdpmasthead.datamodels;

import in.swiggy.android.dagger.n0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f81630a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AdditionalInfo f81632d;

    public d(DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, in.swiggy.android.dls.imageloading.e eVar, AdditionalInfo additionalInfo) {
        this.f81630a = doTextInfoV2;
        this.b = doTextInfoV3;
        this.f81631c = eVar;
        this.f81632d = additionalInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f81630a.equals(dVar.f81630a) && this.b.equals(dVar.b) && Intrinsics.e(this.f81631c, dVar.f81631c) && this.f81632d.equals(dVar.f81632d);
    }

    public final int hashCode() {
        int iA = n0.a(this.b, this.f81630a.hashCode() * 31, 31);
        in.swiggy.android.dls.imageloading.e eVar = this.f81631c;
        return this.f81632d.hashCode() + ((iA + (eVar == null ? 0 : eVar.hashCode())) * 31);
    }

    public final String toString() {
        return "EventCardInfo(text=" + this.f81630a + ", subText=" + this.b + ", icon=" + this.f81631c + ", additionalInfo=" + this.f81632d + ")";
    }
}
