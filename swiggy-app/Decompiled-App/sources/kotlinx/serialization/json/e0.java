package kotlinx.serialization.json;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f88611a = new e0();
    public static final kotlinx.serialization.descriptors.g b = com.facebook.internal.x.w("kotlinx.serialization.json.JsonPrimitive", kotlinx.serialization.descriptors.f.f88481j, new SerialDescriptor[0]);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        j jVarD = in.swiggy.android.network.interceptors.v.d(decoder);
        l lVarI = jVarD.i();
        if (lVarI instanceof d0) {
            return (d0) lVarI;
        }
        throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Unexpected JSON element, expected JsonPrimitive, had " + kotlin.jvm.internal.q.a(lVarI.getClass()), null, null, jVarD.d().f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarI.toString()).toString() : null));
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d0 d0Var = (d0) obj;
        d0Var.getClass();
        in.swiggy.android.network.interceptors.v.e(encoder);
        if (d0Var instanceof w) {
            encoder.e(x.f88704a, w.INSTANCE);
        } else {
            encoder.e(u.f88703a, (t) d0Var);
        }
    }
}
