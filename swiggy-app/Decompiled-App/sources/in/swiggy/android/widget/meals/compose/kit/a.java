package in.swiggy.android.widget.meals.compose.kit;

import in.swiggy.android.widget.compose.kit.i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f74882a;

    public a(b bVar) {
        bVar.getClass();
        this.f74882a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f74882a, ((a) obj).f74882a);
    }

    public final int hashCode() {
        return this.f74882a.hashCode();
    }

    public final String toString() {
        return "MealCartMutationHostEvent(request=" + this.f74882a + ")";
    }
}
