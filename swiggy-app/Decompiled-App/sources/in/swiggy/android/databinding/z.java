package in.swiggy.android.databinding;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class z implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41376a;
    public in.swiggy.android.feature.explicitSignals.viewmodels.b b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f41376a) {
            case 0:
                this.b.f48682h.postValue(Boolean.TRUE);
                break;
            default:
                this.b.f48684j.postValue(Boolean.TRUE);
                break;
        }
        return null;
    }
}
