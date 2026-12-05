package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f88583a = new x();
    public static final q1 b = new q1("kotlin.Double", kotlinx.serialization.descriptors.f.f88476e);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return Double.valueOf(decoder.t());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        encoder.f(((Number) obj).doubleValue());
    }
}
