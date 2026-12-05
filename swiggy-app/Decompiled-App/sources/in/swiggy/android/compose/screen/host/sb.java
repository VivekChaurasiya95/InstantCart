package in.swiggy.android.compose.screen.host;

import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final class sb implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35580a;
    public final /* synthetic */ tb b;

    public /* synthetic */ sb(tb tbVar, int i2) {
        this.f35580a = i2;
        this.b = tbVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        switch (this.f35580a) {
            case 0:
                this.b.d();
                break;
            default:
                this.b.d();
                break;
        }
        return Unit.f87273a;
    }
}
