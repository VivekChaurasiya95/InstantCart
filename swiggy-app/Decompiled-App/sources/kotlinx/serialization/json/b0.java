package kotlinx.serialization.json;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f88607a = new b0();
    public static final a0 b = a0.b;

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        in.swiggy.android.network.interceptors.v.d(decoder);
        com.facebook.appevents.j.V(kotlin.jvm.internal.t.f87459a);
        return new z((Map) com.facebook.appevents.j.d(z1.f88597a, n.f88699a).deserialize(decoder));
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        z zVar = (z) obj;
        zVar.getClass();
        in.swiggy.android.network.interceptors.v.e(encoder);
        com.facebook.appevents.j.V(kotlin.jvm.internal.t.f87459a);
        com.facebook.appevents.j.d(z1.f88597a, n.f88699a).serialize(encoder, zVar);
    }
}
