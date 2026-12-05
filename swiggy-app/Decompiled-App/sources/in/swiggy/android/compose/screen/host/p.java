package in.swiggy.android.compose.screen.host;

import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35353a;
    public final /* synthetic */ q b;

    public /* synthetic */ p(q qVar, int i2) {
        this.f35353a = i2;
        this.b = qVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f35353a;
        q qVar = this.b;
        switch (i2) {
            case 0:
                ((Boolean) obj).getClass();
                if (qVar.b) {
                    ((ComposeCollectionViewModel$contextRefreshController$2) qVar.f35423a).invoke();
                } else {
                    qVar.f35424c = true;
                }
                break;
            default:
                if (qVar.b) {
                    ((ComposeCollectionViewModel$contextRefreshController$2) qVar.f35423a).invoke();
                } else {
                    qVar.f35424c = true;
                }
                break;
        }
        return Unit.f87273a;
    }
}
