package in.swiggy.android.dodigitalmenu.ui.compose;

import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.work.impl.model.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46172a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f46173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f46174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f46175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f46176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f46177g;

    public /* synthetic */ i(t1 t1Var, t1 t1Var2, int i2, int i3, t1 t1Var3, int i4) {
        this.f46175e = t1Var;
        this.f46176f = t1Var2;
        this.b = i2;
        this.f46173c = i3;
        this.f46177g = t1Var3;
        this.f46174d = i4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f46172a;
        int i3 = this.f46174d;
        Object obj2 = this.f46177g;
        int i4 = this.f46173c;
        int i5 = this.b;
        Object obj3 = this.f46176f;
        Object obj4 = this.f46175e;
        switch (i2) {
            case 0:
                ArrayList arrayList = (ArrayList) obj3;
                List list = (List) obj2;
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                int i6 = k.f46183a[((DMArrowDirection) obj4).ordinal()];
                if (i6 == 1) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        s1Var.f((t1) it.next(), 0, i5 - i4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        s1Var.f((t1) it2.next(), 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                } else {
                    if (i6 != 2) {
                        p.j();
                        return null;
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        s1Var.f((t1) it3.next(), 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        s1Var.f((t1) it4.next(), 0, i3 - i4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                }
                return Unit.f87273a;
            default:
                t1 t1Var = (t1) obj4;
                s1 s1Var2 = (s1) obj;
                s1Var2.getClass();
                s1.k(s1Var2, t1Var, 0, 0);
                s1.k(s1Var2, (t1) obj3, t1Var.f7711a + i5, i4);
                s1.k(s1Var2, (t1) obj2, 0, i3);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ i(DMArrowDirection dMArrowDirection, ArrayList arrayList, List list, int i2, int i3, int i4) {
        this.f46175e = dMArrowDirection;
        this.f46176f = arrayList;
        this.f46177g = list;
        this.b = i2;
        this.f46173c = i3;
        this.f46174d = i4;
    }
}
