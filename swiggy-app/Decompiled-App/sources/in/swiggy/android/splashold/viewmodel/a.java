package in.swiggy.android.splashold.viewmodel;

import in.swiggy.android.commons.utils.l;
import in.swiggy.android.splashcommon.models.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64610a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f64610a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f64610a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.H = true;
                if (bVar.I) {
                    bVar.E.f(true);
                }
                return Unit.f87273a;
            case 1:
                bVar.z.setValue(new l(j.f64536a));
                return Unit.f87273a;
            default:
                bVar.G.f(0);
                in.swiggy.android.splashcommon.models.a aVar = bVar.p;
                if (aVar == null) {
                    Intrinsics.l("splashAppAssetReference");
                    throw null;
                }
                bVar.F.f(aVar.f64522g.intValue());
                return Unit.f87273a;
        }
    }
}
