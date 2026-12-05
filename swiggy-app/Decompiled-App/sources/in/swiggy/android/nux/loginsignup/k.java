package in.swiggy.android.nux.loginsignup;

import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f60719a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        k kVar = new k();
        f60719a = kVar;
        l1 l1Var = new l1("in.swiggy.android.nux.loginsignup.OtpScreen", kVar, 13);
        l1Var.k("progressText", false);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k("subtitlePrefix", false);
        l1Var.k("timerPrefix", false);
        l1Var.k("callVerificationProgressMessage", false);
        l1Var.k("smsButton", false);
        l1Var.k("callButton", false);
        l1Var.k("smsSentMessage", false);
        l1Var.k("callInitiatedMessage", false);
        l1Var.k("errorMessages", false);
        l1Var.k("otpVerifyProgress", false);
        l1Var.k("smsRetryProgress", false);
        l1Var.k("callRetryProgress", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        w wVar = w.f60859a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, n.f60732a, wVar, wVar, wVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        y yVar = null;
        y yVar2 = null;
        y yVar3 = null;
        boolean z = true;
        p pVar = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    strM = strM;
                    z = false;
                    strM = strM;
                    break;
                case 0:
                    i2 |= 1;
                    strM = aVarB.m(serialDescriptor, 0);
                    z = z;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    z = z;
                    break;
                case 2:
                    strM3 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    z = z;
                    break;
                case 3:
                    strM4 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    z = z;
                    break;
                case 4:
                    strM5 = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    z = z;
                    break;
                case 5:
                    strM6 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    z = z;
                    break;
                case 6:
                    strM7 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    z = z;
                    break;
                case 7:
                    strM8 = aVarB.m(serialDescriptor, 7);
                    i2 |= 128;
                    z = z;
                    break;
                case 8:
                    strM9 = aVarB.m(serialDescriptor, 8);
                    i2 |= 256;
                    z = z;
                    break;
                case 9:
                    pVar = (p) aVarB.x(serialDescriptor, 9, n.f60732a, pVar);
                    i2 |= 512;
                    z = z;
                    strM = strM;
                    break;
                case 10:
                    yVar3 = (y) aVarB.x(serialDescriptor, 10, w.f60859a, yVar3);
                    i2 |= 1024;
                    z = z;
                    strM = strM;
                    break;
                case 11:
                    yVar2 = (y) aVarB.x(serialDescriptor, 11, w.f60859a, yVar2);
                    i2 |= Barcode.FORMAT_PDF417;
                    z = z;
                    strM = strM;
                    break;
                case 12:
                    yVar = (y) aVarB.x(serialDescriptor, 12, w.f60859a, yVar);
                    i2 |= 4096;
                    z = z;
                    strM = strM;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new m(i2, strM, strM2, strM3, strM4, strM5, strM6, strM7, strM8, strM9, pVar, yVar3, yVar2, yVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        m mVar = (m) obj;
        mVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.z(serialDescriptor, 0, mVar.f60720a);
        bVarB.z(serialDescriptor, 1, mVar.b);
        bVarB.z(serialDescriptor, 2, mVar.f60721c);
        bVarB.z(serialDescriptor, 3, mVar.f60722d);
        bVarB.z(serialDescriptor, 4, mVar.f60723e);
        bVarB.z(serialDescriptor, 5, mVar.f60724f);
        bVarB.z(serialDescriptor, 6, mVar.f60725g);
        bVarB.z(serialDescriptor, 7, mVar.f60726h);
        bVarB.z(serialDescriptor, 8, mVar.f60727i);
        bVarB.C(serialDescriptor, 9, n.f60732a, mVar.f60728j);
        w wVar = w.f60859a;
        bVarB.C(serialDescriptor, 10, wVar, mVar.f60729k);
        bVarB.C(serialDescriptor, 11, wVar, mVar.f60730l);
        bVarB.C(serialDescriptor, 12, wVar, mVar.f60731m);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
