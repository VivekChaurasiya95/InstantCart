package in.swiggy.android.track.v4.viewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67609a;
    public final /* synthetic */ r b;

    public /* synthetic */ q(r rVar, int i2) {
        this.f67609a = i2;
        this.b = rVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67609a;
        r rVar = this.b;
        switch (i2) {
            case 0:
                rVar.t.invoke();
                break;
            default:
                rVar.s.setValue(Boolean.TRUE);
                break;
        }
        return Unit.f87273a;
    }
}
