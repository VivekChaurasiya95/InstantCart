package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class y1 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y1 f88590a = new y1();
    public static final q1 b = new q1("kotlin.Short", kotlinx.serialization.descriptors.f.f88480i);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return Short.valueOf(decoder.q());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        encoder.q(((Number) obj).shortValue());
    }
}
