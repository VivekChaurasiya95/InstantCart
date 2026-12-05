package in.swiggy.android.compose.search.cart;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36027a;
    public final /* synthetic */ h b;

    public /* synthetic */ f(h hVar, int i2) {
        this.f36027a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f36027a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                hVar.c(str, "-", true);
                break;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                hVar.c(str2, "no", false);
                break;
            case 2:
                hVar.d();
                break;
            default:
                hVar.d();
                break;
        }
        return Unit.f87273a;
    }
}
