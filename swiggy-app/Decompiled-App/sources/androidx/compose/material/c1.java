package androidx.compose.material;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f5487a;

    public c1(DrawerValue drawerValue, Function1 function1) {
        int i2 = 16;
        this.f5487a = new q(drawerValue, new androidx.compose.foundation.o1(this, i2), new androidx.activity.e(this, i2), b1.f5454a, function1);
    }

    public final androidx.compose.ui.unit.d a() {
        throw new IllegalArgumentException(("The density on DrawerState (" + this + ") was not set. Did you use DrawerState with the Drawer composable?").toString());
    }
}
