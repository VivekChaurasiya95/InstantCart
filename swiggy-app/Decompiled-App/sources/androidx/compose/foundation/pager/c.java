package androidx.compose.foundation.pager;

import androidx.compose.foundation.k2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends f0 {
    public static final androidx.work.impl.model.e I = com.google.android.gms.dynamite.f.z0(new k2(7), new androidx.compose.foundation.lazy.grid.o(6));
    public final h1 H;

    public c(float f2, int i2, Function0 function0) {
        super(f2, i2);
        this.H = androidx.compose.runtime.t.p(function0);
    }

    @Override // androidx.compose.foundation.pager.f0
    public final int n() {
        return ((Number) ((Function0) ((w2) this.H).getValue()).invoke()).intValue();
    }
}
