package in.swiggy.android.dls;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f44036a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f44037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f44038d;

    public c(boolean z, Function0 function0, Function0 function1, Function0 function2) {
        function0.getClass();
        this.f44036a = z;
        this.b = function0;
        this.f44037c = function1;
        this.f44038d = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f44036a == cVar.f44036a && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f44037c, cVar.f44037c) && Intrinsics.e(this.f44038d, cVar.f44038d);
    }

    public final int hashCode() {
        int iE = androidx.activity.a.e(this.b, Boolean.hashCode(this.f44036a) * 31, 31);
        Function0 function0 = this.f44037c;
        int iHashCode = (iE + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0 function1 = this.f44038d;
        return iHashCode + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        return "FavoriteInfo(isFavorite=" + this.f44036a + ", favoriteIconClickListener=" + this.b + ", componentAccessibilityInfo=" + this.f44037c + ", accessibilityClickAnnouncement=" + this.f44038d + ")";
    }
}
