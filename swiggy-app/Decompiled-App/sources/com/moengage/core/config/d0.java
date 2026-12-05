package com.moengage.core.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f23931a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d0 d0Var = new d0();
        f23931a = d0Var;
        l1 l1Var = new l1("com.moengage.core.config.NetworkRequestConfig", d0Var, 4);
        l1Var.k("networkDataSecurityConfig", true);
        l1Var.k("networkAuthorizationConfig", true);
        l1Var.k("shouldCacheConnection", true);
        l1Var.k("domainConfig", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{a0.f23922a, x.f23979a, kotlinx.serialization.internal.h.f88527a, g.f23939a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        c0 c0Var = null;
        z zVar = null;
        i iVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                c0Var = (c0) aVarB.x(serialDescriptor, 0, a0.f23922a, c0Var);
                i2 |= 1;
            } else if (iO == 1) {
                zVar = (z) aVarB.x(serialDescriptor, 1, x.f23979a, zVar);
                i2 |= 2;
            } else if (iO == 2) {
                z2 = aVarB.z(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iVar = (i) aVarB.x(serialDescriptor, 3, g.f23939a, iVar);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new f0(i2, c0Var, zVar, z2, iVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:7:0x002d  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f0 f0Var = (f0) obj;
        f0Var.getClass();
        i iVar = f0Var.f23938d;
        boolean z = f0Var.f23937c;
        z zVar = f0Var.b;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 0, a0.f23922a, f0Var.f23936a);
        } else {
            c0 c0Var = f0Var.f23936a;
            c0.Companion.getClass();
            if (!Intrinsics.e(c0Var, new c0(false, "", ""))) {
                bVarB.C(serialDescriptor, 0, a0.f23922a, f0Var.f23936a);
            }
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 1, x.f23979a, zVar);
        } else {
            z.Companion.getClass();
            if (!Intrinsics.e(zVar, new z(false, false))) {
                bVarB.C(serialDescriptor, 1, x.f23979a, zVar);
            }
        }
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 2, z);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 3, g.f23939a, iVar);
        } else {
            i.Companion.getClass();
            if (!Intrinsics.e(iVar, new i(""))) {
                bVarB.C(serialDescriptor, 3, g.f23939a, iVar);
            }
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
