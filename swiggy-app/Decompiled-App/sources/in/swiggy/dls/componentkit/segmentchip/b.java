package in.swiggy.dls.componentkit.segmentchip;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82043a;
    public final in.swiggy.android.dls.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f82044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.stackedwidget.tabs.a f82045d;

    public b(String str, in.swiggy.android.dls.a aVar, a aVar2, in.swiggy.android.mxn.feature.stackedwidget.tabs.a aVar3) {
        this.f82043a = str;
        this.b = aVar;
        this.f82044c = aVar2;
        this.f82045d = aVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return Intrinsics.e(this.f82043a, bVar.f82043a) && this.b.equals(bVar.b) && this.f82044c.equals(bVar.f82044c) && this.f82045d == bVar.f82045d;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f82043a;
        return this.f82045d.hashCode() + ((this.f82044c.hashCode() + ((this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 961)) * 31)) * 31);
    }

    public final String toString() {
        return "SegmentChipDataModel(label=" + this.f82043a + ", icon=null, accessibility=" + this.b + ", segmentChipColor=" + this.f82044c + ", onSelectionChanged=" + this.f82045d + ")";
    }
}
