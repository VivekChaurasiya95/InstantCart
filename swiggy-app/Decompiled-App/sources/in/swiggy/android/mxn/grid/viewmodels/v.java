package in.swiggy.android.mxn.grid.viewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59718a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v(Object obj, int i2) {
        this.f59718a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f59718a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                Function1 function1 = ((w) obj2).w;
                bool.getClass();
                ((GridMediaSectionViewModel$initData$1$gridWidgetVideoViewModel$2) function1).invoke(bool);
                return Unit.f87273a;
            default:
                int iIntValue = ((Integer) obj).intValue();
                int i3 = 0;
                for (Object obj3 : ((o) obj2).F) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.widget.commons.d dVar = (in.swiggy.android.widget.commons.d) obj3;
                    if ((dVar instanceof n) && i3 != iIntValue) {
                        ((n) dVar).w2.f(4);
                    }
                    i3 = i4;
                }
                return Unit.f87273a;
        }
    }
}
