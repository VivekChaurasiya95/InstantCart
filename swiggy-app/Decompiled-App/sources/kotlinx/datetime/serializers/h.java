package kotlinx.datetime.serializers;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlinx.datetime.v;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f88421a = new h();
    public static final Lazy b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new v(15));

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor descriptor = getDescriptor();
        kotlinx.serialization.encoding.a aVarB = decoder.b(descriptor);
        boolean z = false;
        int iK = 0;
        while (true) {
            h hVar = f88421a;
            int iO = aVarB.o(hVar.getDescriptor());
            if (iO == -1) {
                aVarB.c(descriptor);
                if (z) {
                    return new kotlinx.datetime.g(iK);
                }
                throw new MissingFieldException("months", getDescriptor().i());
            }
            if (iO != 0) {
                org.jsoup.internal.a.c(iO);
                throw null;
            }
            iK = aVarB.k(hVar.getDescriptor(), 0);
            z = true;
        }
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) b.getF87262a();
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        kotlinx.datetime.g gVar = (kotlinx.datetime.g) obj;
        gVar.getClass();
        SerialDescriptor descriptor = getDescriptor();
        kotlinx.serialization.encoding.b bVarB = encoder.b(descriptor);
        bVarB.u(0, gVar.b, f88421a.getDescriptor());
        bVarB.c(descriptor);
    }
}
