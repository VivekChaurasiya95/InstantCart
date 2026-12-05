package in.swiggy.android.mndutils.datamodel;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f57121a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        h hVar = new h();
        f57121a = hVar;
        l1 l1Var = new l1("in.swiggy.android.mndutils.datamodel.ValueSaverToolTipAssetUrls", hVar, 4);
        l1Var.k("bg_one", false);
        l1Var.k("logo_one", false);
        l1Var.k("bg_one_black", false);
        l1Var.k("logo_one_black", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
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
                strM3 = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM4 = aVarB.m(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new ValueSaverToolTipAssetUrls(i2, strM, strM2, strM3, strM4);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        ValueSaverToolTipAssetUrls valueSaverToolTipAssetUrls = (ValueSaverToolTipAssetUrls) obj;
        valueSaverToolTipAssetUrls.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.z(serialDescriptor, 0, valueSaverToolTipAssetUrls.f57114a);
        bVarB.z(serialDescriptor, 1, valueSaverToolTipAssetUrls.b);
        bVarB.z(serialDescriptor, 2, valueSaverToolTipAssetUrls.f57115c);
        bVarB.z(serialDescriptor, 3, valueSaverToolTipAssetUrls.f57116d);
        bVarB.c(serialDescriptor);
    }
}
