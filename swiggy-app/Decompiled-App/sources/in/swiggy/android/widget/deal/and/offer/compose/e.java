package in.swiggy.android.widget.deal.and.offer.compose;

import androidx.compose.foundation.pager.a0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import in.swiggy.android.widget.compose.kit.y;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70049a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.deal.and.offer.compose.kit.l f70050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f70051d;

    public /* synthetic */ e(int i2, y yVar, in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar, List list) {
        this.f70049a = i2;
        this.b = list;
        this.f70050c = lVar;
        this.f70051d = yVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2 = this.f70049a;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        final y yVar = this.f70051d;
        in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar = this.f70050c;
        final List list = this.b;
        final int i3 = 0;
        final int i4 = 1;
        switch (i2) {
            case 0:
                final int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) obj4).intValue();
                ((a0) obj).getClass();
                in.swiggy.android.widget.deal.and.offer.compose.kit.c cVar = (in.swiggy.android.widget.deal.and.offer.compose.kit.c) list.get(iIntValue);
                float f2 = lVar.q;
                boolean z = lVar.r;
                i0 i0Var = (i0) ((androidx.compose.runtime.m) obj3);
                int i5 = (i0Var.g(yVar) ? 1 : 0) | (i0Var.i(list) ? 1 : 0);
                if ((((iIntValue2 & 112) ^ 48) <= 32 || !i0Var.e(iIntValue)) && (iIntValue2 & 48) != 32) {
                    i4 = 0;
                }
                int i6 = i5 | i4;
                Object objU = i0Var.U();
                if (i6 != 0 || objU == w0Var) {
                    objU = new Function0() { // from class: in.swiggy.android.widget.deal.and.offer.compose.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i7 = i3;
                            int i8 = iIntValue;
                            List list2 = list;
                            y yVar2 = yVar;
                            switch (i7) {
                                case 0:
                                    yVar2.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.e(((in.swiggy.android.widget.deal.and.offer.compose.kit.c) list2.get(i8)).f70088a));
                                    break;
                                default:
                                    yVar2.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.e(((in.swiggy.android.widget.deal.and.offer.compose.kit.c) list2.get(i8)).f70088a));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU);
                }
                r.b(cVar, f2, z, 8.0f, (Function0) objU, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 3072, 480);
                break;
            default:
                final int iIntValue3 = ((Integer) obj2).intValue();
                int iIntValue4 = ((Integer) obj4).intValue();
                ((a0) obj).getClass();
                in.swiggy.android.widget.deal.and.offer.compose.kit.c cVar2 = (in.swiggy.android.widget.deal.and.offer.compose.kit.c) list.get(iIntValue3);
                float f3 = lVar.q;
                boolean z2 = lVar.r;
                float f4 = r.L;
                float f5 = r.K;
                float f6 = r.v;
                i0 i0Var2 = (i0) ((androidx.compose.runtime.m) obj3);
                int i7 = (i0Var2.g(yVar) ? 1 : 0) | (i0Var2.i(list) ? 1 : 0) | (((((iIntValue4 & 112) ^ 48) > 32 && i0Var2.e(iIntValue3)) || (iIntValue4 & 48) == 32) ? 1 : 0);
                Object objU2 = i0Var2.U();
                if (i7 != 0 || objU2 == w0Var) {
                    objU2 = new Function0() { // from class: in.swiggy.android.widget.deal.and.offer.compose.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i8 = i4;
                            int i9 = iIntValue3;
                            List list2 = list;
                            y yVar2 = yVar;
                            switch (i8) {
                                case 0:
                                    yVar2.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.e(((in.swiggy.android.widget.deal.and.offer.compose.kit.c) list2.get(i9)).f70088a));
                                    break;
                                default:
                                    yVar2.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.e(((in.swiggy.android.widget.deal.and.offer.compose.kit.c) list2.get(i9)).f70088a));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(objU2);
                }
                r.b(cVar2, f3, z2, f4, (Function0) objU2, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, i0Var2, 100862976, 192);
                break;
        }
        return Unit.f87273a;
    }
}
