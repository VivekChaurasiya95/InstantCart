package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57358a;
    public final MenuComboItem b;

    public q0(MenuComboItem menuComboItem, String str) {
        menuComboItem.getClass();
        this.f57358a = str;
        this.b = menuComboItem;
    }

    public final MenuComboItem a() {
        return this.b;
    }

    public final String b() {
        return this.f57358a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f57358a.equals(q0Var.f57358a) && Intrinsics.e(this.b, q0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57358a.hashCode() * 31);
    }

    public final String toString() {
        return "LaunchComboPdp(tag=" + this.f57358a + ", item=" + this.b + ")";
    }
}
