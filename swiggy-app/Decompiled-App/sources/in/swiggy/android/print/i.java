package in.swiggy.android.print;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62331a;
    public final /* synthetic */ o b;

    public /* synthetic */ i(o oVar, int i2) {
        this.f62331a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f62331a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                return oVar.f62338f.f(com.bumptech.glide.d.Q());
            default:
                oVar.p.setValue(CollectionsKt.E0(oVar.B.values()));
                return Unit.f87273a;
        }
    }
}
