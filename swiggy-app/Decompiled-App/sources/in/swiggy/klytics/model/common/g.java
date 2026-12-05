package in.swiggy.klytics.model.common;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f84617a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        g gVar = new g();
        f84617a = gVar;
        l1 l1Var = new l1("in.swiggy.klytics.model.common.DeviceDetails", gVar, 5);
        l1Var.k("dmf", true);
        l1Var.k("dml", true);
        l1Var.k("drd", true);
        l1Var.k("nwt", true);
        l1Var.k("psv", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, kotlinx.serialization.internal.h.f88527a, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM2 = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                z2 = aVarB.z(serialDescriptor, 2);
                i2 |= 4;
            } else if (iO == 3) {
                strM3 = aVarB.m(serialDescriptor, 3);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM4 = aVarB.m(serialDescriptor, 4);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new i(strM, strM2, i2, strM3, strM4, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        String str = iVar.f84621e;
        String str2 = iVar.f84620d;
        boolean z = iVar.f84619c;
        String str3 = iVar.b;
        String str4 = iVar.f84618a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str4, "-")) {
            bVarB.z(serialDescriptor, 0, str4);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str3, "-")) {
            bVarB.z(serialDescriptor, 1, str3);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 2, z);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "-")) {
            bVarB.z(serialDescriptor, 3, str2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "-")) {
            bVarB.z(serialDescriptor, 4, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
