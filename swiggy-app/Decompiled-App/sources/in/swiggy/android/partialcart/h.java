package in.swiggy.android.partialcart;

import in.swiggy.android.repositories.cart.services.MroCartEntry;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61672a;
    public final /* synthetic */ i b;

    public /* synthetic */ h(i iVar, int i2) {
        this.f61672a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f61672a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                Pair pair = (Pair) obj;
                Boolean bool = (Boolean) pair.f87263a;
                boolean zBooleanValue = bool.booleanValue();
                int iIntValue = ((Number) pair.b).intValue();
                Boolean bool2 = iVar.q;
                Function0 function0 = iVar.f61682k;
                Integer num = iVar.r;
                iVar.q = bool;
                iVar.r = Integer.valueOf(iIntValue);
                if (iVar.v && !zBooleanValue) {
                    u1 u1Var = iVar.t;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    iVar.t = null;
                    if (Intrinsics.e(bool2, Boolean.TRUE)) {
                        ((AipPartialCartViewModelDelegate$controller$4) function0).invoke();
                    }
                    iVar.e();
                } else if (!Intrinsics.e(bool2, Boolean.TRUE) || zBooleanValue) {
                    Boolean bool3 = Boolean.FALSE;
                    if (Intrinsics.e(bool2, bool3) && !zBooleanValue && num != null && iIntValue > num.intValue()) {
                        ((AipPartialCartViewModelDelegate$controller$5) iVar.f61683l).invoke();
                    } else if (Intrinsics.e(bool2, bool3) && zBooleanValue) {
                        u1 u1Var2 = iVar.t;
                        if (u1Var2 != null) {
                            u1Var2.e(null);
                        }
                        iVar.t = kotlinx.coroutines.n.w(iVar.f61678g, null, null, new AipPartialCartController$scheduleDebouncedPartialCartClose$1(iVar, null), 3);
                    }
                } else {
                    u1 u1Var3 = iVar.t;
                    if (u1Var3 != null) {
                        u1Var3.e(null);
                    }
                    iVar.t = null;
                    ((AipPartialCartViewModelDelegate$controller$4) function0).invoke();
                    iVar.e();
                }
                return Unit.f87273a;
            default:
                List list = (List) obj;
                list.getClass();
                iVar.getClass();
                boolean zD = i.d(list);
                Iterator it = list.iterator();
                int iA0 = 0;
                while (it.hasNext()) {
                    iA0 += ((MroCartEntry) it.next()).getCart().a0();
                }
                return new Pair(Boolean.valueOf(zD), Integer.valueOf(iA0));
        }
    }
}
