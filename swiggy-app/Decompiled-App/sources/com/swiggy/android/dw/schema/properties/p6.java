package com.swiggy.android.dw.schema.properties;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p6 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p6 f26239a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        p6 p6Var = new p6();
        f26239a = p6Var;
        kotlinx.serialization.internal.j0 j0Var = new kotlinx.serialization.internal.j0("com.swiggy.android.dw.schema.properties.VerticalAlignment", p6Var);
        j0Var.k("value", false);
        descriptor = j0Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{kotlinx.serialization.internal.o0.f88561a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return new r6(decoder.p(descriptor).j());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        int i2 = ((r6) obj).f26249a;
        Encoder encoderM = encoder.m(descriptor);
        if (encoderM == null) {
            return;
        }
        encoderM.B(i2);
    }
}
