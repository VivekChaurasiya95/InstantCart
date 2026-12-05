package in.swiggy.android.food.pageviewmodels;

import in.swiggy.android.mndutils.navigation.b1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50935a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.addressDefaulting.models.i f50936c;

    public /* synthetic */ h(y yVar, in.swiggy.koordinates.addressDefaulting.models.i iVar, int i2) {
        this.f50935a = i2;
        this.b = yVar;
        this.f50936c = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50935a;
        in.swiggy.koordinates.addressDefaulting.models.i iVar = this.f50936c;
        y yVar = this.b;
        switch (i2) {
            case 0:
                yVar.i6(true);
                yVar.U6(iVar);
                break;
            case 1:
                iVar.getClass();
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(new b1(iVar)));
                break;
            default:
                yVar.T6(iVar, yVar.r6);
                break;
        }
        return Unit.f87273a;
    }
}
