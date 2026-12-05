package in.swiggy.android.swiggylynx.plugin.irctcplugin;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.irctcplugin.payload.IrctcDataRequestPayload;
import in.swiggy.android.swiggylynx.plugin.irctcplugin.payload.IrctcDataResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d {

    @NotNull
    public static final a Companion = a.f65370a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        f fVar = cVar.f26938c;
        String str = cVar.b;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            fVar.getClass();
            str.getClass();
            ((d) this).b.h(new c(swiggyLynxWebView, str));
            return;
        }
        if (Intrinsics.e(dVar, a.f65371c)) {
            fVar.getClass();
            str.getClass();
            swiggyLynxWebView.b(str, 0, null, new IrctcDataResponsePayload(((d) this).b.b()), IrctcDataResponsePayload.INSTANCE.serializer());
            return;
        }
        if (!Intrinsics.e(dVar, a.f65372d)) {
            if (Intrinsics.e(dVar, a.f65373e)) {
                fVar.getClass();
                str.getClass();
                com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
                ((d) this).f65378d.invoke();
                return;
            }
            if (Intrinsics.e(dVar, a.f65374f)) {
                str.getClass();
                in.swiggy.android.pnrscan_kit.b bVar = ((d) this).f65379e;
                if (bVar != null) {
                    bVar.Z(swiggyLynxWebView, str);
                    return;
                } else {
                    com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.b(str, 0, "PNR scan not available", aVar2, aVar2.serializer());
                    return;
                }
            }
            return;
        }
        fVar.getClass();
        d dVar2 = (d) this;
        str.getClass();
        in.swiggy.android.tejas.feature.irctc.b bVar2 = ((IrctcDataRequestPayload) fVar).f65380a;
        if (bVar2 != null) {
            in.swiggy.android.tejas.feature.irctc.a aVar3 = dVar2.b;
            in.swiggy.android.tejas.feature.irctc.b bVarB = aVar3.b();
            if (!Intrinsics.e(bVarB.getEncodedIrctcData(), bVar2.getEncodedIrctcData()) || !Intrinsics.e(bVarB.getPhoneNo(), bVar2.getPhoneNo()) || !Intrinsics.e(bVarB.getPlatformNo(), bVar2.getPlatformNo()) || !Intrinsics.e(bVarB.getCoach(), bVar2.getCoach()) || !Intrinsics.e(bVarB.getBerth(), bVar2.getBerth()) || !Intrinsics.e(bVarB.getStationName(), bVar2.getStationName()) || !Intrinsics.e(bVarB.getTrainStartDate(), bVar2.getTrainStartDate()) || !Intrinsics.e(bVarB.getSourceStationCode(), bVar2.getSourceStationCode()) || !Intrinsics.e(bVarB.getTrainNumber(), bVar2.getTrainNumber()) || !Intrinsics.e(bVarB.getTrainName(), bVar2.getTrainName())) {
                aVar3.g(bVar2);
            }
        }
        com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar4, aVar4.serializer());
        dVar2.f65377c.invoke();
    }
}
