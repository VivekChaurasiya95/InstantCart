package in.swiggy.address.formV2.data;

import androidx.camera.camera2.internal.l;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f27848a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27849c;

    public j(ArrayList arrayList, ArrayList arrayList2, int i2) {
        this.f27848a = arrayList;
        this.b = arrayList2;
        this.f27849c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f27848a.equals(jVar.f27848a) && this.b.equals(jVar.b) && this.f27849c == jVar.f27849c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27849c) + androidx.activity.a.c(this.b, this.f27848a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewerContent(displaySources=");
        sb.append(this.f27848a);
        sb.append(", stableCacheKeys=");
        sb.append(this.b);
        sb.append(", startIndex=");
        return l.r(sb, this.f27849c, ")");
    }
}
