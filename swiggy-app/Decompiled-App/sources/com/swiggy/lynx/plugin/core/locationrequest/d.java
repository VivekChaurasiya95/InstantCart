package com.swiggy.lynx.plugin.core.locationrequest;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.x;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f26979a;
    public static final /* synthetic */ l1 b;

    static {
        d dVar = new d();
        f26979a = dVar;
        l1 l1Var = new l1("com.swiggy.lynx.plugin.core.locationrequest.LocationResponsePayload", dVar, 2);
        l1Var.k(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, false);
        l1Var.k(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, false);
        b = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        x xVar = x.f88583a;
        return new KSerializer[]{xVar, xVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        l1 l1Var = b;
        kotlinx.serialization.encoding.a aVarB = decoder.b(l1Var);
        int i2 = 0;
        double dC = 0.0d;
        double dC2 = 0.0d;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(l1Var);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                dC = aVarB.C(l1Var, 0);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                dC2 = aVarB.C(l1Var, 1);
                i2 |= 2;
            }
        }
        aVarB.c(l1Var);
        return new f(i2, dC, dC2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        l1 l1Var = b;
        kotlinx.serialization.encoding.b bVarB = encoder.b(l1Var);
        bVarB.E(l1Var, 0, fVar.f26980a);
        bVarB.E(l1Var, 1, fVar.b);
        bVarB.c(l1Var);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
