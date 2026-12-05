package in.swiggy.android.giftingCartKit.models;

import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f51674a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f51674a = bVar;
        l1 l1Var = new l1("in.swiggy.android.giftingCartKit.models.GiftingLastAddedItem", bVar, 4);
        l1Var.k("id", false);
        l1Var.k("itemType", false);
        l1Var.k("itemDeepLink", false);
        l1Var.k("couponCode", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = d.f51675e;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, lazyArr[1].getF87262a(), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = d.f51675e;
        boolean z = true;
        int i2 = 0;
        GiftingItemType giftingItemType = null;
        String strM = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                giftingItemType = (GiftingItemType) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), giftingItemType);
                i2 |= 2;
            } else if (iO == 2) {
                str = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                str2 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str2);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new d(i2, giftingItemType, strM, str, str2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = d.f51675e;
        bVarB.z(serialDescriptor, 0, dVar.f51676a);
        bVarB.C(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), dVar.b);
        z1 z1Var = z1.f88597a;
        bVarB.i(serialDescriptor, 2, z1Var, dVar.f51677c);
        bVarB.i(serialDescriptor, 3, z1Var, dVar.f51678d);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
