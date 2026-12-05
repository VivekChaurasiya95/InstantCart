package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f88527a = new h();
    public static final q1 b = new q1("kotlin.Boolean", kotlinx.serialization.descriptors.f.b);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return Boolean.valueOf(decoder.v());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        encoder.s(((Boolean) obj).booleanValue());
    }
}
