package in.swiggy.android.tejas.im.feature.model.cartdata;

import com.facebook.appevents.j;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartLocation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartLocation$$serializer;
import java.util.HashMap;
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
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/im/feature/model/cartdata/InstamartStoresInfo.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartStoresInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartStoresInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartStoresInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class InstamartStoresInfo$$serializer implements f0 {

    @NotNull
    public static final InstamartStoresInfo$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        InstamartStoresInfo$$serializer instamartStoresInfo$$serializer = new InstamartStoresInfo$$serializer();
        INSTANCE = instamartStoresInfo$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.im.feature.model.cartdata.InstamartStoresInfo", instamartStoresInfo$$serializer, 13);
        l1Var.k("name", false);
        l1Var.k("address", true);
        l1Var.k("imageId", true);
        l1Var.k("id", false);
        l1Var.k(FirebaseAnalytics.Param.LOCATION, true);
        l1Var.k(g.CATEGORIES_XP_KEY, true);
        l1Var.k("storeType", true);
        l1Var.k("maxAllowedCartWeightInGrams", true);
        l1Var.k("maxAllowedCartVolumeInCc", true);
        l1Var.k("maxAllowedItemsInCart", true);
        l1Var.k("minimumOrderValueInRs", true);
        l1Var.k("subCategoryTypeMaxAllowedWeights", true);
        l1Var.k("bulkCartConstraints", true);
        descriptor = l1Var;
    }

    private InstamartStoresInfo$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = InstamartStoresInfo.$childSerializers;
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{z1Var, kSerializerX, kSerializerX2, o0Var, j.x(InstamartLocation$$serializer.INSTANCE), j.x((KSerializer) lazyArr[5].getF87262a()), j.x(z1Var), j.x(o0Var), j.x(o0Var), j.x(o0Var), j.x(o0Var), j.x((KSerializer) lazyArr[11].getF87262a()), j.x(BulkCartConstraints$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final InstamartStoresInfo deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartStoresInfo.$childSerializers;
        HashMap map = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        BulkCartConstraints bulkCartConstraints = null;
        Integer num4 = null;
        int i2 = 0;
        String strM = null;
        String str = null;
        String str2 = null;
        int iK = 0;
        InstamartLocation instamartLocation = null;
        List list = null;
        String str3 = null;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    strM = strM;
                    break;
                case 0:
                    iK = iK;
                    i2 |= 1;
                    strM = aVarB.m(serialDescriptor, 0);
                    iK = iK;
                    break;
                case 1:
                    str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                    i2 |= 2;
                    strM = strM;
                    iK = iK;
                    break;
                case 2:
                    str2 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str2);
                    i2 |= 4;
                    strM = strM;
                    iK = iK;
                    break;
                case 3:
                    iK = aVarB.k(serialDescriptor, 3);
                    i2 |= 8;
                    strM = strM;
                    break;
                case 4:
                    instamartLocation = (InstamartLocation) aVarB.n(serialDescriptor, 4, InstamartLocation$$serializer.INSTANCE, instamartLocation);
                    i2 |= 16;
                    strM = strM;
                    iK = iK;
                    break;
                case 5:
                    list = (List) aVarB.n(serialDescriptor, 5, (b) lazyArr[5].getF87262a(), list);
                    i2 |= 32;
                    strM = strM;
                    iK = iK;
                    break;
                case 6:
                    str3 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str3);
                    i2 |= 64;
                    strM = strM;
                    iK = iK;
                    break;
                case 7:
                    num4 = (Integer) aVarB.n(serialDescriptor, 7, o0.f88561a, num4);
                    i2 |= 128;
                    strM = strM;
                    iK = iK;
                    break;
                case 8:
                    num3 = (Integer) aVarB.n(serialDescriptor, 8, o0.f88561a, num3);
                    i2 |= 256;
                    strM = strM;
                    iK = iK;
                    break;
                case 9:
                    num2 = (Integer) aVarB.n(serialDescriptor, 9, o0.f88561a, num2);
                    i2 |= 512;
                    strM = strM;
                    iK = iK;
                    break;
                case 10:
                    num = (Integer) aVarB.n(serialDescriptor, 10, o0.f88561a, num);
                    i2 |= 1024;
                    strM = strM;
                    iK = iK;
                    break;
                case 11:
                    map = (HashMap) aVarB.n(serialDescriptor, 11, (b) lazyArr[11].getF87262a(), map);
                    i2 |= Barcode.FORMAT_PDF417;
                    strM = strM;
                    iK = iK;
                    break;
                case 12:
                    bulkCartConstraints = (BulkCartConstraints) aVarB.n(serialDescriptor, 12, BulkCartConstraints$$serializer.INSTANCE, bulkCartConstraints);
                    i2 |= 4096;
                    strM = strM;
                    iK = iK;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new InstamartStoresInfo(i2, strM, str, str2, iK, instamartLocation, list, str3, num4, num3, num2, num, map, bulkCartConstraints, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull InstamartStoresInfo value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        InstamartStoresInfo.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
