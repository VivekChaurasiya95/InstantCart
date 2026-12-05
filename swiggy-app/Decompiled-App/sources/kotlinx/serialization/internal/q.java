package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f88565a = new q();
    public static final q1 b = new q1("kotlin.Char", kotlinx.serialization.descriptors.f.f88475d);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return Character.valueOf(decoder.w());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        encoder.w(((Character) obj).charValue());
    }
}
