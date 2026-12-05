package com.swiggy.android.dw.schema.properties;

import java.util.Map;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r2 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r2 f26246a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        r2 r2Var = new r2();
        f26246a = r2Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("isp", r2Var, 5);
        l1Var.k("id", false);
        l1Var.k("w", true);
        l1Var.k("h", true);
        l1Var.k("iodp", true);
        l1Var.k("imi", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = t2.f26257g;
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        return new KSerializer[]{kotlinx.serialization.internal.z1.f88597a, com.facebook.appevents.j.x(e0Var), com.facebook.appevents.j.x(e0Var), kotlinx.serialization.internal.h.f88527a, com.facebook.appevents.j.x((KSerializer) lazyArr[4].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = t2.f26257g;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        String strM = null;
        Float f2 = null;
        Float f3 = null;
        Map map = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                f2 = (Float) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.e0.f88518a, f2);
                i2 |= 2;
            } else if (iO == 2) {
                f3 = (Float) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.e0.f88518a, f3);
                i2 |= 4;
            } else if (iO == 3) {
                z2 = aVarB.z(serialDescriptor, 3);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                map = (Map) aVarB.n(serialDescriptor, 4, (kotlinx.serialization.b) lazyArr[4].getF87262a(), map);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new t2(i2, strM, f2, f3, z2, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        t2 t2Var = (t2) obj;
        t2Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = t2.f26257g;
        String str = t2Var.b;
        Map map = t2Var.f26261f;
        boolean z = t2Var.f26260e;
        Float f2 = t2Var.f26259d;
        Float f3 = t2Var.f26258c;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || f3 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.e0.f88518a, f3);
        }
        if (bVarB.o(serialDescriptor) || f2 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.e0.f88518a, f2);
        }
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 3, z);
        }
        if (bVarB.o(serialDescriptor) || map != null) {
            bVarB.i(serialDescriptor, 4, (kotlinx.serialization.h) lazyArr[4].getF87262a(), map);
        }
        bVarB.c(serialDescriptor);
    }
}
