package in.swiggy.android.feature.fingerprint.apiintegrity;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f48815a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f48815a = dVar;
        l1 l1Var = new l1("in.swiggy.android.feature.fingerprint.apiintegrity.ApiIntegrityResponse", dVar, 4);
        l1Var.k("accountDetails", false);
        l1Var.k("appIntegrity", false);
        l1Var.k("deviceIntegrity", false);
        l1Var.k("requestDetails", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{com.facebook.appevents.j.x(a.f48813a), com.facebook.appevents.j.x(g.f48819a), com.facebook.appevents.j.x(j.f48824a), com.facebook.appevents.j.x(m.f48826a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        c cVar = null;
        i iVar = null;
        l lVar = null;
        o oVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                cVar = (c) aVarB.n(serialDescriptor, 0, a.f48813a, cVar);
                i2 |= 1;
            } else if (iO == 1) {
                iVar = (i) aVarB.n(serialDescriptor, 1, g.f48819a, iVar);
                i2 |= 2;
            } else if (iO == 2) {
                lVar = (l) aVarB.n(serialDescriptor, 2, j.f48824a, lVar);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                oVar = (o) aVarB.n(serialDescriptor, 3, m.f48826a, oVar);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new f(i2, cVar, iVar, lVar, oVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        f.a(fVar, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
