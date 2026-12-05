package com.swiggy.android.dw.schema.model.v2.state;

import com.facebook.appevents.j;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f26106a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f26106a = dVar;
        l1 l1Var = new l1("com.swiggy.android.dw.schema.model.v2.state.StateTransition", dVar, 3);
        l1Var.k("fs", false);
        l1Var.k("ts", false);
        l1Var.k("tg", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{j.x(z1Var), z1Var, g.f26109a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        String strM = null;
        i iVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else if (iO == 1) {
                strM = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iVar = (i) aVarB.x(serialDescriptor, 2, g.f26109a, iVar);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new f(i2, str, strM, iVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.i(serialDescriptor, 0, z1.f88597a, fVar.f26107a);
        bVarB.z(serialDescriptor, 1, fVar.b);
        bVarB.C(serialDescriptor, 2, g.f26109a, fVar.f26108c);
        bVarB.c(serialDescriptor);
    }
}
