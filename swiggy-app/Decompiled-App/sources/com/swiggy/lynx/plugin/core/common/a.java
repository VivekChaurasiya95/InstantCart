package com.swiggy.lynx.plugin.core.common;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
    public static final a f26955a;
    public static final /* synthetic */ l1 b;

    static {
        a aVar = new a();
        f26955a = aVar;
        l1 l1Var = new l1("com.swiggy.lynx.plugin.core.common.ButtonMeta", aVar, 3);
        l1Var.k("id", false);
        l1Var.k(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, false);
        l1Var.k("type", false);
        b = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        l1 l1Var = b;
        kotlinx.serialization.encoding.a aVarB = decoder.b(l1Var);
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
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
                strM3 = aVarB.m(l1Var, 2);
                i2 |= 4;
            }
        }
        aVarB.c(l1Var);
        return new c(i2, strM, strM2, strM3);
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
        bVarB.z(l1Var, 0, cVar.f26956a);
        bVarB.z(l1Var, 1, cVar.b);
        bVarB.z(l1Var, 2, cVar.f26957c);
        bVarB.c(l1Var);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
