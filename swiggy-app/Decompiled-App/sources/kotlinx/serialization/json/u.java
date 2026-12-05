package kotlinx.serialization.json;

import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.j2;
import kotlinx.serialization.internal.q1;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f88703a = new u();
    public static final q1 b = com.facebook.internal.x.h("kotlinx.serialization.json.JsonLiteral", kotlinx.serialization.descriptors.f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        j jVarD = in.swiggy.android.network.interceptors.v.d(decoder);
        l lVarI = jVarD.i();
        if (lVarI instanceof t) {
            return (t) lVarI;
        }
        throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Unexpected JSON element, expected JsonLiteral, had " + kotlin.jvm.internal.q.a(lVarI.getClass()), null, null, jVarD.d().f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarI.toString()).toString() : null));
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        t tVar = (t) obj;
        tVar.getClass();
        in.swiggy.android.network.interceptors.v.e(encoder);
        boolean z = tVar.f88701a;
        String str = tVar.f88702c;
        if (z) {
            encoder.G(str);
            return;
        }
        SerialDescriptor serialDescriptor = tVar.b;
        if (serialDescriptor != null) {
            encoder.m(serialDescriptor).G(str);
            return;
        }
        Long lT0 = StringsKt.t0(str);
        if (lT0 != null) {
            encoder.n(lT0.longValue());
            return;
        }
        kotlin.v vVarG = kotlin.text.c0.g(str);
        if (vVarG != null) {
            long j2 = vVarG.f87598a;
            kotlin.v.b.getClass();
            encoder.m(j2.b).n(j2);
            return;
        }
        Double dF = kotlin.text.w.f(str);
        if (dF != null) {
            encoder.f(dF.doubleValue());
            return;
        }
        Boolean boolQ0 = StringsKt.q0(str);
        if (boolQ0 != null) {
            encoder.s(boolQ0.booleanValue());
        } else {
            encoder.G(str);
        }
    }
}
