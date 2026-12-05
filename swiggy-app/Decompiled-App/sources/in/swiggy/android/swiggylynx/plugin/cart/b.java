package in.swiggy.android.swiggylynx.plugin.cart;

import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.UpdateLocalCartRequestPayload;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65010a = 1;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UpdateLocalCartRequestPayload f65011c;

    public /* synthetic */ b(e eVar, UpdateLocalCartRequestPayload updateLocalCartRequestPayload) {
        this.b = eVar;
        this.f65011c = updateLocalCartRequestPayload;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f65010a;
        UpdateLocalCartRequestPayload updateLocalCartRequestPayload = this.f65011c;
        e eVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.feature.irctc.b bVar = updateLocalCartRequestPayload.b.D;
                if (bVar == null) {
                    return null;
                }
                in.swiggy.android.tejas.feature.irctc.a.i(eVar.n, bVar.getEncodedIrctcData(), bVar.getPhoneNo(), bVar.getPlatformNo(), bVar.getBerth(), bVar.getCoach(), bVar.getStationName(), 960);
                return Unit.f87273a;
            default:
                eVar.R(updateLocalCartRequestPayload, true);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, e eVar) {
        this.f65011c = updateLocalCartRequestPayload;
        this.b = eVar;
    }
}
