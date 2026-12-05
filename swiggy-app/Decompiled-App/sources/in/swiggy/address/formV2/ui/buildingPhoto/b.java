package in.swiggy.address.formV2.ui.buildingPhoto;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28145a;
    public final /* synthetic */ in.swiggy.address.formV2.actionHandler.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f28146c;

    public /* synthetic */ b(in.swiggy.address.formV2.actionHandler.b bVar, h1 h1Var, int i2) {
        this.f28145a = i2;
        this.b = bVar;
        this.f28146c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f28145a;
        h1 h1Var = this.f28146c;
        in.swiggy.address.formV2.actionHandler.b bVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.address.formV2.analytics.b bVar2 = bVar.f27832a.f27868i;
                bVar2.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar2, "click-building-photo", null, null, 14);
                h1Var.setValue(Boolean.TRUE);
                break;
            default:
                in.swiggy.address.formV2.analytics.b bVar3 = bVar.f27832a.f27868i;
                bVar3.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar3, "click-building-photo", null, null, 14);
                h1Var.setValue(Boolean.TRUE);
                break;
        }
        return Unit.f87273a;
    }
}
