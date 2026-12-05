package kotlinx.serialization.json;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f88704a = new x();
    public static final kotlinx.serialization.descriptors.g b = com.facebook.internal.x.w("kotlinx.serialization.json.JsonNull", kotlinx.serialization.descriptors.i.b, new SerialDescriptor[0]);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        in.swiggy.android.network.interceptors.v.d(decoder);
        if (decoder.A()) {
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected 'null' literal", null, null, null));
        }
        return w.INSTANCE;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        ((w) obj).getClass();
        in.swiggy.android.network.interceptors.v.e(encoder);
        encoder.p();
    }
}
