package kotlinx.datetime.serializers;

import com.facebook.internal.x;
import kotlinx.datetime.s;
import kotlinx.datetime.t;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.q1;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f88417a = new d();
    public static final q1 b = x.h("kotlinx.datetime.FixedOffsetTimeZone", kotlinx.serialization.descriptors.f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) throws Exception {
        s sVar = t.Companion;
        String strY = decoder.y();
        sVar.getClass();
        t tVarB = s.b(strY);
        if (tVarB instanceof kotlinx.datetime.l) {
            return (kotlinx.datetime.l) tVarB;
        }
        throw new SerializationException("Timezone identifier '" + tVarB + "' does not correspond to a fixed-offset timezone");
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        kotlinx.datetime.l lVar = (kotlinx.datetime.l) obj;
        lVar.getClass();
        String id = lVar.f88426a.getId();
        id.getClass();
        encoder.G(id);
    }
}
