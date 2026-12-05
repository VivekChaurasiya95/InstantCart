package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f88561a = new o0();
    public static final q1 b = new q1("kotlin.Int", kotlinx.serialization.descriptors.f.f88478g);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return Integer.valueOf(decoder.j());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        encoder.B(((Number) obj).intValue());
    }
}
