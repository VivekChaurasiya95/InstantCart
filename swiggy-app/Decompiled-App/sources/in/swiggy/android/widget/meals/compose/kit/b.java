package in.swiggy.android.widget.meals.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MealEntity f74883a;
    public final MealCartMutation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f74884c;

    public b(MealEntity mealEntity, MealCartMutation mealCartMutation, Function0 function0) {
        mealCartMutation.getClass();
        this.f74883a = mealEntity;
        this.b = mealCartMutation;
        this.f74884c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f74883a.equals(bVar.f74883a) && this.b == bVar.b && this.f74884c.equals(bVar.f74884c);
    }

    public final int hashCode() {
        return this.f74884c.hashCode() + ((this.b.hashCode() + (this.f74883a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MealCartMutationRequest(meal=");
        sb.append(this.f74883a);
        sb.append(", mutation=");
        sb.append(this.b);
        sb.append(", onAccepted=");
        return x0.o(sb, this.f74884c, ")");
    }
}
