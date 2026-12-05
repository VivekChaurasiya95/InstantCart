package in.swiggy.grouporder;

import in.swiggy.grouporder.states.InteractionType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84506a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f84507c;

    public /* synthetic */ g(k kVar, String str, int i2) {
        this.f84506a = i2;
        this.b = kVar;
        this.f84507c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f84506a;
        String str = this.f84507c;
        k kVar = this.b;
        switch (i2) {
            case 0:
                InteractionType interactionType = kVar.s;
                m mVar = kVar.f84518g;
                in.swiggy.grouporder.analytics.a aVar = kVar.f84520i;
                if (interactionType == InteractionType.DELETE) {
                    String str2 = mVar.s;
                    if (str2 == null) {
                        str2 = "";
                    }
                    aVar.a(str2);
                }
                String str3 = mVar.s;
                aVar.e(str3 != null ? str3 : "", str);
                kVar.L3();
                break;
            default:
                in.swiggy.grouporder.analytics.a aVar2 = kVar.f84520i;
                aVar2.getClass();
                in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f84381a;
                aVar3.d(aVar3.q("menu", "click-grp-order-half-card-item", "close-loading-qr-code", "-", in.swiggy.grouporder.analytics.a.b(aVar2, str)));
                kVar.L3();
                break;
        }
        return Unit.f87273a;
    }
}
