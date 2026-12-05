package in.swiggy.android.compose.screen.host;

import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class wg implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wg f35851a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        wg wgVar = new wg();
        f35851a = wgVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("im_rating", wgVar, 5);
        l1Var.k("orderId", false);
        l1Var.k("ratingTypes", true);
        l1Var.k("source", false);
        l1Var.k("requestId", true);
        l1Var.k("contentKey", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = RatingRoute.f34554f;
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{z1Var, lazyArr[1].getF87262a(), z1Var, com.facebook.appevents.j.x(z1Var), z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = RatingRoute.f34554f;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String str = null;
        String strM3 = null;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                list = (List) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list);
                i2 |= 2;
            } else if (iO == 2) {
                strM2 = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            } else if (iO == 3) {
                str = (String) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM3 = aVarB.m(serialDescriptor, 4);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new RatingRoute(i2, strM, strM2, str, strM3, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        RatingRoute ratingRoute = (RatingRoute) obj;
        ratingRoute.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = RatingRoute.f34554f;
        String str = ratingRoute.f34555a;
        String str2 = ratingRoute.f34558e;
        String str3 = ratingRoute.f34557d;
        List list = ratingRoute.b;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), list);
        }
        bVarB.z(serialDescriptor, 2, ratingRoute.f34556c);
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.z(serialDescriptor, 4, str2);
        } else {
            String string = UUID.randomUUID().toString();
            string.getClass();
            if (!Intrinsics.e(str2, string)) {
                bVarB.z(serialDescriptor, 4, str2);
            }
        }
        bVarB.c(serialDescriptor);
    }
}
