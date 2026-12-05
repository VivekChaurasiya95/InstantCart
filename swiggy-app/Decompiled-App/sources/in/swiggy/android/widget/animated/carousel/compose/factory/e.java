package in.swiggy.android.widget.animated.carousel.compose.factory;

import in.swiggy.android.widget.animated.carousel.compose.kit.n;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f68839a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f68840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f68841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f68842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f68843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f68844g;

    public e(n nVar, ArrayList arrayList, ArrayList arrayList2, String str, q0 q0Var, q0 q0Var2, q0 q0Var3) {
        this.f68839a = nVar;
        this.b = arrayList;
        this.f68840c = arrayList2;
        this.f68841d = str;
        this.f68842e = q0Var;
        this.f68843f = q0Var2;
        this.f68844g = q0Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            return this.f68839a.equals(eVar.f68839a) && this.b.equals(eVar.b) && this.f68840c.equals(eVar.f68840c) && Intrinsics.e(this.f68841d, eVar.f68841d) && this.f68842e == eVar.f68842e && this.f68843f == eVar.f68843f && this.f68844g == eVar.f68844g;
        }
        return false;
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.f68840c, androidx.activity.a.c(this.b, this.f68839a.hashCode() * 31, 31), 31);
        String str = this.f68841d;
        return this.f68844g.hashCode() + ((this.f68843f.hashCode() + ((this.f68842e.hashCode() + ((iC + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "BuildResult(uiItem=" + this.f68839a + ", reels=" + this.b + ", dynamicWidgetViewModels=" + this.f68840c + ", fallbackRestaurantId=" + this.f68841d + ", mutedState=" + this.f68842e + ", quantityState=" + this.f68843f + ", stopAutoScrollState=" + this.f68844g + ")";
    }
}
