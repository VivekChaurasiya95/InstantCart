package in.swiggy.android.tejas.oldapi.models.track.pageconfig;

import com.facebook.appevents.j;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton$$serializer;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo$$serializer;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo$$serializer;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo$$serializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements f0 {

    @NotNull
    public static final c INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        INSTANCE = cVar;
        l1 l1Var = new l1("in.swiggy.android.tejas.oldapi.models.track.pageconfig.ProductExpiryAlert", cVar, 10);
        l1Var.k("engagement", true);
        l1Var.k("dismissButton", false);
        l1Var.k("action", false);
        l1Var.k("textInfo", false);
        l1Var.k("timerTextColor", false);
        l1Var.k("productImageId", false);
        l1Var.k("backgroundImageId", false);
        l1Var.k("expiresIn", false);
        l1Var.k("widgetId", false);
        l1Var.k("frequencyCappingInfo", true);
        descriptor = l1Var;
    }

    private c() {
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = j.x(in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b.a.INSTANCE);
        KSerializer kSerializerX2 = j.x(FrequencyCappingInfo$$serializer.INSTANCE);
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{kSerializerX, CrossButton$$serializer.INSTANCE, CTAInfo$$serializer.INSTANCE, TextInfo$$serializer.INSTANCE, z1Var, z1Var, z1Var, v0.f88578a, z1Var, kSerializerX2};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Object obj = null;
        int i2 = 0;
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVar = null;
        CrossButton crossButton = null;
        CTAInfo cTAInfo = null;
        TextInfo textInfo = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        long jG = 0;
        boolean z = true;
        FrequencyCappingInfo frequencyCappingInfo = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    bVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b) aVarB.n(serialDescriptor, 0, in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b.a.INSTANCE, bVar);
                    i2 |= 1;
                    break;
                case 1:
                    crossButton = (CrossButton) aVarB.x(serialDescriptor, 1, CrossButton$$serializer.INSTANCE, crossButton);
                    i2 |= 2;
                    break;
                case 2:
                    cTAInfo = (CTAInfo) aVarB.x(serialDescriptor, 2, CTAInfo$$serializer.INSTANCE, cTAInfo);
                    i2 |= 4;
                    break;
                case 3:
                    textInfo = (TextInfo) aVarB.x(serialDescriptor, 3, TextInfo$$serializer.INSTANCE, textInfo);
                    i2 |= 8;
                    break;
                case 4:
                    strM = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    strM2 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    strM3 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    jG = aVarB.g(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                case 8:
                    strM4 = aVarB.m(serialDescriptor, 8);
                    i2 |= 256;
                    break;
                case 9:
                    frequencyCappingInfo = (FrequencyCappingInfo) aVarB.n(serialDescriptor, 9, FrequencyCappingInfo$$serializer.INSTANCE, frequencyCappingInfo);
                    i2 |= 512;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new e(i2, bVar, crossButton, cTAInfo, textInfo, strM, strM2, strM3, jG, strM4, frequencyCappingInfo);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        e.n(eVar, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
