package com.swiggy.lynx.webinterface;

import in.juspay.hypersdk.core.PaymentConstants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.s;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f {
    public static arrow.core.c a(z zVar, com.swiggy.lynx.plugin.d dVar, String str) {
        zVar.getClass();
        dVar.getClass();
        str.getClass();
        l lVar = (l) zVar.get(PaymentConstants.PAYLOAD);
        String string = lVar != null ? lVar.toString() : null;
        kotlinx.serialization.b bVar = dVar.b;
        if (string == null) {
            return new arrow.core.a(new com.swiggy.lynx.exception.c(str));
        }
        try {
            return new arrow.core.b(s.a(WebInterfaceUtility$getPayloadFromJson$1.b).b(string, bVar));
        } catch (SerializationException e2) {
            return new arrow.core.a(new com.swiggy.lynx.exception.d(str, e2.getMessage()));
        }
    }

    public static /* synthetic */ void b(a aVar, String str, String str2, Object obj, KSerializer kSerializer, int i2) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        aVar.b(str, 0, str2, obj, kSerializer);
    }
}
