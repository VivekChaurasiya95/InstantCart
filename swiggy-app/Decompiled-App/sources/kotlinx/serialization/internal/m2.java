package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class m2 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m2 f88556a = new m2();
    public static final j0 b;

    static {
        kotlin.jvm.internal.s.f87458a.getClass();
        b = m1.a("kotlin.UShort", y1.f88590a);
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return new kotlin.z(decoder.p(b).q());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        encoder.m(b).q(((kotlin.z) obj).f87601a);
    }
}
