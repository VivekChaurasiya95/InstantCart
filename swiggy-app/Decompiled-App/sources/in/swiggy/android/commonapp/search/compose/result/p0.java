package in.swiggy.android.commonapp.search.compose.result;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class p0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31679a;
    public final /* synthetic */ io.reactivex.disposables.d b;

    public /* synthetic */ p0(io.reactivex.disposables.d dVar, int i2) {
        this.f31679a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f31679a;
        io.reactivex.disposables.d dVar = this.b;
        switch (i2) {
            case 0:
                dVar.dispose();
                break;
            default:
                dVar.dispose();
                break;
        }
        return Unit.f87273a;
    }
}
