package in.swiggy.android.foodcart.plugins;

import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.UpdateLocalCartRequestPayload;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51227a = 1;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UpdateLocalCartRequestPayload f51228c;

    public /* synthetic */ c(f fVar, UpdateLocalCartRequestPayload updateLocalCartRequestPayload) {
        this.b = fVar;
        this.f51228c = updateLocalCartRequestPayload;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f51227a;
        UpdateLocalCartRequestPayload updateLocalCartRequestPayload = this.f51228c;
        f fVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.feature.irctc.b bVar = updateLocalCartRequestPayload.b.D;
                if (bVar == null) {
                    return null;
                }
                in.swiggy.android.tejas.feature.irctc.a.i(fVar.p, bVar.getEncodedIrctcData(), bVar.getPhoneNo(), bVar.getPlatformNo(), bVar.getBerth(), bVar.getCoach(), bVar.getStationName(), 960);
                return Unit.f87273a;
            default:
                fVar.O(updateLocalCartRequestPayload, true);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, f fVar) {
        this.f51228c = updateLocalCartRequestPayload;
        this.b = fVar;
    }
}
