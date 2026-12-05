package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KSerializer f88522a;
    public final t1 b;

    public f1(KSerializer kSerializer) {
        kSerializer.getClass();
        this.f88522a = kSerializer;
        this.b = new t1(kSerializer.getDescriptor());
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        if (decoder.A()) {
            return decoder.D(this.f88522a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && f1.class == obj.getClass() && Intrinsics.e(this.f88522a, ((f1) obj).f88522a);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return this.b;
    }

    public final int hashCode() {
        return this.f88522a.hashCode();
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        if (obj == null) {
            encoder.p();
        } else {
            encoder.x();
            encoder.e(this.f88522a, obj);
        }
    }
}
