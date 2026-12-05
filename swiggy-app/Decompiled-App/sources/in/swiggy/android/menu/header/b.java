package in.swiggy.android.menu.header;

import in.swiggy.android.menucommons.datamodel.b1;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55832a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f55832a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f55832a;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.menu.impl.a aVar = ((c) obj4).f55837e;
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                if (fFloatValue != fFloatValue2 || fFloatValue != -1.0f) {
                    aVar.f56022a.setValue(new in.swiggy.android.commons.utils.l(new b1(fFloatValue, fFloatValue2, zBooleanValue)));
                } else if (zBooleanValue) {
                    aVar.a(4);
                } else {
                    aVar.o(true);
                }
                break;
            default:
                h0 h0Var = (h0) obj4;
                float fFloatValue3 = ((Float) obj).floatValue();
                float fFloatValue4 = ((Float) obj2).floatValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                if (fFloatValue3 != fFloatValue4 || fFloatValue3 != -1.0f) {
                    h0Var.U3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new b1(fFloatValue3, fFloatValue4, zBooleanValue2)));
                } else if (zBooleanValue2) {
                    h0Var.U3().a(4);
                } else {
                    h0Var.U3().o(true);
                }
                break;
        }
        return Unit.f87273a;
    }
}
