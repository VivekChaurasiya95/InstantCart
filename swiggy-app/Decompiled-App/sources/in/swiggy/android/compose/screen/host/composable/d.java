package in.swiggy.android.compose.screen.host.composable;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34766a;
    public final /* synthetic */ in.swiggy.android.compose.screen.host.model.b b;

    public /* synthetic */ d(in.swiggy.android.compose.screen.host.model.b bVar, int i2) {
        this.f34766a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f34766a;
        in.swiggy.android.compose.screen.host.model.b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.f35291j.invoke();
                break;
            default:
                bVar.f35290i.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
