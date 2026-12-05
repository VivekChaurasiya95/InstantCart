package in.swiggy.android.discovery.gifting;

import in.swiggy.android.dls.compose.tooltip.DismissType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41970a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f41970a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f41970a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((DismissType) obj).getClass();
                ((Function0) obj2).invoke();
                break;
            case 1:
                ((DismissType) obj).getClass();
                ((Function0) obj2).invoke();
                break;
            default:
                in.swiggy.android.imCart.crouton.c cVar = ((f) obj2).a().f51636e;
                cVar.b.f("");
                cVar.f52048a.f(false);
                break;
        }
        return Unit.f87273a;
    }
}
