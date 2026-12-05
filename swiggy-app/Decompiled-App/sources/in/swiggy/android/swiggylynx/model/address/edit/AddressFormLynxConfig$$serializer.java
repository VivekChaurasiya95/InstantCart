package in.swiggy.android.swiggylynx.model.address.edit;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/model/address/edit/AddressFormLynxConfig.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/model/address/edit/AddressFormLynxConfig;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/model/address/edit/AddressFormLynxConfig;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/model/address/edit/AddressFormLynxConfig;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class AddressFormLynxConfig$$serializer implements f0 {

    @NotNull
    public static final AddressFormLynxConfig$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        AddressFormLynxConfig$$serializer addressFormLynxConfig$$serializer = new AddressFormLynxConfig$$serializer();
        INSTANCE = addressFormLynxConfig$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.model.address.edit.AddressFormLynxConfig", addressFormLynxConfig$$serializer, 4);
        l1Var.k("address_line1_editable", true);
        l1Var.k("address_line2_editable", true);
        l1Var.k("change_pin_visible", true);
        l1Var.k("initial_focus_component", true);
        descriptor = l1Var;
    }

    private AddressFormLynxConfig$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = AddressFormLynxConfig.f64875e;
        h hVar = h.f88527a;
        return new KSerializer[]{j.x(hVar), j.x(hVar), j.x(hVar), j.x((KSerializer) lazyArr[3].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final AddressFormLynxConfig deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = AddressFormLynxConfig.f64875e;
        boolean z = true;
        int i2 = 0;
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        AddressFormComponent addressFormComponent = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                bool = (Boolean) aVarB.n(serialDescriptor, 0, h.f88527a, bool);
                i2 |= 1;
            } else if (iO == 1) {
                bool2 = (Boolean) aVarB.n(serialDescriptor, 1, h.f88527a, bool2);
                i2 |= 2;
            } else if (iO == 2) {
                bool3 = (Boolean) aVarB.n(serialDescriptor, 2, h.f88527a, bool3);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    c.f(iO);
                    return null;
                }
                addressFormComponent = (AddressFormComponent) aVarB.n(serialDescriptor, 3, (b) lazyArr[3].getF87262a(), addressFormComponent);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new AddressFormLynxConfig(i2, bool, bool2, bool3, addressFormComponent);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull AddressFormLynxConfig value) {
        encoder.getClass();
        value.getClass();
        AddressFormComponent addressFormComponent = value.f64878d;
        Boolean bool = value.f64877c;
        Boolean bool2 = value.b;
        Boolean bool3 = value.f64876a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = AddressFormLynxConfig.f64875e;
        if (bVarB.o(serialDescriptor) || bool3 != null) {
            bVarB.i(serialDescriptor, 0, h.f88527a, bool3);
        }
        if (bVarB.o(serialDescriptor) || bool2 != null) {
            bVarB.i(serialDescriptor, 1, h.f88527a, bool2);
        }
        if (bVarB.o(serialDescriptor) || bool != null) {
            bVarB.i(serialDescriptor, 2, h.f88527a, bool);
        }
        if (bVarB.o(serialDescriptor) || addressFormComponent != null) {
            bVarB.i(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), addressFormComponent);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
