package in.swiggy.dls.im.componentkit.items.shoppingList;

import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84020a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f84021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f84022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e f84023e;

    public h(String str, String str2, in.swiggy.android.dls.imageloading.e eVar, boolean z, in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e eVar2) {
        str.getClass();
        this.f84020a = str;
        this.b = str2;
        this.f84021c = eVar;
        this.f84022d = z;
        this.f84023e = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return Intrinsics.e(this.f84020a, hVar.f84020a) && Intrinsics.e(this.b, hVar.b) && this.f84021c.equals(hVar.f84021c) && this.f84022d == hVar.f84022d && this.f84023e == hVar.f84023e;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f84020a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(true) + w.c((this.f84023e.hashCode() + w.c(o6.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f84021c), 31, this.f84022d)) * 31, 31, true);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ShoppingListItemDataModel(title=", this.f84020a, ", quantityDescription=", this.b, ", imageData=");
        sbW.append(this.f84021c);
        sbW.append(", inStock=");
        sbW.append(this.f84022d);
        sbW.append(", onItemClick=");
        sbW.append(this.f84023e);
        sbW.append(", isVariationAvailable=true, isAvailableInSlot=true)");
        return sbW.toString();
    }
}
