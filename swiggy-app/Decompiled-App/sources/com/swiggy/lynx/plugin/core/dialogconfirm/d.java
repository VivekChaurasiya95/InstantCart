package com.swiggy.lynx.plugin.core.dialogconfirm;

import com.facebook.appevents.j;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f26972a;
    public static final /* synthetic */ l1 b;

    static {
        d dVar = new d();
        f26972a = dVar;
        l1 l1Var = new l1("com.swiggy.lynx.plugin.core.dialogconfirm.DialogConfirmResponsePayload", dVar, 1);
        l1Var.k("id", false);
        b = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{j.x(z1.f88597a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        l1 l1Var = b;
        kotlinx.serialization.encoding.a aVarB = decoder.b(l1Var);
        boolean z = true;
        int i2 = 0;
        Object objN = null;
        while (z) {
            int iO = aVarB.o(l1Var);
            if (iO == -1) {
                z = false;
            } else {
                if (iO != 0) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                objN = aVarB.n(l1Var, 0, z1.f88597a, objN);
                i2 = 1;
            }
        }
        aVarB.c(l1Var);
        return new f(i2, (String) objN);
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
        bVarB.i(l1Var, 0, z1.f88597a, fVar.f26973a);
        bVarB.c(l1Var);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
