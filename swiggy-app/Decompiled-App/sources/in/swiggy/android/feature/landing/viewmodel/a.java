package in.swiggy.android.feature.landing.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49352a;
    public final /* synthetic */ f b;

    public /* synthetic */ a(f fVar, int i2) {
        this.f49352a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f49352a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                fVar.p1 = true;
                return Unit.f87273a;
            default:
                return new in.swiggy.android.feature.home.viewmodel.a(fVar.V3(), fVar.f4());
        }
    }
}
