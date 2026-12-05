package in.swiggy.android.accounts.components.ui.header;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29472a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.accounts.components.data.header.t f29473c;

    public /* synthetic */ r(Function0 function0, in.swiggy.android.accounts.components.data.header.t tVar, int i2) {
        this.f29472a = i2;
        this.b = function0;
        this.f29473c = tVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29472a;
        in.swiggy.android.accounts.components.data.header.t tVar = this.f29473c;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                function0.invoke();
                tVar.f29395i.invoke();
                break;
            default:
                function0.invoke();
                tVar.f29395i.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
