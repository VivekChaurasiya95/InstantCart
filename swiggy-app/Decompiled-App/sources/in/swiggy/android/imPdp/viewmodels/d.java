package in.swiggy.android.imPdp.viewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52856a;
    public final /* synthetic */ h b;

    public /* synthetic */ d(h hVar, int i2) {
        this.f52856a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f52856a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    hVar.k4();
                }
                break;
            default:
                String str = (String) obj;
                str.getClass();
                hVar.q.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.imPdp.c(str)));
                break;
        }
        return Unit.f87273a;
    }
}
