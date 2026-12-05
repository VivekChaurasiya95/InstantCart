package in.swiggy.android.widget.instamart.item.kit;

import in.swiggy.dls.im.componentkit.items.z;

/* JADX INFO: loaded from: classes8.dex */
public interface g extends in.swiggy.android.listingkit.interfaces.g, in.swiggy.android.commonsui.exoplayerpool.b {
    default void V1() {
        k3().c(this);
        k3().e(this);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    default void a() {
    }

    void b0(boolean z);

    z b1();

    @Override // in.swiggy.android.listingkit.interfaces.g
    default void c() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    default void e(int i2) {
        if (i2 >= 30) {
            b0(true);
            z zVarB1 = b1();
            if (zVarB1 != null) {
                zVarB1.d();
                return;
            }
            return;
        }
        b0(false);
        z zVarB2 = b1();
        if (zVarB2 != null) {
            zVarB2.f();
        }
    }

    in.swiggy.android.commonsui.exoplayerpool.c k3();
}
