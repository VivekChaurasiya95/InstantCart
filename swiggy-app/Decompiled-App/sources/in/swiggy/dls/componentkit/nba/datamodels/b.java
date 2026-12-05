package in.swiggy.dls.componentkit.nba.datamodels;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81203a;
    public final String b;

    public b(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f81203a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f81203a, bVar.f81203a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f81203a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("NBADishItemData(vegClassifier=", this.f81203a, ", dishItemName=", this.b, ")");
    }
}
