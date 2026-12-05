package in.swiggy.android.accounts.components.ui.screen;

import androidx.compose.foundation.lazy.d0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29565a = 1;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f29566c;

    public /* synthetic */ q(d0 d0Var, ArrayList arrayList) {
        this.b = d0Var;
        this.f29566c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29565a;
        boolean z = false;
        ArrayList arrayList = this.f29566c;
        d0 d0Var = this.b;
        switch (i2) {
            case 0:
                Iterator it = arrayList.iterator();
                int i3 = 0;
                while (true) {
                    if (it.hasNext()) {
                        in.swiggy.android.accounts.dataModel.d dVar = (in.swiggy.android.accounts.dataModel.d) it.next();
                        if (!(dVar instanceof in.swiggy.android.accounts.components.data.header.h) && !(dVar instanceof in.swiggy.android.accounts.components.data.header.b)) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                List list = d0Var.i().f4270k;
                ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(((androidx.compose.foundation.lazy.v) it2.next()).f4273a));
                }
                if (i3 != -1 && arrayList2.contains(Integer.valueOf(i3))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                if (!d0Var.i().f4270k.isEmpty() && d0Var.i().n == arrayList.size()) {
                    List<androidx.compose.foundation.lazy.v> list2 = d0Var.i().f4270k;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        z = true;
                    } else {
                        for (androidx.compose.foundation.lazy.v vVar : list2) {
                            if (!Intrinsics.e(CollectionsKt.W(vVar.f4273a, arrayList), vVar.f4282k)) {
                            }
                        }
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ q(ArrayList arrayList, d0 d0Var) {
        this.f29566c = arrayList;
        this.b = d0Var;
    }
}
