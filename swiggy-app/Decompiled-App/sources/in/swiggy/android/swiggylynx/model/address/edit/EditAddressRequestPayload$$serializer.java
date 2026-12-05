package in.swiggy.android.swiggylynx.model.address.edit;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.swiggy.lynx.model.request.f;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.d;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/model/address/edit/EditAddressRequestPayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/model/address/edit/EditAddressRequestPayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/model/address/edit/EditAddressRequestPayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/model/address/edit/EditAddressRequestPayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class EditAddressRequestPayload$$serializer implements f0 {

    @NotNull
    public static final EditAddressRequestPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        EditAddressRequestPayload$$serializer editAddressRequestPayload$$serializer = new EditAddressRequestPayload$$serializer();
        INSTANCE = editAddressRequestPayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.model.address.edit.EditAddressRequestPayload", editAddressRequestPayload$$serializer, 6);
        l1Var.k("address", false);
        l1Var.k("enabled", true);
        l1Var.k("focused", true);
        l1Var.k("actionType", true);
        l1Var.k("formConfig", true);
        l1Var.k("extraParams", true);
        descriptor = l1Var;
    }

    private EditAddressRequestPayload$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = EditAddressRequestPayload.f64882g;
        return new KSerializer[]{LynxAddressData$$serializer.INSTANCE, lazyArr[1].getF87262a(), j.x((KSerializer) lazyArr[2].getF87262a()), j.x((KSerializer) lazyArr[3].getF87262a()), j.x(AddressFormLynxConfig$$serializer.INSTANCE), j.x((KSerializer) lazyArr[5].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final EditAddressRequestPayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = EditAddressRequestPayload.f64882g;
        boolean z = true;
        int i2 = 0;
        LynxAddressData lynxAddressData = null;
        List list = null;
        FormField formField = null;
        OperationType operationType = null;
        AddressFormLynxConfig addressFormLynxConfig = null;
        Map map = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    lynxAddressData = (LynxAddressData) aVarB.x(serialDescriptor, 0, LynxAddressData$$serializer.INSTANCE, lynxAddressData);
                    i2 |= 1;
                    break;
                case 1:
                    list = (List) aVarB.x(serialDescriptor, 1, (b) lazyArr[1].getF87262a(), list);
                    i2 |= 2;
                    break;
                case 2:
                    formField = (FormField) aVarB.n(serialDescriptor, 2, (b) lazyArr[2].getF87262a(), formField);
                    i2 |= 4;
                    break;
                case 3:
                    operationType = (OperationType) aVarB.n(serialDescriptor, 3, (b) lazyArr[3].getF87262a(), operationType);
                    i2 |= 8;
                    break;
                case 4:
                    addressFormLynxConfig = (AddressFormLynxConfig) aVarB.n(serialDescriptor, 4, AddressFormLynxConfig$$serializer.INSTANCE, addressFormLynxConfig);
                    i2 |= 16;
                    break;
                case 5:
                    map = (Map) aVarB.n(serialDescriptor, 5, (b) lazyArr[5].getF87262a(), map);
                    i2 |= 32;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new EditAddressRequestPayload(i2, lynxAddressData, list, formField, operationType, addressFormLynxConfig, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull EditAddressRequestPayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        f.write$Self(value, bVarB, serialDescriptor);
        Lazy[] lazyArr = EditAddressRequestPayload.f64882g;
        LynxAddressData$$serializer lynxAddressData$$serializer = LynxAddressData$$serializer.INSTANCE;
        LynxAddressData lynxAddressData = value.f64883a;
        Map map = value.f64887f;
        AddressFormLynxConfig addressFormLynxConfig = value.f64886e;
        OperationType operationType = value.f64885d;
        FormField formField = value.f64884c;
        List list = value.b;
        bVarB.C(serialDescriptor, 0, lynxAddressData$$serializer, lynxAddressData);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 1, (h) lazyArr[1].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor) || formField != null) {
            bVarB.i(serialDescriptor, 2, (h) lazyArr[2].getF87262a(), formField);
        }
        if (bVarB.o(serialDescriptor) || operationType != null) {
            bVarB.i(serialDescriptor, 3, (h) lazyArr[3].getF87262a(), operationType);
        }
        if (bVarB.o(serialDescriptor) || addressFormLynxConfig != null) {
            bVarB.i(serialDescriptor, 4, AddressFormLynxConfig$$serializer.INSTANCE, addressFormLynxConfig);
        }
        if (bVarB.o(serialDescriptor) || map != null) {
            bVarB.i(serialDescriptor, 5, (h) lazyArr[5].getF87262a(), map);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
