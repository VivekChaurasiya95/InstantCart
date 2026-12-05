package com.swiggy.android.dw.schema.properties;

import java.util.Map;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p5 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p5 f26238a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        p5 p5Var = new p5();
        f26238a = p5Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("ssp", p5Var, 2);
        l1Var.k("id", false);
        l1Var.k("smi", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{kotlinx.serialization.internal.z1.f88597a, com.facebook.appevents.j.x((KSerializer) r5.f26247d[1].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = r5.f26247d;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        Map map = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                map = (Map) aVarB.n(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), map);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new r5(i2, strM, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        r5 r5Var = (r5) obj;
        r5Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = r5.f26247d;
        String str = r5Var.b;
        Map map = r5Var.f26248c;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || map != null) {
            bVarB.i(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), map);
        }
        bVarB.c(serialDescriptor);
    }
}
