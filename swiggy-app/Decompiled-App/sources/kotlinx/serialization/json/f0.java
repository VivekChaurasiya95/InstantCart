package kotlinx.serialization.json;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KSerializer f88613a;

    public f0(KSerializer kSerializer) {
        kSerializer.getClass();
        this.f88613a = kSerializer;
    }

    public abstract z a(l lVar);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        j jVarD = in.swiggy.android.network.interceptors.v.d(decoder);
        l lVarI = jVarD.i();
        b bVarD = jVarD.d();
        KSerializer kSerializer = this.f88613a;
        lVarI.getClass();
        return bVarD.a(kSerializer, lVarI);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return this.f88613a.getDescriptor();
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        p pVarE = in.swiggy.android.network.interceptors.v.e(encoder);
        pVarE.A(a(com.facebook.appevents.f.P(pVarE.d(), obj, this.f88613a)));
    }
}
