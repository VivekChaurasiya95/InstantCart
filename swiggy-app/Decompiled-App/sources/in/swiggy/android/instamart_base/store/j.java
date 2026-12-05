package in.swiggy.android.instamart_base.store;

import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f54242a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j jVar = new j();
        f54242a = jVar;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.store.StoreConfig", jVar, 9);
        l1Var.k("storeId", false);
        l1Var.k("maxItemsCount", false);
        l1Var.k("maxCartWeight", false);
        l1Var.k("maxCartVolume", false);
        l1Var.k("bulkCartConstraints", false);
        l1Var.k("serviceabilityStatus", true);
        l1Var.k("serviceabilityType", true);
        l1Var.k("storeType", true);
        l1Var.k("slaDetails", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = l.f54243j;
        x xVar = x.f88583a;
        return new KSerializer[]{z1.f88597a, o0.f88561a, xVar, xVar, a.f54206a, lazyArr[5].getF87262a(), lazyArr[6].getF87262a(), lazyArr[7].getF87262a(), com.facebook.appevents.j.x(g.f54237a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr2 = l.f54243j;
        double dC = 0.0d;
        double dC2 = 0.0d;
        StoreType storeType = null;
        ServiceabilityType serviceabilityType = null;
        ServiceabilityStatus serviceabilityStatus = null;
        boolean z = true;
        i iVar = null;
        c cVar = null;
        int i2 = 0;
        String strM = null;
        int iK = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    lazyArr = lazyArr2;
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 1:
                    iK = aVarB.k(serialDescriptor, 1);
                    i2 |= 2;
                    lazyArr2 = lazyArr2;
                    break;
                case 2:
                    dC = aVarB.C(serialDescriptor, 2);
                    i2 |= 4;
                    lazyArr2 = lazyArr2;
                    break;
                case 3:
                    dC2 = aVarB.C(serialDescriptor, 3);
                    i2 |= 8;
                    lazyArr2 = lazyArr2;
                    break;
                case 4:
                    lazyArr = lazyArr2;
                    cVar = (c) aVarB.x(serialDescriptor, 4, a.f54206a, cVar);
                    i2 |= 16;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 5:
                    lazyArr = lazyArr2;
                    serviceabilityStatus = (ServiceabilityStatus) aVarB.x(serialDescriptor, 5, (kotlinx.serialization.b) lazyArr[5].getF87262a(), serviceabilityStatus);
                    i2 |= 32;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 6:
                    lazyArr = lazyArr2;
                    serviceabilityType = (ServiceabilityType) aVarB.x(serialDescriptor, 6, (kotlinx.serialization.b) lazyArr[6].getF87262a(), serviceabilityType);
                    i2 |= 64;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 7:
                    lazyArr = lazyArr2;
                    storeType = (StoreType) aVarB.x(serialDescriptor, 7, (kotlinx.serialization.b) lazyArr[7].getF87262a(), storeType);
                    i2 |= 128;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 8:
                    lazyArr = lazyArr2;
                    iVar = (i) aVarB.n(serialDescriptor, 8, g.f54237a, iVar);
                    i2 |= 256;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new l(i2, strM, iK, dC, dC2, cVar, serviceabilityStatus, serviceabilityType, storeType, iVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = l.f54243j;
        String str = lVar.f54244a;
        i iVar = lVar.f54251i;
        StoreType storeType = lVar.f54250h;
        ServiceabilityType serviceabilityType = lVar.f54249g;
        ServiceabilityStatus serviceabilityStatus = lVar.f54248f;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.u(1, lVar.b, serialDescriptor);
        bVarB.E(serialDescriptor, 2, lVar.f54245c);
        bVarB.E(serialDescriptor, 3, lVar.f54246d);
        bVarB.C(serialDescriptor, 4, a.f54206a, lVar.f54247e);
        if (bVarB.o(serialDescriptor) || serviceabilityStatus != ServiceabilityStatus.SERVICEABLE) {
            bVarB.C(serialDescriptor, 5, (kotlinx.serialization.h) lazyArr[5].getF87262a(), serviceabilityStatus);
        }
        if (bVarB.o(serialDescriptor) || serviceabilityType != ServiceabilityType.DEFAULT) {
            bVarB.C(serialDescriptor, 6, (kotlinx.serialization.h) lazyArr[6].getF87262a(), serviceabilityType);
        }
        if (bVarB.o(serialDescriptor) || storeType != StoreType.PRIMARY) {
            bVarB.C(serialDescriptor, 7, (kotlinx.serialization.h) lazyArr[7].getF87262a(), storeType);
        }
        if (bVarB.o(serialDescriptor) || iVar != null) {
            bVarB.i(serialDescriptor, 8, g.f54237a, iVar);
        }
        bVarB.c(serialDescriptor);
    }
}
