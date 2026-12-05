package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class d2 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d2 f88516a = new d2();
    public static final j0 b;

    static {
        kotlin.jvm.internal.b.f87435a.getClass();
        b = m1.a("kotlin.UByte", k.f88537a);
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return new kotlin.o(decoder.p(b).E());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        encoder.m(b).h(((kotlin.o) obj).f87467a);
    }
}
