package in.swiggy.android.searchpagecommons.searchbar;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f63873a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f63873a = dVar;
        l1 l1Var = new l1("in.swiggy.android.searchpagecommons.searchbar.EquitableSearchConfig", dVar, 7);
        l1Var.k("selectedCategoryText", false);
        l1Var.k("unselectedCategoryText", false);
        l1Var.k("foodBlConfig", false);
        l1Var.k("instamartBlConfig", false);
        l1Var.k("dineoutBlConfig", false);
        l1Var.k("maxShimmerFrequency", false);
        l1Var.k("isEquitableSearchEnabled", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        a aVar = a.f63868a;
        return new KSerializer[]{z1Var, z1Var, aVar, aVar, aVar, o0.f88561a, h.f88527a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        boolean z2 = false;
        String strM = null;
        String strM2 = null;
        c cVar = null;
        c cVar2 = null;
        c cVar3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    cVar = (c) aVarB.x(serialDescriptor, 2, a.f63868a, cVar);
                    i2 |= 4;
                    break;
                case 3:
                    cVar2 = (c) aVarB.x(serialDescriptor, 3, a.f63868a, cVar2);
                    i2 |= 8;
                    break;
                case 4:
                    cVar3 = (c) aVarB.x(serialDescriptor, 4, a.f63868a, cVar3);
                    i2 |= 16;
                    break;
                case 5:
                    iK = aVarB.k(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    z2 = aVarB.z(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new f(i2, strM, strM2, cVar, cVar2, cVar3, iK, z2);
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
        bVarB.z(serialDescriptor, 0, fVar.f63874a);
        bVarB.z(serialDescriptor, 1, fVar.b);
        a aVar = a.f63868a;
        bVarB.C(serialDescriptor, 2, aVar, fVar.f63875c);
        bVarB.C(serialDescriptor, 3, aVar, fVar.f63876d);
        bVarB.C(serialDescriptor, 4, aVar, fVar.f63877e);
        bVarB.u(5, fVar.f63878f, serialDescriptor);
        bVarB.y(serialDescriptor, 6, fVar.f63879g);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
