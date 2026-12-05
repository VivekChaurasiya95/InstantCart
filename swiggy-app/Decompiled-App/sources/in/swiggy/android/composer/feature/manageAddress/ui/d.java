package in.swiggy.android.composer.feature.manageAddress.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38006a;
    public final /* synthetic */ in.swiggy.android.composer.feature.manageAddress.state.c b;

    public /* synthetic */ d(in.swiggy.android.composer.feature.manageAddress.state.c cVar, int i2) {
        this.f38006a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f38006a;
        in.swiggy.android.composer.feature.manageAddress.state.c cVar = this.b;
        switch (i2) {
            case 0:
                cVar.f37982e.invoke();
                break;
            case 1:
                cVar.f37982e.invoke();
                break;
            default:
                cVar.f37983f.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
