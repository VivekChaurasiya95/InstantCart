package in.swiggy.android.blpathways.cache;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import in.swiggy.android.tejas.feature.restaurant.model.i;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f30545a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f30546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f30547d;

    public f(List list, List list2, List list3, i iVar) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.f30545a = list;
        this.b = list2;
        this.f30546c = list3;
        this.f30547d = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f30545a, fVar.f30545a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f30546c, fVar.f30546c) && Intrinsics.e(this.f30547d, fVar.f30547d);
    }

    public final int hashCode() {
        int iD = l.d(l.d(this.f30545a.hashCode() * 31, 31, this.b), 31, this.f30546c);
        i iVar = this.f30547d;
        return iD + (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbN = k.n(this.f30545a, this.b, "SortFilterSnapshot(sortList=", ", filterGroupList=", ", alreadyAppliedFilterGroupList=");
        sbN.append(this.f30546c);
        sbN.append(", sortViewConfig=");
        sbN.append(this.f30547d);
        sbN.append(")");
        return sbN.toString();
    }
}
