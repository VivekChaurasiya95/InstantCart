package com.swiggy.android.dw.schema.properties;

import java.util.Map;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r7 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r7 f26250a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        r7 r7Var = new r7();
        f26250a = r7Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("iana", r7Var, 1);
        l1Var.k("fld", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{t7.f26265c[0].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = t7.f26265c;
        boolean z = true;
        int i2 = 0;
        Map map = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else {
                if (iO != 0) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                map = (Map) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), map);
                i2 = 1;
            }
        }
        aVarB.c(serialDescriptor);
        return new t7(i2, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        t7 t7Var = (t7) obj;
        t7Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.C(serialDescriptor, 0, (kotlinx.serialization.h) t7.f26265c[0].getF87262a(), t7Var.b);
        bVarB.c(serialDescriptor);
    }
}
