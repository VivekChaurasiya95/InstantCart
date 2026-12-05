package com.moengage.core.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23921a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f23921a = aVar;
        l1 l1Var = new l1("com.moengage.core.config.CardConfig", aVar, 4);
        l1Var.k("cardPlaceHolderImage", true);
        l1Var.k("inboxEmptyImage", true);
        l1Var.k("cardsDateFormat", true);
        l1Var.k("isSwipeRefreshEnabled", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.o0 o0Var = kotlinx.serialization.internal.o0.f88561a;
        return new KSerializer[]{o0Var, o0Var, z1.f88597a, kotlinx.serialization.internal.h.f88527a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        boolean z2 = false;
        String strM = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iK = aVarB.k(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                iK2 = aVarB.k(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                strM = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                z2 = aVarB.z(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, iK, iK2, strM, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        boolean z = cVar.f23927d;
        String str = cVar.f23926c;
        int i2 = cVar.b;
        int i3 = cVar.f23925a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || i3 != -1) {
            bVarB.u(0, i3, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i2 != -1) {
            bVarB.u(1, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "MMM dd, hh:mm a")) {
            bVarB.z(serialDescriptor, 2, str);
        }
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 3, z);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
