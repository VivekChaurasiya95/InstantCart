package in.swiggy.android.widget.dish.compose.factory;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.widget.dish.compose.kit.a0;
import in.swiggy.android.widget.dish.compose.kit.b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70768a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f70768a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fb  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        int i3 = this.f70768a;
        boolean z = true;
        Object obj2 = null;
        Object obj3 = this.b;
        switch (i3) {
            case 0:
                i iVar = (i) obj3;
                int iIntValue = ((Integer) obj).intValue();
                q0 q0Var = iVar.C;
                Object value = q0Var.getValue();
                b0 b0Var = value instanceof b0 ? (b0) value : null;
                if (b0Var != null) {
                    a0 a0Var = b0Var.f70858h;
                    int i4 = a0Var.p;
                    int i5 = iIntValue < 0 ? 0 : iIntValue;
                    q0Var.l(null, b0.n(b0Var, a0.a(a0Var, i5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, -32769, 33554431)));
                    boolean z2 = i4 > 0 && i5 <= 0;
                    DishComposeViewModel$HostCartTransition dishComposeViewModel$HostCartTransition = iVar.E;
                    int i6 = dishComposeViewModel$HostCartTransition == null ? -1 : h.f70774a[dishComposeViewModel$HostCartTransition.ordinal()];
                    if (i6 != -1) {
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 != 3) {
                                    p.j();
                                    return null;
                                }
                            } else if (i5 > i4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else if (i4 > 0 || i5 <= 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        Function1 function1 = iVar.f70784i;
                        int i7 = i5;
                        MenuItem menuItem = iVar.v;
                        String str = menuItem.mId;
                        if (str == null) {
                            str = "";
                        }
                        i2 = i4;
                        i5 = i7;
                        function1.invoke(new in.swiggy.android.widget.dish.compose.kit.d(str, iVar.f70783h, i2, i7, iVar.f70782g, iVar.f70778c, 0, 0, false, menuItem.mName, iVar.E == DishComposeViewModel$HostCartTransition.Increased, 448));
                    } else {
                        i2 = i4;
                    }
                    if (i2 != i5) {
                        iVar.E = null;
                    }
                }
                return Unit.f87273a;
            case 1:
                i iVar2 = (i) obj3;
                g gVar = (g) obj;
                gVar.getClass();
                if (gVar.b && !((Boolean) iVar2.z.getF87262a()).booleanValue()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                g gVar2 = (g) obj;
                gVar2.getClass();
                for (Object obj4 : ((i) obj3).r) {
                    if (((in.swiggy.android.tejas.commons.oldapi.models.menu.d) obj4).b() == gVar2.f70773a) {
                        obj2 = obj4;
                        return (in.swiggy.android.tejas.commons.oldapi.models.menu.d) obj2;
                    }
                }
                return (in.swiggy.android.tejas.commons.oldapi.models.menu.d) obj2;
            case 3:
                i iVar3 = (i) obj3;
                q0 q0Var2 = iVar3.C;
                Object value2 = q0Var2.getValue();
                b0 b0Var2 = value2 instanceof b0 ? (b0) value2 : null;
                if (b0Var2 != null) {
                    q0Var2.l(null, b0.n(b0Var2, a0.a(b0Var2.f70858h, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iVar3.s(), -1, 29360127)));
                }
                return Unit.f87273a;
            default:
                d0 d0Var = (d0) obj;
                d0Var.getClass();
                ((in.swiggy.android.widget.dynamic.widget.compose.factory.i) obj3).e(d0Var);
                return Unit.f87273a;
        }
    }
}
