package in.swiggy.dls.componentkit.menuitem;

import in.swiggy.android.dls.addbutton.ItemButtonSize;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends in.swiggy.android.widget.rxcards.viewmodels.rig.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81014a;
    public final ItemButtonSize b;

    public b(String str, ItemButtonSize itemButtonSize) {
        itemButtonSize.getClass();
        this.f81014a = str;
        this.b = itemButtonSize;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f81014a, bVar.f81014a) && this.b == bVar.b;
    }

    public final int hashCode() {
        String str = this.f81014a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "Unavailable(label=" + this.f81014a + ", buttonSize=" + this.b + ")";
    }

    public /* synthetic */ b(String str) {
        this(str, ItemButtonSize.SMALL);
    }
}
