package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.analyzer.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class k extends e {
    public e[] u0 = new e[4];
    public int v0 = 0;

    public final void V(e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i2 = this.v0 + 1;
        e[] eVarArr = this.u0;
        if (i2 > eVarArr.length) {
            this.u0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        e[] eVarArr2 = this.u0;
        int i3 = this.v0;
        eVarArr2[i3] = eVar;
        this.v0 = i3 + 1;
    }

    public final void W(int i2, q qVar, ArrayList arrayList) {
        for (int i3 = 0; i3 < this.v0; i3++) {
            qVar.a(this.u0[i3]);
        }
        for (int i4 = 0; i4 < this.v0; i4++) {
            in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.n(this.u0[i4], i2, arrayList, qVar);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public void h(e eVar, HashMap map) {
        super.h(eVar, map);
        k kVar = (k) eVar;
        this.v0 = 0;
        int i2 = kVar.v0;
        for (int i3 = 0; i3 < i2; i3++) {
            V((e) map.get(kVar.u0[i3]));
        }
    }

    public void X() {
    }
}
