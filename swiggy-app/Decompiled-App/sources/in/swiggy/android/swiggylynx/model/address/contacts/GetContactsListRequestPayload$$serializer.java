package in.swiggy.android.swiggylynx.model.address.contacts;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/model/address/contacts/GetContactsListRequestPayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/model/address/contacts/GetContactsListRequestPayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/model/address/contacts/GetContactsListRequestPayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/model/address/contacts/GetContactsListRequestPayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class GetContactsListRequestPayload$$serializer implements f0 {

    @NotNull
    public static final GetContactsListRequestPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        GetContactsListRequestPayload$$serializer getContactsListRequestPayload$$serializer = new GetContactsListRequestPayload$$serializer();
        INSTANCE = getContactsListRequestPayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.model.address.contacts.GetContactsListRequestPayload", getContactsListRequestPayload$$serializer, 7);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k("ctaText", false);
        l1Var.k("multiSelect", false);
        l1Var.k("maxSelection", true);
        l1Var.k("preSelectedContacts", true);
        l1Var.k("source", true);
        l1Var.k("analyticsPayload", true);
        descriptor = l1Var;
    }

    private GetContactsListRequestPayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = GetContactsListRequestPayload.f64867h;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, h.f88527a, j.x(o0.f88561a), j.x((KSerializer) lazyArr[4].getF87262a()), j.x(z1Var), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final GetContactsListRequestPayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = GetContactsListRequestPayload.f64867h;
        GetContactsListRequestPayload getContactsListRequestPayload = null;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        String strM = null;
        String strM2 = null;
        Integer num = null;
        List list = null;
        String str = null;
        String str2 = null;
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
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    z2 = aVarB.z(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    num = (Integer) aVarB.n(serialDescriptor, 3, o0.f88561a, num);
                    i2 |= 8;
                    break;
                case 4:
                    list = (List) aVarB.n(serialDescriptor, 4, (b) lazyArr[4].getF87262a(), list);
                    i2 |= 16;
                    break;
                case 5:
                    str = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str);
                    i2 |= 32;
                    break;
                case 6:
                    str2 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str2);
                    i2 |= 64;
                    break;
                default:
                    c.f(iO);
                    return getContactsListRequestPayload;
            }
            getContactsListRequestPayload = null;
        }
        aVarB.c(serialDescriptor);
        return new GetContactsListRequestPayload(i2, strM, strM2, z2, num, list, str, str2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull GetContactsListRequestPayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        f.write$Self(value, bVarB, serialDescriptor);
        Lazy[] lazyArr = GetContactsListRequestPayload.f64867h;
        String str = value.f64868a;
        String str2 = value.f64873g;
        String str3 = value.f64872f;
        List list = value.f64871e;
        Integer num = value.f64870d;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, value.b);
        bVarB.y(serialDescriptor, 2, value.f64869c);
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 3, o0.f88561a, num);
        }
        if (bVarB.o(serialDescriptor) || list != null) {
            bVarB.i(serialDescriptor, 4, (kotlinx.serialization.h) lazyArr[4].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 5, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 6, z1.f88597a, str2);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
