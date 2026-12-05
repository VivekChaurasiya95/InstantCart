package in.swiggy.dls.componentkit.snackbar.datamodels;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f82052a;
    public final Function0 b;

    public b(Drawable drawable, Function0 function0) {
        drawable.getClass();
        this.f82052a = drawable;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f82052a, bVar.f82052a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f82052a.hashCode() * 31;
        Function0 function0 = this.b;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        return "IconElement(drawable=" + this.f82052a + ", action=" + this.b + ")";
    }

    public /* synthetic */ b(Drawable drawable) {
        this(drawable, null);
    }
}
