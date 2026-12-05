package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class g2 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g2 f88526a = new g2();
    public static final j0 b;

    static {
        kotlin.jvm.internal.l.f87442a.getClass();
        b = m1.a("kotlin.UInt", o0.f88561a);
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return new kotlin.s(decoder.p(b).j());
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        encoder.m(b).B(((kotlin.s) obj).f87504a);
    }
}
