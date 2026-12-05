package in.swiggy.android.commons.liteListing;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f31886a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f31886a = dVar;
        l1 l1Var = new l1("in.swiggy.android.commons.liteListing.LiteListingBehaviorConfig", dVar, 5);
        l1Var.k("lottie", true);
        l1Var.k("imageLoading", true);
        l1Var.k("motion", true);
        l1Var.k("startup", true);
        l1Var.k("navigation", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{i.f31893a, a.f31884a, l.f31895a, r.f31899a, o.f31897a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        k kVar = null;
        c cVar = null;
        n nVar = null;
        t tVar = null;
        q qVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                kVar = (k) aVarB.x(serialDescriptor, 0, i.f31893a, kVar);
                i2 |= 1;
            } else if (iO == 1) {
                cVar = (c) aVarB.x(serialDescriptor, 1, a.f31884a, cVar);
                i2 |= 2;
            } else if (iO == 2) {
                nVar = (n) aVarB.x(serialDescriptor, 2, l.f31895a, nVar);
                i2 |= 4;
            } else if (iO == 3) {
                tVar = (t) aVarB.x(serialDescriptor, 3, r.f31899a, tVar);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                qVar = (q) aVarB.x(serialDescriptor, 4, o.f31897a, qVar);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new f(i2, kVar, cVar, nVar, tVar, qVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        q qVar = fVar.f31890e;
        t tVar = fVar.f31889d;
        n nVar = fVar.f31888c;
        c cVar = fVar.b;
        k kVar = fVar.f31887a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(kVar, new k())) {
            bVarB.C(serialDescriptor, 0, i.f31893a, kVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(cVar, new c())) {
            bVarB.C(serialDescriptor, 1, a.f31884a, cVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(nVar, new n())) {
            bVarB.C(serialDescriptor, 2, l.f31895a, nVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(tVar, new t())) {
            bVarB.C(serialDescriptor, 3, r.f31899a, tVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(qVar, new q())) {
            bVarB.C(serialDescriptor, 4, o.f31897a, qVar);
        }
        bVarB.c(serialDescriptor);
    }
}
