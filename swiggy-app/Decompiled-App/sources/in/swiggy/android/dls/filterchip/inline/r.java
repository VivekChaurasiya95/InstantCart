package in.swiggy.android.dls.filterchip.inline;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends in.swiggy.android.swiggylynx.utils.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45140a;
    public final in.swiggy.android.dls.imageloading.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f45141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f45142d;

    public r(String str, in.swiggy.android.dls.imageloading.a aVar, boolean z, Function1 function1) {
        str.getClass();
        this.f45140a = str;
        this.b = aVar;
        this.f45141c = z;
        this.f45142d = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f45140a, rVar.f45140a) && Intrinsics.e(this.b, rVar.b) && this.f45141c == rVar.f45141c && Intrinsics.e(this.f45142d, rVar.f45142d);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(x0.b(this.b, this.f45140a.hashCode() * 31, 31), 31, this.f45141c);
        Function1 function1 = this.f45142d;
        return iC + (function1 == null ? 0 : function1.hashCode());
    }

    public final String toString() {
        return "Remote(assetID=" + this.f45140a + ", imageBuilder=" + this.b + ", useCustomSize=" + this.f45141c + ", onImageLoadException=" + this.f45142d + ")";
    }
}
