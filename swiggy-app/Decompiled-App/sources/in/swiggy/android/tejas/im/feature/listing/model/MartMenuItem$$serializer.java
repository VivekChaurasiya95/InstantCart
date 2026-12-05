package in.swiggy.android.tejas.im.feature.listing.model;

import com.google.gson.internal.c;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/im/feature/listing/model/MartMenuItem.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class MartMenuItem$$serializer implements f0 {

    @NotNull
    public static final MartMenuItem$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        MartMenuItem$$serializer martMenuItem$$serializer = new MartMenuItem$$serializer();
        INSTANCE = martMenuItem$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.im.feature.listing.model.MartMenuItem", martMenuItem$$serializer, 7);
        l1Var.k("displayName", false);
        l1Var.k("inStock", false);
        l1Var.k("isAvailable", false);
        l1Var.k("productId", false);
        l1Var.k("categoryId", false);
        l1Var.k("variations", false);
        l1Var.k("storeInfo", false);
        descriptor = l1Var;
    }

    private MartMenuItem$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = MartMenuItem.$childSerializers;
        z1 z1Var = z1.f88597a;
        h hVar = h.f88527a;
        return new KSerializer[]{z1Var, hVar, hVar, z1Var, z1Var, lazyArr[5].getF87262a(), MartMenuStoreInfo$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final MartMenuItem deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = MartMenuItem.$childSerializers;
        MartMenuItem martMenuItem = null;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        List list = null;
        MartMenuStoreInfo martMenuStoreInfo = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    z2 = aVarB.z(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    z3 = aVarB.z(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    strM2 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    strM3 = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    list = (List) aVarB.x(serialDescriptor, 5, (b) lazyArr[5].getF87262a(), list);
                    i2 |= 32;
                    break;
                case 6:
                    martMenuStoreInfo = (MartMenuStoreInfo) aVarB.x(serialDescriptor, 6, MartMenuStoreInfo$$serializer.INSTANCE, martMenuStoreInfo);
                    i2 |= 64;
                    break;
                default:
                    c.f(iO);
                    return martMenuItem;
            }
            martMenuItem = null;
        }
        aVarB.c(serialDescriptor);
        return new MartMenuItem(i2, strM, z2, z3, strM2, strM3, list, martMenuStoreInfo, null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull MartMenuItem value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        MartMenuItem.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
