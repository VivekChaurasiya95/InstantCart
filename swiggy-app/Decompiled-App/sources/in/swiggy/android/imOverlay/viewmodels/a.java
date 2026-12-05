package in.swiggy.android.imOverlay.viewmodels;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52711a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ a(int i2, Function1 function1) {
        this.f52711a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f52711a;
        c cVar = (c) this.b;
        switch (i2) {
            case 0:
                cVar.invoke(obj);
                break;
            default:
                cVar.invoke(obj);
                break;
        }
    }
}
