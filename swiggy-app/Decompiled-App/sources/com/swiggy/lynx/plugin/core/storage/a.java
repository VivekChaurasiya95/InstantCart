package com.swiggy.lynx.plugin.core.storage;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26996a;
    public static final /* synthetic */ l1 b;

    static {
        a aVar = new a();
        f26996a = aVar;
        l1 l1Var = new l1("com.swiggy.lynx.plugin.core.storage.StorageRequestPayload", aVar, 2);
        l1Var.k("type", false);
        l1Var.k("data", true);
        b = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, new h0(z1Var, z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        l1 l1Var = b;
        kotlinx.serialization.encoding.a aVarB = decoder.b(l1Var);
        boolean z = true;
        int i2 = 0;
        String strM = null;
        Object objX = null;
        while (z) {
            int iO = aVarB.o(l1Var);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(l1Var, 0);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                z1 z1Var = z1.f88597a;
                objX = aVarB.x(l1Var, 1, new h0(z1Var, z1Var), objX);
                i2 |= 2;
            }
        }
        aVarB.c(l1Var);
        return new c(i2, strM, (HashMap) objX);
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
        com.swiggy.lynx.model.request.f.write$Self(cVar, bVarB, l1Var);
        String str = cVar.f26997a;
        HashMap map = cVar.b;
        bVarB.z(l1Var, 0, str);
        if (bVarB.o(l1Var) || !Intrinsics.e(map, new HashMap())) {
            z1 z1Var = z1.f88597a;
            bVarB.C(l1Var, 1, new h0(z1Var, z1Var), map);
        }
        bVarB.c(l1Var);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
