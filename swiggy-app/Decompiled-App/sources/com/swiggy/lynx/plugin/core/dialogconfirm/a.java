package com.swiggy.lynx.plugin.core.dialogconfirm;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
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
    public static final a f26969a;
    public static final /* synthetic */ l1 b;

    static {
        a aVar = new a();
        f26969a = aVar;
        l1 l1Var = new l1("com.swiggy.lynx.plugin.core.dialogconfirm.DialogConfirmRequestPayload", aVar, 3);
        l1Var.k("message", false);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k("buttonLabels", false);
        b = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.e eVar = new kotlinx.serialization.internal.e(com.swiggy.lynx.plugin.core.common.a.f26955a, 0);
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, eVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        l1 l1Var = b;
        kotlinx.serialization.encoding.a aVarB = decoder.b(l1Var);
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        Object objX = null;
        while (z) {
            int iO = aVarB.o(l1Var);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(l1Var, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM2 = aVarB.m(l1Var, 1);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                objX = aVarB.x(l1Var, 2, new kotlinx.serialization.internal.e(com.swiggy.lynx.plugin.core.common.a.f26955a, 0), objX);
                i2 |= 4;
            }
        }
        aVarB.c(l1Var);
        return new c(i2, strM, strM2, (List) objX);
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
        bVarB.z(l1Var, 0, cVar.f26970a);
        bVarB.z(l1Var, 1, cVar.b);
        bVarB.C(l1Var, 2, new kotlinx.serialization.internal.e(com.swiggy.lynx.plugin.core.common.a.f26955a, 0), cVar.f26971c);
        bVarB.c(l1Var);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
