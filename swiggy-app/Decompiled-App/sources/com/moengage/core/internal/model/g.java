package com.moengage.core.internal.model;

import com.newrelic.agent.android.util.Constants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.b0;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f24339a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        g gVar = new g();
        f24339a = gVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.Event", gVar, 4);
        l1Var.k("name", false);
        l1Var.k(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, false);
        l1Var.k("time", true);
        l1Var.k("isInteractiveEvent", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{z1.f88597a, b0.f88607a, v0.f88578a, kotlinx.serialization.internal.h.f88527a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        boolean z = false;
        String strM = null;
        z zVar = null;
        long jG = 0;
        boolean z2 = true;
        while (z2) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z2 = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                zVar = (z) aVarB.x(serialDescriptor, 1, b0.f88607a, zVar);
                i2 |= 2;
            } else if (iO == 2) {
                jG = aVarB.g(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                z = aVarB.z(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new i(i2, strM, zVar, jG, z);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        String str = iVar.f24340a;
        boolean z = iVar.f24343e;
        long j2 = iVar.f24342d;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.C(serialDescriptor, 1, b0.f88607a, iVar.b);
        if (bVarB.o(serialDescriptor) || j2 != System.currentTimeMillis()) {
            bVarB.F(serialDescriptor, 2, j2);
        }
        if (bVarB.o(serialDescriptor) || z != new com.moengage.core.internal.j().e(iVar.f24341c)) {
            bVarB.y(serialDescriptor, 3, z);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
