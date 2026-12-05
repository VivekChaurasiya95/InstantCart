package in.swiggy.android.overlay.data;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UpdateOverlaysStateAction f61266a;
    public final ArrayList b;

    public i(UpdateOverlaysStateAction updateOverlaysStateAction, ArrayList arrayList) {
        updateOverlaysStateAction.getClass();
        this.f61266a = updateOverlaysStateAction;
        this.b = arrayList;
    }

    public final List a() {
        return this.b;
    }

    public final UpdateOverlaysStateAction b() {
        return this.f61266a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f61266a == iVar.f61266a && this.b.equals(iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f61266a.hashCode() * 31);
    }

    public final String toString() {
        return "UpdateOverlaysState(updateOverlaysStateAction=" + this.f61266a + ", data=" + this.b + ")";
    }
}
