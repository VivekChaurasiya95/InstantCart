package in.swiggy.android.feature.collection;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class w implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f48267a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ w(k0 k0Var, ArrayList arrayList) {
        this.f48267a = k0Var;
        this.b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            k0 k0Var = this.f48267a;
            k0Var.K7();
            ArrayList arrayList = k0Var.b7().f62807h;
            arrayList.getClass();
            k0Var.W5 = in.swiggy.android.mxn.feature.filters.a.f(arrayList);
            k0Var.X5 = in.swiggy.android.mxn.feature.filters.a.b(k0Var.b7().f62805f);
            ArrayList arrayList2 = k0Var.b7().f62805f;
            arrayList2.getClass();
            HashMap mapG = in.swiggy.android.mxn.feature.filters.a.g(this.b, arrayList2);
            k0Var.Z5 = !k0Var.n7();
            if (k0Var.g6.b) {
                k0Var.t6 = true;
                k0Var.F7.f(true);
                k0Var.L7();
            }
            k0Var.Y5.putAll(mapG);
            k0Var.O5 = false;
            k0Var.B7();
        }
        return Unit.f87273a;
    }
}
