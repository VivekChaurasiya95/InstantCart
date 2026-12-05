package in.swiggy.android.swiggylynx.plugin.dash.instamart;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/dash/instamart/StoreInfo.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/dash/instamart/StoreInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/dash/instamart/StoreInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/dash/instamart/StoreInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class StoreInfo$$serializer implements f0 {

    @NotNull
    public static final StoreInfo$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        StoreInfo$$serializer storeInfo$$serializer = new StoreInfo$$serializer();
        INSTANCE = storeInfo$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.dash.instamart.StoreInfo", storeInfo$$serializer, 6);
        l1Var.k("storeId", false);
        l1Var.k("maxAllowedCartVolumeInCc", true);
        l1Var.k("maxAllowedCartWeightInGrams", true);
        l1Var.k("maxAllowedItemsInCart", true);
        l1Var.k("bulkCartConstraints", true);
        l1Var.k("storeType", true);
        descriptor = l1Var;
    }

    private StoreInfo$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        o0 o0Var = o0.f88561a;
        x xVar = x.f88583a;
        return new KSerializer[]{o0Var, j.x(xVar), j.x(xVar), j.x(o0Var), j.x(BulkCartConstraints$$serializer.INSTANCE), j.x(z1.f88597a)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final StoreInfo deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        Double d2 = null;
        Double d3 = null;
        Integer num = null;
        BulkCartConstraints bulkCartConstraints = null;
        String str = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iK = aVarB.k(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    d2 = (Double) aVarB.n(serialDescriptor, 1, x.f88583a, d2);
                    i2 |= 2;
                    break;
                case 2:
                    d3 = (Double) aVarB.n(serialDescriptor, 2, x.f88583a, d3);
                    i2 |= 4;
                    break;
                case 3:
                    num = (Integer) aVarB.n(serialDescriptor, 3, o0.f88561a, num);
                    i2 |= 8;
                    break;
                case 4:
                    bulkCartConstraints = (BulkCartConstraints) aVarB.n(serialDescriptor, 4, BulkCartConstraints$$serializer.INSTANCE, bulkCartConstraints);
                    i2 |= 16;
                    break;
                case 5:
                    str = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str);
                    i2 |= 32;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new StoreInfo(i2, iK, d2, d3, num, bulkCartConstraints, str);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull StoreInfo value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        int i2 = value.f65210a;
        String str = value.f65214f;
        BulkCartConstraints bulkCartConstraints = value.f65213e;
        Integer num = value.f65212d;
        Double d2 = value.f65211c;
        Double d3 = value.b;
        bVarB.u(0, i2, serialDescriptor);
        if (bVarB.o(serialDescriptor) || d3 != null) {
            bVarB.i(serialDescriptor, 1, x.f88583a, d3);
        }
        if (bVarB.o(serialDescriptor) || d2 != null) {
            bVarB.i(serialDescriptor, 2, x.f88583a, d2);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 3, o0.f88561a, num);
        }
        if (bVarB.o(serialDescriptor) || bulkCartConstraints != null) {
            bVarB.i(serialDescriptor, 4, BulkCartConstraints$$serializer.INSTANCE, bulkCartConstraints);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 5, z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
