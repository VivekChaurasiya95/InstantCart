package com.swiggy.android.dw.schema.properties;

import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y3 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y3 f26292a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        y3 y3Var = new y3();
        f26292a = y3Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.android.dw.schema.properties.LottieDynamicDataDelegates", y3Var, 2);
        l1Var.k("tl", true);
        l1Var.k("il", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = a4.f26130c;
        return new KSerializer[]{com.facebook.appevents.j.x((KSerializer) lazyArr[0].getF87262a()), com.facebook.appevents.j.x((KSerializer) lazyArr[1].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = a4.f26130c;
        boolean z = true;
        int i2 = 0;
        List list = null;
        List list2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                list = (List) aVarB.n(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                list2 = (List) aVarB.n(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list2);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new a4(i2, list, list2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        a4 a4Var = (a4) obj;
        a4Var.getClass();
        List list = a4Var.b;
        List list2 = a4Var.f26131a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = a4.f26130c;
        if (bVarB.o(serialDescriptor) || list2 != null) {
            bVarB.i(serialDescriptor, 0, (kotlinx.serialization.h) lazyArr[0].getF87262a(), list2);
        }
        if (bVarB.o(serialDescriptor) || list != null) {
            bVarB.i(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), list);
        }
        bVarB.c(serialDescriptor);
    }
}
