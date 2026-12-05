package in.swiggy.android.menucommons.datamodel;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f56078a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f56079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f56080d;

    public m0(ArrayList arrayList, long j2, long j3, ArrayList arrayList2) {
        this.f56078a = arrayList;
        this.b = j2;
        this.f56079c = j3;
        this.f56080d = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return this.f56078a.equals(m0Var.f56078a) && this.b == m0Var.b && this.f56079c == m0Var.f56079c && this.f56080d.equals(m0Var.f56080d);
    }

    public final int hashCode() {
        return this.f56080d.hashCode() + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c((this.f56078a.hashCode() + 1215356747) * 31, 31, this.b), 31, this.f56079c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetBrandPageStoriesData(tag=MenuFragmentViewModel, brandStoryList=");
        sb.append(this.f56078a);
        sb.append(", maxLDuration=");
        sb.append(this.b);
        androidx.camera.camera2.internal.l.C(this.f56079c, ", maxIDuration=", ", brandStoryAnalyticsData=", sb);
        return androidx.activity.a.l(")", sb, this.f56080d);
    }
}
