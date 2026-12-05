package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76974a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f76975c;

    public /* synthetic */ k(in.swiggy.android.widget.compose.kit.y yVar, m mVar, int i2) {
        this.f76974a = i2;
        this.b = yVar;
        this.f76975c = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f76974a;
        m mVar = this.f76975c;
        in.swiggy.android.widget.compose.kit.y yVar = this.b;
        switch (i2) {
            case 0:
                yVar.f69998a.invoke(new g(mVar.f77001d));
                break;
            case 1:
                yVar.f69998a.invoke(new f(mVar.f77001d));
                break;
            default:
                yVar.f69998a.invoke(new e(mVar.f77001d));
                break;
        }
        return Unit.f87273a;
    }
}
