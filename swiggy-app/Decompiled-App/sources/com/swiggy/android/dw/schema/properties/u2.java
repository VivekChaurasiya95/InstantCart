package com.swiggy.android.dw.schema.properties;

import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u2 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u2 f26269a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        u2 u2Var = new u2();
        f26269a = u2Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("istp", u2Var, 7);
        l1Var.k("ids", false);
        l1Var.k("tr", false);
        l1Var.k("w", true);
        l1Var.k("h", true);
        l1Var.k("iodp", true);
        l1Var.k("ae", true);
        l1Var.k("imi", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = w2.f26277i;
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        return new KSerializer[]{lazyArr[0].getF87262a(), kotlinx.serialization.internal.z1.f88597a, com.facebook.appevents.j.x(e0Var), com.facebook.appevents.j.x(e0Var), kotlinx.serialization.internal.h.f88527a, com.facebook.appevents.j.x((KSerializer) lazyArr[5].getF87262a()), com.facebook.appevents.j.x((KSerializer) lazyArr[6].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = w2.f26277i;
        Object obj = null;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        List list = null;
        String strM = null;
        Float f2 = null;
        Float f3 = null;
        Map map = null;
        Map map2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    list = (List) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                    i2 |= 1;
                    break;
                case 1:
                    strM = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    f2 = (Float) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.e0.f88518a, f2);
                    i2 |= 4;
                    break;
                case 3:
                    f3 = (Float) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.e0.f88518a, f3);
                    i2 |= 8;
                    break;
                case 4:
                    z2 = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    map = (Map) aVarB.n(serialDescriptor, 5, (kotlinx.serialization.b) lazyArr[5].getF87262a(), map);
                    i2 |= 32;
                    break;
                case 6:
                    map2 = (Map) aVarB.n(serialDescriptor, 6, (kotlinx.serialization.b) lazyArr[6].getF87262a(), map2);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new w2(i2, list, strM, f2, f3, z2, map, map2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        w2 w2Var = (w2) obj;
        w2Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = w2.f26277i;
        kotlinx.serialization.h hVar = (kotlinx.serialization.h) lazyArr[0].getF87262a();
        List list = w2Var.b;
        Map map = w2Var.f26283h;
        Map map2 = w2Var.f26282g;
        boolean z = w2Var.f26281f;
        Float f2 = w2Var.f26280e;
        Float f3 = w2Var.f26279d;
        bVarB.C(serialDescriptor, 0, hVar, list);
        bVarB.z(serialDescriptor, 1, w2Var.f26278c);
        if (bVarB.o(serialDescriptor) || f3 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.e0.f88518a, f3);
        }
        if (bVarB.o(serialDescriptor) || f2 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.e0.f88518a, f2);
        }
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 4, z);
        }
        if (bVarB.o(serialDescriptor) || map2 != null) {
            bVarB.i(serialDescriptor, 5, (kotlinx.serialization.h) lazyArr[5].getF87262a(), map2);
        }
        if (bVarB.o(serialDescriptor) || map != null) {
            bVarB.i(serialDescriptor, 6, (kotlinx.serialization.h) lazyArr[6].getF87262a(), map);
        }
        bVarB.c(serialDescriptor);
    }
}
