package com.swiggy.lynx.model.request;

import in.juspay.hypersdk.core.PaymentConstants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26936a;
    public static final /* synthetic */ l1 b;

    static {
        a aVar = new a();
        f26936a = aVar;
        l1 l1Var = new l1("com.swiggy.lynx.model.request.LynxRequest", aVar, 3);
        l1Var.k("type", false);
        l1Var.k("requestId", false);
        l1Var.k(PaymentConstants.PAYLOAD, false);
        b = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{com.swiggy.lynx.plugin.b.f26941a, z1.f88597a, d.f26939a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        l1 l1Var = b;
        kotlinx.serialization.encoding.a aVarB = decoder.b(l1Var);
        boolean z = true;
        int i2 = 0;
        Object objX = null;
        String strM = null;
        Object objX2 = null;
        while (z) {
            int iO = aVarB.o(l1Var);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                objX = aVarB.x(l1Var, 0, com.swiggy.lynx.plugin.b.f26941a, objX);
                i2 |= 1;
            } else if (iO == 1) {
                strM = aVarB.m(l1Var, 1);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                objX2 = aVarB.x(l1Var, 2, d.f26939a, objX2);
                i2 |= 4;
            }
        }
        aVarB.c(l1Var);
        return new c(i2, (com.swiggy.lynx.plugin.d) objX, strM, (f) objX2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        l1 l1Var = b;
        kotlinx.serialization.encoding.b bVarB = encoder.b(l1Var);
        bVarB.C(l1Var, 0, com.swiggy.lynx.plugin.b.f26941a, cVar.f26937a);
        bVarB.z(l1Var, 1, cVar.b);
        bVarB.C(l1Var, 2, d.f26939a, cVar.f26938c);
        bVarB.c(l1Var);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
