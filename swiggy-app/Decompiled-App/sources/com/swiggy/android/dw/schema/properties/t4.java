package com.swiggy.android.dw.schema.properties;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t4 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t4 f26263a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        t4 t4Var = new t4();
        f26263a = t4Var;
        kotlinx.serialization.internal.j0 j0Var = new kotlinx.serialization.internal.j0("com.swiggy.android.dw.schema.properties.Platform", t4Var);
        j0Var.k("value", false);
        descriptor = j0Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{kotlinx.serialization.internal.o0.f88561a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return new v4(decoder.p(descriptor).j());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        int i2 = ((v4) obj).f26274a;
        Encoder encoderM = encoder.m(descriptor);
        if (encoderM == null) {
            return;
        }
        encoderM.B(i2);
    }
}
