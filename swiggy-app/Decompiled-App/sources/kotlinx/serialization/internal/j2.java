package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class j2 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j2 f88536a = new j2();
    public static final j0 b;

    static {
        kotlin.jvm.internal.o.f87455a.getClass();
        b = m1.a("kotlin.ULong", v0.f88578a);
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return new kotlin.v(decoder.p(b).l());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        encoder.m(b).n(((kotlin.v) obj).f87598a);
    }
}
