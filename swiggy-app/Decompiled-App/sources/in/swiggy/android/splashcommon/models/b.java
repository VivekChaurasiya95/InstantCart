package in.swiggy.android.splashcommon.models;

import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f64523a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f64523a = bVar;
        l1 l1Var = new l1("in.swiggy.android.splashcommon.models.SplashConfig", bVar, 7);
        l1Var.k("assetId", true);
        l1Var.k("assetType", true);
        l1Var.k("endDate", true);
        l1Var.k("startDate", true);
        l1Var.k("isEnabled", true);
        l1Var.k("screenHoldTime", true);
        l1Var.k("splashScreens", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = d.f64524h;
        z1 z1Var = z1.f88597a;
        v0 v0Var = v0.f88578a;
        return new KSerializer[]{z1Var, z1Var, v0Var, v0Var, kotlinx.serialization.internal.h.f88527a, o0.f88561a, lazyArr[6].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = d.f64524h;
        Object obj = null;
        int i2 = 0;
        boolean z = false;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        long jG = 0;
        long jG2 = 0;
        boolean z2 = true;
        List list = null;
        while (z2) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z2 = false;
                    continue;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    jG = aVarB.g(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    jG2 = aVarB.g(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    z = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    iK = aVarB.k(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    list = (List) aVarB.x(serialDescriptor, 6, (kotlinx.serialization.b) lazyArr[6].getF87262a(), list);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new d(i2, strM, strM2, jG, jG2, z, iK, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        List list = dVar.f64530g;
        int i2 = dVar.f64529f;
        boolean z = dVar.f64528e;
        long j2 = dVar.f64527d;
        long j3 = dVar.f64526c;
        String str = dVar.b;
        String str2 = dVar.f64525a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = d.f64524h;
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "")) {
            bVarB.z(serialDescriptor, 0, str2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "")) {
            bVarB.z(serialDescriptor, 1, str);
        }
        if (bVarB.o(serialDescriptor) || j3 != 0) {
            bVarB.F(serialDescriptor, 2, j3);
        }
        if (bVarB.o(serialDescriptor) || j2 != 0) {
            bVarB.F(serialDescriptor, 3, j2);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 4, z);
        }
        if (bVarB.o(serialDescriptor) || i2 != -1) {
            bVarB.u(5, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 6, (kotlinx.serialization.h) lazyArr[6].getF87262a(), list);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
