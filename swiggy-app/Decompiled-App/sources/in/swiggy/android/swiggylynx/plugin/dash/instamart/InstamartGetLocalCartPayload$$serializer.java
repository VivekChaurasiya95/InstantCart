package in.swiggy.android.swiggylynx.plugin.dash.instamart;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.NudgeComms;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.NudgeComms$$serializer;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/dash/instamart/InstamartGetLocalCartPayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/dash/instamart/InstamartGetLocalCartPayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/dash/instamart/InstamartGetLocalCartPayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/dash/instamart/InstamartGetLocalCartPayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class InstamartGetLocalCartPayload$$serializer implements f0 {

    @NotNull
    public static final InstamartGetLocalCartPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        InstamartGetLocalCartPayload$$serializer instamartGetLocalCartPayload$$serializer = new InstamartGetLocalCartPayload$$serializer();
        INSTANCE = instamartGetLocalCartPayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartGetLocalCartPayload", instamartGetLocalCartPayload$$serializer, 13);
        l1Var.k("structureItems", true);
        l1Var.k("storeId", false);
        l1Var.k("couponCode", true);
        l1Var.k("subscriptionPlanId", true);
        l1Var.k("contactlessDelivery", true);
        l1Var.k("preferredAddressId", true);
        l1Var.k("deliveryType", true);
        l1Var.k("preferredSlotId", true);
        l1Var.k("storesInfo", true);
        l1Var.k("nudgeComms", true);
        l1Var.k("msUnlocked", true);
        l1Var.k("unavailableErrorMsg", true);
        l1Var.k("incognitoCart", true);
        descriptor = l1Var;
    }

    private InstamartGetLocalCartPayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = InstamartGetLocalCartPayload.n;
        KSerializer kSerializerX = j.x((KSerializer) lazyArr[0].getF87262a());
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX2 = j.x(z1Var);
        KSerializer kSerializerX3 = j.x(z1Var);
        h hVar = h.f88527a;
        return new KSerializer[]{kSerializerX, z1Var, kSerializerX2, kSerializerX3, j.x(hVar), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x((KSerializer) lazyArr[8].getF87262a()), j.x(NudgeComms$$serializer.INSTANCE), j.x(hVar), j.x(z1Var), j.x(hVar)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final InstamartGetLocalCartPayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartGetLocalCartPayload.n;
        String str = null;
        Boolean bool = null;
        NudgeComms nudgeComms = null;
        List list = null;
        Boolean bool2 = null;
        String str2 = null;
        int i2 = 0;
        List list2 = null;
        String strM = null;
        String str3 = null;
        String str4 = null;
        Boolean bool3 = null;
        String str5 = null;
        String str6 = null;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    str = str;
                    break;
                case 0:
                    list2 = (List) aVarB.n(serialDescriptor, 0, (b) lazyArr[0].getF87262a(), list2);
                    i2 |= 1;
                    strM = strM;
                    str = str;
                    break;
                case 1:
                    list2 = list2;
                    strM = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    list2 = list2;
                    break;
                case 2:
                    str3 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str3);
                    i2 |= 4;
                    strM = strM;
                    list2 = list2;
                    break;
                case 3:
                    str4 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str4);
                    i2 |= 8;
                    strM = strM;
                    list2 = list2;
                    break;
                case 4:
                    bool3 = (Boolean) aVarB.n(serialDescriptor, 4, h.f88527a, bool3);
                    i2 |= 16;
                    strM = strM;
                    list2 = list2;
                    break;
                case 5:
                    str5 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str5);
                    i2 |= 32;
                    strM = strM;
                    list2 = list2;
                    break;
                case 6:
                    str6 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str6);
                    i2 |= 64;
                    strM = strM;
                    list2 = list2;
                    break;
                case 7:
                    str2 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str2);
                    i2 |= 128;
                    strM = strM;
                    list2 = list2;
                    break;
                case 8:
                    list = (List) aVarB.n(serialDescriptor, 8, (b) lazyArr[8].getF87262a(), list);
                    i2 |= 256;
                    strM = strM;
                    list2 = list2;
                    break;
                case 9:
                    nudgeComms = (NudgeComms) aVarB.n(serialDescriptor, 9, NudgeComms$$serializer.INSTANCE, nudgeComms);
                    i2 |= 512;
                    strM = strM;
                    list2 = list2;
                    break;
                case 10:
                    bool = (Boolean) aVarB.n(serialDescriptor, 10, h.f88527a, bool);
                    i2 |= 1024;
                    strM = strM;
                    list2 = list2;
                    break;
                case 11:
                    str = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str);
                    i2 |= Barcode.FORMAT_PDF417;
                    strM = strM;
                    list2 = list2;
                    break;
                case 12:
                    bool2 = (Boolean) aVarB.n(serialDescriptor, 12, h.f88527a, bool2);
                    i2 |= 4096;
                    strM = strM;
                    list2 = list2;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new InstamartGetLocalCartPayload(i2, list2, strM, str3, str4, bool3, str5, str6, str2, list, nudgeComms, bool, str, bool2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull InstamartGetLocalCartPayload value) {
        encoder.getClass();
        value.getClass();
        List list = value.f65193a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartGetLocalCartPayload.n;
        if (bVarB.o(serialDescriptor) || list != null) {
            bVarB.i(serialDescriptor, 0, (kotlinx.serialization.h) lazyArr[0].getF87262a(), list);
        }
        String str = value.b;
        Boolean bool = value.f65204m;
        String str2 = value.f65203l;
        Boolean bool2 = value.f65202k;
        NudgeComms nudgeComms = value.f65201j;
        List list2 = value.f65200i;
        String str3 = value.f65199h;
        String str4 = value.f65198g;
        String str5 = value.f65197f;
        Boolean bool3 = value.f65196e;
        String str6 = value.f65195d;
        String str7 = value.f65194c;
        bVarB.z(serialDescriptor, 1, str);
        if (bVarB.o(serialDescriptor) || str7 != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str7);
        }
        if (bVarB.o(serialDescriptor) || str6 != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor) || bool3 != null) {
            bVarB.i(serialDescriptor, 4, h.f88527a, bool3);
        }
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 5, z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 6, z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 7, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || list2 != null) {
            bVarB.i(serialDescriptor, 8, (kotlinx.serialization.h) lazyArr[8].getF87262a(), list2);
        }
        if (bVarB.o(serialDescriptor) || nudgeComms != null) {
            bVarB.i(serialDescriptor, 9, NudgeComms$$serializer.INSTANCE, nudgeComms);
        }
        if (bVarB.o(serialDescriptor) || bool2 != null) {
            bVarB.i(serialDescriptor, 10, h.f88527a, bool2);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 11, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || bool != null) {
            bVarB.i(serialDescriptor, 12, h.f88527a, bool);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
