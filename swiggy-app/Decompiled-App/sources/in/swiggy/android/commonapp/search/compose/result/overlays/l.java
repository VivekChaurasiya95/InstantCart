package in.swiggy.android.commonapp.search.compose.result.overlays;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31651a;
    public final /* synthetic */ kotlinx.coroutines.channels.n b;

    public /* synthetic */ l(kotlinx.coroutines.channels.n nVar, int i2) {
        this.f31651a = i2;
        this.b = nVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f31651a;
        kotlinx.coroutines.channels.n nVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ((kotlinx.coroutines.channels.m) nVar).g(str);
                break;
            default:
                ((kotlinx.coroutines.channels.m) nVar).k0((Throwable) obj);
                break;
        }
        return Unit.f87273a;
    }
}
