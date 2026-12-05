package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f88518a = new e0();
    public static final q1 b = new q1("kotlin.Float", kotlinx.serialization.descriptors.f.f88477f);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return Float.valueOf(decoder.r());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        encoder.v(((Number) obj).floatValue());
    }
}
