package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f88537a = new k();
    public static final q1 b = new q1("kotlin.Byte", kotlinx.serialization.descriptors.f.f88474c);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return Byte.valueOf(decoder.E());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        encoder.h(((Number) obj).byteValue());
    }
}
