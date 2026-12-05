package in.swiggy.android.itemcollection.quicks.viewmodel;

import in.swiggy.android.dls.f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.utils.e f55355e;

    public e(String str) {
        int i2 = f.colorHighlight;
        in.swiggy.android.mvvm.utils.e eVar = new in.swiggy.android.mvvm.utils.e(new in.swiggy.android.mvvm.utils.d(i2, 28), new in.swiggy.android.mvvm.utils.d(i2, 0));
        str.getClass();
        this.f55354d = str;
        this.f55355e = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f55354d, eVar.f55354d) && Intrinsics.e(this.f55355e, eVar.f55355e);
    }

    public final int hashCode() {
        return this.f55355e.hashCode() + (this.f55354d.hashCode() * 31);
    }

    public final String toString() {
        return "QuicksDishTitleViewModel(title=" + this.f55354d + ", separatorGradientDataModel=" + this.f55355e + ")";
    }
}
