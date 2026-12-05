package in.swiggy.android.dodigitalmenu.manager;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.widget.grid.rxcards.view.di.b {
    public final String b;

    public a(String str) {
        str.getClass();
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.b, ((a) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return w.D("NavigateToDeeplink(deeplink=", this.b, ")");
    }
}
