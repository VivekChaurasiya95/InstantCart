package in.swiggy.android.tejas.feature.listing.facets.model;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i {
    private final int originalIndexBeforeRanking;
    private final Integer ranking;
    private final Object viewModel;

    public i(int i2, Integer num, Object obj) {
        this.viewModel = obj;
        this.originalIndexBeforeRanking = i2;
        this.ranking = num;
    }

    public final int a() {
        return this.originalIndexBeforeRanking;
    }

    public final Integer b() {
        return this.ranking;
    }

    public final Object c() {
        return this.viewModel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.viewModel, iVar.viewModel) && this.originalIndexBeforeRanking == iVar.originalIndexBeforeRanking && Intrinsics.e(this.ranking, iVar.ranking);
    }

    public final int hashCode() {
        Object obj = this.viewModel;
        int iB = androidx.camera.camera2.internal.l.b(this.originalIndexBeforeRanking, (obj == null ? 0 : obj.hashCode()) * 31, 31);
        Integer num = this.ranking;
        return iB + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        Object obj = this.viewModel;
        int i2 = this.originalIndexBeforeRanking;
        Integer num = this.ranking;
        StringBuilder sb = new StringBuilder("FixedFilterRankEntry(viewModel=");
        sb.append(obj);
        sb.append(", originalIndexBeforeRanking=");
        sb.append(i2);
        sb.append(", ranking=");
        return a1.l(sb, num, ")");
    }
}
