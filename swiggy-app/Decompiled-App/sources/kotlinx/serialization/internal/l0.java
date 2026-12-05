package kotlinx.serialization.internal;

import kotlin.time.Instant;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f88542a = new l0();
    public static final q1 b = new q1("kotlin.time.Instant", kotlinx.serialization.descriptors.f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        Instant instant = Instant.f87569c;
        return kotlin.jvm.internal.m.P(decoder.y());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        Instant instant = (Instant) obj;
        instant.getClass();
        encoder.G(kotlin.time.m.a(instant));
    }
}
