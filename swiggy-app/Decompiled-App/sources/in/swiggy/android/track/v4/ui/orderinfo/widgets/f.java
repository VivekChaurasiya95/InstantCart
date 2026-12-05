package in.swiggy.android.track.v4.ui.orderinfo.widgets;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67324a;
    public final /* synthetic */ in.swiggy.android.track.v4.data.trackactions.h b;

    public /* synthetic */ f(in.swiggy.android.track.v4.data.trackactions.h hVar, int i2) {
        this.f67324a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67324a;
        in.swiggy.android.track.v4.data.trackactions.h hVar = this.b;
        switch (i2) {
            case 0:
                hVar.b.invoke();
                break;
            default:
                hVar.b.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
