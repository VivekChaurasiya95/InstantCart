package androidx.compose.foundation.pager;

import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4428a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ x(int i2, ArrayList arrayList) {
        this.f4428a = i2;
        this.b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0;
        int i2 = this.f4428a;
        int i3 = 0;
        int i4 = 1;
        ArrayList arrayList = this.b;
        switch (i2) {
            case 0:
                s1 s1Var = (s1) obj;
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    i iVar = (i) arrayList.get(i5);
                    List list = iVar.b;
                    boolean z = iVar.f4389g;
                    if (iVar.f4393k == Integer.MIN_VALUE) {
                        androidx.compose.foundation.internal.a.a("position() should be called first");
                    }
                    int size2 = list.size();
                    int i6 = i3;
                    while (i6 < size2) {
                        t1 t1Var = (t1) list.get(i6);
                        int[] iArr = iVar.f4391i;
                        int i7 = i6 * 2;
                        long jD = androidx.compose.ui.unit.k.d((((long) iArr[i7 + i4]) & 4294967295L) | (((long) iArr[i7]) << 32), iVar.f4385c);
                        if (z) {
                            s1.C(s1Var, t1Var, jD);
                        } else {
                            s1.o(s1Var, t1Var, jD);
                        }
                        i6++;
                        i4 = 1;
                    }
                    i5++;
                    i3 = 0;
                    i4 = 1;
                }
                return Unit.f87273a;
            case 1:
                s1 s1Var2 = (s1) obj;
                int size3 = arrayList.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    s1.k(s1Var2, (t1) arrayList.get(i8), 0, 0);
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.accounts.dataModel.d dVar = (in.swiggy.android.accounts.dataModel.d) CollectionsKt.W(((Integer) obj).intValue(), arrayList);
                if (dVar instanceof in.swiggy.android.accounts.components.data.activeOrder.a) {
                    in.swiggy.android.accounts.components.data.activeOrder.a aVar = (in.swiggy.android.accounts.components.data.activeOrder.a) dVar;
                    if (!aVar.G) {
                        aVar.f29275m.invoke();
                    }
                    aVar.G = true;
                } else if (dVar instanceof in.swiggy.android.accounts.components.data.pastOrder.a) {
                    in.swiggy.android.accounts.components.data.pastOrder.a aVar2 = (in.swiggy.android.accounts.components.data.pastOrder.a) dVar;
                    if (!aVar2.X) {
                        aVar2.u.invoke();
                        List list2 = aVar2.V.f81387c;
                        if (list2 != null) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                for (in.swiggy.dls.componentkit.orderitemcard.models.g gVar : (List) it.next()) {
                                    if ((gVar instanceof in.swiggy.dls.componentkit.orderitemcard.models.b) && (function0 = ((in.swiggy.dls.componentkit.orderitemcard.models.b) gVar).f81371h) != null) {
                                        function0.invoke();
                                    }
                                }
                            }
                        }
                    }
                    aVar2.X = true;
                }
                return Unit.f87273a;
            case 3:
                androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                lVar.getClass();
                List listS0 = CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(20), arrayList);
                lVar.n(listS0.size(), null, new in.swiggy.address.ui.editaddressV2.j(listS0, 3), new androidx.compose.runtime.internal.f(new in.swiggy.android.compose.instamart.print.composable.u(i3, listS0, listS0), true, 2039820996));
                return Unit.f87273a;
            case 4:
                androidx.compose.foundation.lazy.l lVar2 = (androidx.compose.foundation.lazy.l) obj;
                lVar2.getClass();
                lVar2.n(arrayList.size(), null, new in.swiggy.address.ui.editaddressV2.j(arrayList, 5), new androidx.compose.runtime.internal.f(new in.swiggy.address.ui.editaddressV2.l(arrayList, i4), true, 2039820996));
                return Unit.f87273a;
            case 5:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(!arrayList.contains(str));
            case 6:
                s1 s1Var3 = (s1) obj;
                s1Var3.getClass();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    s1Var3.f((t1) it2.next(), 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                return Unit.f87273a;
            default:
                String str2 = (String) obj;
                str2.getClass();
                arrayList.add(str2);
                return Unit.f87273a;
        }
    }
}
