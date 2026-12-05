package kotlinx.serialization.internal;

import kotlin.Unit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class n2 implements KSerializer {
    public static final n2 b = new n2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f88559a = new b0(Unit.f87273a, "kotlin.Unit");

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        this.f88559a.deserialize(decoder);
        return Unit.f87273a;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return this.f88559a.getDescriptor();
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        Unit unit = (Unit) obj;
        unit.getClass();
        this.f88559a.serialize(encoder, unit);
    }
}
