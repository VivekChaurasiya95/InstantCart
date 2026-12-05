package in.swiggy.android.widget.primary.filters.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76383a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f76385d;

    public j(int i2, int i3, String str, boolean z) {
        this.f76383a = i2;
        this.b = i3;
        this.f76384c = str;
        this.f76385d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f76383a == jVar.f76383a && this.b == jVar.b && Intrinsics.e(this.f76384c, jVar.f76384c) && this.f76385d == jVar.f76385d;
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f76383a) * 31, 31);
        String str = this.f76384c;
        return Boolean.hashCode(this.f76385d) + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return x0.n(w.u("PrimaryFiltersHorizontalScrollState(scrollOffsetPx=", ", firstVisibleItemIndex=", this.f76383a, this.b, ", firstVisibleItemId="), this.f76384c, ", isAtEnd=", this.f76385d, ")");
    }

    public /* synthetic */ j() {
        this(0, 0, null, false);
    }
}
