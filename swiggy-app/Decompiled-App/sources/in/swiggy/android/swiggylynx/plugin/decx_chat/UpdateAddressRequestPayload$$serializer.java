package in.swiggy.android.swiggylynx.plugin.decx_chat;

import com.google.gson.internal.c;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/decx_chat/UpdateAddressRequestPayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/decx_chat/UpdateAddressRequestPayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/decx_chat/UpdateAddressRequestPayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/decx_chat/UpdateAddressRequestPayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class UpdateAddressRequestPayload$$serializer implements f0 {

    @NotNull
    public static final UpdateAddressRequestPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        UpdateAddressRequestPayload$$serializer updateAddressRequestPayload$$serializer = new UpdateAddressRequestPayload$$serializer();
        INSTANCE = updateAddressRequestPayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.decx_chat.UpdateAddressRequestPayload", updateAddressRequestPayload$$serializer, 7);
        l1Var.k("order_id", false);
        l1Var.k(EditReceiverDetailsProcessor.KEY_ADDRESS_ID, false);
        l1Var.k(b.LATITUDE, false);
        l1Var.k(b.LONGITUDE, false);
        l1Var.k("is_de_assigned", true);
        l1Var.k("screen_name", true);
        l1Var.k(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE, true);
        descriptor = l1Var;
    }

    private UpdateAddressRequestPayload$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = UpdateAddressRequestPayload.f65227h;
        z1 z1Var = z1.f88597a;
        x xVar = x.f88583a;
        return new KSerializer[]{z1Var, z1Var, xVar, xVar, h.f88527a, z1Var, lazyArr[6].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final UpdateAddressRequestPayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = UpdateAddressRequestPayload.f65227h;
        UpdateAddressRequestPayload updateAddressRequestPayload = null;
        int i2 = 0;
        boolean z = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        double dC = 0.0d;
        double dC2 = 0.0d;
        boolean z2 = true;
        OrderType orderType = null;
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
                    dC = aVarB.C(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    dC2 = aVarB.C(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    z = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    strM3 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    orderType = (OrderType) aVarB.x(serialDescriptor, 6, (kotlinx.serialization.b) lazyArr[6].getF87262a(), orderType);
                    i2 |= 64;
                    break;
                default:
                    c.f(iO);
                    return updateAddressRequestPayload;
            }
            updateAddressRequestPayload = null;
        }
        aVarB.c(serialDescriptor);
        return new UpdateAddressRequestPayload(i2, strM, strM2, dC, dC2, z, strM3, orderType);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull UpdateAddressRequestPayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        f.write$Self(value, bVarB, serialDescriptor);
        Lazy[] lazyArr = UpdateAddressRequestPayload.f65227h;
        String str = value.f65228a;
        OrderType orderType = value.f65233g;
        String str2 = value.f65232f;
        boolean z = value.f65231e;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, value.b);
        bVarB.E(serialDescriptor, 2, value.f65229c);
        bVarB.E(serialDescriptor, 3, value.f65230d);
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 4, z);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "")) {
            bVarB.z(serialDescriptor, 5, str2);
        }
        if (bVarB.o(serialDescriptor) || orderType != OrderType.Food) {
            bVarB.C(serialDescriptor, 6, (kotlinx.serialization.h) lazyArr[6].getF87262a(), orderType);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
