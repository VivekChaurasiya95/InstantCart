package in.swiggy.android.searchlanding.helper;

import android.transition.AutoTransition;
import android.transition.TransitionSet;
import androidx.constraintlayout.widget.q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f63682a;
    public final TransitionSet b;

    public a(q qVar, AutoTransition autoTransition) {
        this.f63682a = qVar;
        this.b = autoTransition;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f63682a, aVar.f63682a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(0L) + ((this.b.hashCode() + (this.f63682a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ConstraintAnimation(constraintSet=" + this.f63682a + ", transition=" + this.b + ", delay=0)";
    }
}
