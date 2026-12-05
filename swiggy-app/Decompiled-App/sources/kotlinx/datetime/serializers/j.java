package kotlinx.datetime.serializers;

import com.facebook.internal.x;
import kotlinx.datetime.s;
import kotlinx.datetime.t;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.q1;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f88423a = new j();
    public static final q1 b = x.h("kotlinx.datetime.TimeZone", kotlinx.serialization.descriptors.f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        s sVar = t.Companion;
        String strY = decoder.y();
        sVar.getClass();
        return s.b(strY);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        t tVar = (t) obj;
        tVar.getClass();
        String id = tVar.f88426a.getId();
        id.getClass();
        encoder.G(id);
    }
}
