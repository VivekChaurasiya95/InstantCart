package kotlinx.serialization.internal;

import kotlin.uuid.Uuid;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class o2 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o2 f88562a = new o2();
    public static final q1 b = new q1("kotlin.uuid.Uuid", kotlinx.serialization.descriptors.f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        String strY = decoder.y();
        strY.getClass();
        int length = strY.length();
        if (length == 32) {
            return kotlin.uuid.a.d(strY);
        }
        if (length == 36) {
            return kotlin.uuid.a.e(strY);
        }
        throw new IllegalArgumentException("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"" + kotlin.uuid.a.a(strY) + "\" of length " + strY.length());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        Uuid uuid = (Uuid) obj;
        uuid.getClass();
        encoder.G(uuid.toString());
    }
}
