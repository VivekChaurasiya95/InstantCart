package in.swiggy.android.swiggylynx.plugin.frequencyCapping;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface d extends in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d {

    @NotNull
    public static final c Companion = c.f65336a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        com.swiggy.lynx.webinterface.a aVar;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        Companion.getClass();
        if (!Intrinsics.e(dVar, c.b)) {
            return;
        }
        f fVar = cVar.f26938c;
        fVar.getClass();
        FrequencyCappingPayload frequencyCappingPayload = (FrequencyCappingPayload) fVar;
        String str = cVar.b;
        b bVar = (b) this;
        str.getClass();
        try {
            in.swiggy.android.cappingsdk.b bVar2 = bVar.b;
            CappingMode cappingMode = frequencyCappingPayload.getFrequencyCappingInfo().getFrequencyCapping().f65331c;
            String entityType = frequencyCappingPayload.getFrequencyCappingInfo().getEntityType();
            bVar2.c(cappingMode, new in.swiggy.android.cappingsdk.a(frequencyCappingPayload.getFrequencyCappingInfo().getEntityId(), entityType, new in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping(frequencyCappingPayload.getFrequencyCappingInfo().getFrequencyCapping().getCappingEnabled(), frequencyCappingPayload.getFrequencyCappingInfo().getFrequencyCapping().getCappingMode()), frequencyCappingPayload.getFrequencyCappingInfo().getIsRealTime()));
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            aVar = swiggyLynxWebView;
            try {
                aVar.b(str, 0, null, aVar2, aVar2.serializer());
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                w.l("FrequencyCapPlugin", exc);
                String message = exc.getMessage();
                com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                aVar.a(str, 1, message, aVar3, aVar3.serializer());
            }
        } catch (Exception e3) {
            e = e3;
            aVar = swiggyLynxWebView;
        }
    }
}
