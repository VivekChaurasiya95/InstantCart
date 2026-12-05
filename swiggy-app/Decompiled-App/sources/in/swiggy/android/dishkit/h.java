package in.swiggy.android.dishkit;

import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuComboItem f43875a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dish.customisation.viewmodels.h f43876c;

    public h(MenuComboItem menuComboItem, boolean z, in.swiggy.android.dish.customisation.viewmodels.h hVar) {
        menuComboItem.getClass();
        this.f43875a = menuComboItem;
        this.b = z;
        this.f43876c = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return Intrinsics.e(this.f43875a, hVar.f43875a) && this.b == hVar.b && this.f43876c == hVar.f43876c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f43876c.hashCode() + defpackage.w.c(this.f43875a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "SyncLocalCartWithCart(menuComboItem=" + this.f43875a + ", increment=" + this.b + ", list=" + this.f43876c + ")";
    }
}
