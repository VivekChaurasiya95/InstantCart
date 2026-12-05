package com.swiggy.android.dw.schema.model.v2;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n1 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n1 f26074a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        n1 n1Var = new n1();
        f26074a = n1Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.android.dw.schema.model.v2.WidgetTheme", n1Var, 3);
        l1Var.k("p", true);
        l1Var.k("s", true);
        l1Var.k("v", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{com.facebook.appevents.j.x(z1.f88597a), com.facebook.appevents.j.x((KSerializer) p1.f26081d[1].getF87262a()), b1.f26008a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = p1.f26081d;
        boolean z = true;
        int i2 = 0;
        String str = null;
        SystemTheme systemTheme = null;
        d1 d1Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else if (iO == 1) {
                systemTheme = (SystemTheme) aVarB.n(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), systemTheme);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                d1Var = (d1) aVarB.x(serialDescriptor, 2, b1.f26008a, d1Var);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new p1(i2, str, systemTheme, d1Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        p1 p1Var = (p1) obj;
        p1Var.getClass();
        d1 d1Var = p1Var.f26083c;
        SystemTheme systemTheme = p1Var.b;
        String str = p1Var.f26082a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = p1.f26081d;
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || systemTheme != null) {
            bVarB.i(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), systemTheme);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(d1Var, new d1())) {
            bVarB.C(serialDescriptor, 2, b1.f26008a, d1Var);
        }
        bVarB.c(serialDescriptor);
    }
}
