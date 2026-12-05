package in.swiggy.android.menupage.widgetviewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57018a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f57018a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f57018a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) obj;
                hVar.f57020c.invoke(hVar);
                break;
            default:
                ((r) obj).f57076e.f(false);
                break;
        }
        return Unit.f87273a;
    }
}
