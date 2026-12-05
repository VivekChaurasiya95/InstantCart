package in.swiggy.android.widget.rxcards.explicitsignals.helper;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77933a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f77933a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f77933a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                cVar.w = true;
                break;
            default:
                cVar.v.f(false);
                in.swiggy.android.analytics.interfaces.a aVar = cVar.f77936d;
                aVar.d(aVar.v(cVar.f77939g, cVar.f77938f, "click-close-explicit-half-card", cVar.f77937e.getData().mId, cVar.f77944l));
                break;
        }
        return Unit.f87273a;
    }
}
