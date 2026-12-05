package in.swiggy.dls.componentkit.scanwidget.datamodel;

import in.swiggy.android.dagger.n0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f81929a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.deals.datamodels.a f81930c;

    public a(DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, in.swiggy.dls.componentkit.deals.datamodels.a aVar) {
        this.f81929a = doTextInfoV2;
        this.b = doTextInfoV3;
        this.f81930c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81929a.equals(aVar.f81929a) && this.b.equals(aVar.b) && Intrinsics.e(this.f81930c, aVar.f81930c);
    }

    public final int hashCode() {
        int iA = n0.a(this.b, this.f81929a.hashCode() * 31, 31);
        in.swiggy.dls.componentkit.deals.datamodels.a aVar = this.f81930c;
        return iA + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        return "AccessInfoData(text=" + this.f81929a + ", subText=" + this.b + ", cta=" + this.f81930c + ")";
    }
}
