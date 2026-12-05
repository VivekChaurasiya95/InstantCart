package in.swiggy.android.locationhalfcard.viewmodels;

import in.swiggy.android.commons.utils.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55555a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f55555a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f55555a;
        f fVar = this.b;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i2) {
            case 0:
                fVar.n = zBooleanValue;
                w.e("LocationGPSOffViewModel", "constructor init : " + zBooleanValue);
                break;
            default:
                fVar.o = zBooleanValue;
                break;
        }
        return Unit.f87273a;
    }
}
