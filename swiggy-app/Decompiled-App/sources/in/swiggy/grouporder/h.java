package in.swiggy.grouporder;

import in.swiggy.grouporder.states.InteractionType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84508a;
    public final /* synthetic */ InteractionType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f84509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f84510d;

    public /* synthetic */ h(InteractionType interactionType, k kVar, String str, int i2) {
        this.f84508a = i2;
        this.b = interactionType;
        this.f84509c = kVar;
        this.f84510d = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f84508a;
        String str = this.f84510d;
        k kVar = this.f84509c;
        InteractionType interactionType = this.b;
        switch (i2) {
            case 0:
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
                if (str3 == null) {
                    str3 = "";
                }
                aVar.e(str3, str);
                String str4 = mVar.s;
                String str5 = str4 != null ? str4 : "";
                in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f84381a;
                aVar2.d(aVar2.i("menu", "click-host-end-grp-cart-half-card", "go-back", "-", in.swiggy.grouporder.analytics.a.b(aVar, str5), aVar.c()));
                kVar.L3();
                break;
            default:
                m mVar2 = kVar.f84518g;
                in.swiggy.grouporder.analytics.a aVar3 = kVar.f84520i;
                if (interactionType == InteractionType.DELETE) {
                    String str6 = mVar2.s;
                    if (str6 == null) {
                        str6 = "";
                    }
                    aVar3.a(str6);
                }
                String str7 = mVar2.s;
                aVar3.e(str7 != null ? str7 : "", str);
                kVar.L3();
                break;
        }
        return Unit.f87273a;
    }
}
