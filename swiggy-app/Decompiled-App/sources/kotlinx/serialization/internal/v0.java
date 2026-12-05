package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v0 f88578a = new v0();
    public static final q1 b = new q1("kotlin.Long", kotlinx.serialization.descriptors.f.f88479h);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return Long.valueOf(decoder.l());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        encoder.n(((Number) obj).longValue());
    }
}
