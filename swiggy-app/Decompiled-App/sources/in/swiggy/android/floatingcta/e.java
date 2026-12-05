package in.swiggy.android.floatingcta;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50727a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f50727a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        int i2 = this.f50727a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                g gVar = (g) obj;
                q0 q0Var = gVar.f50734f;
                Boolean bool = Boolean.TRUE;
                q0Var.getClass();
                q0Var.l(null, bool);
                gVar.d(gVar.F);
                in.swiggy.android.analytics.interfaces.a aVar = gVar.f50730a;
                Function0 function0 = gVar.D;
                if (function0 == null || (str = (String) function0.invoke()) == null) {
                    str = "";
                }
                gVar.f50730a.d(aVar.f(9999, str, "click-explore-fab", "-", "-"));
                break;
            case 1:
                ((g) obj).b();
                break;
            default:
                a aVar2 = (a) obj;
                ((FloatingCtaUseCase$buildSectionIndexFromAnchors$2$1) aVar2.f50707c).invoke(aVar2);
                break;
        }
        return Unit.f87273a;
    }
}
