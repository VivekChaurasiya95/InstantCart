package in.swiggy.android.instamart_base.product;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/instamart_base/product/LpgCallout.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/instamart_base/product/LpgCallout;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/instamart_base/product/LpgCallout;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/instamart_base/product/LpgCallout;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class LpgCallout$$serializer implements f0 {

    @NotNull
    public static final LpgCallout$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        LpgCallout$$serializer lpgCallout$$serializer = new LpgCallout$$serializer();
        INSTANCE = lpgCallout$$serializer;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.product.LpgCallout", lpgCallout$$serializer, 5);
        l1Var.k("logo", true);
        l1Var.k("imageSize", true);
        l1Var.k(EntityTileTextContainer.TITLE, true);
        l1Var.k("subTitle", true);
        l1Var.k("lpgType", true);
        descriptor = l1Var;
    }

    private LpgCallout$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = LpgCallout.$childSerializers;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{j.x(CalloutMedia$$serializer.INSTANCE), j.x(ViewStyling$$serializer.INSTANCE), j.x(z1Var), j.x(z1Var), lazyArr[4].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final LpgCallout deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = LpgCallout.$childSerializers;
        boolean z = true;
        int i2 = 0;
        CalloutMedia calloutMedia = null;
        ViewStyling viewStyling = null;
        String str = null;
        String str2 = null;
        LpgCallout.LpgType lpgType = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                calloutMedia = (CalloutMedia) aVarB.n(serialDescriptor, 0, CalloutMedia$$serializer.INSTANCE, calloutMedia);
                i2 |= 1;
            } else if (iO == 1) {
                viewStyling = (ViewStyling) aVarB.n(serialDescriptor, 1, ViewStyling$$serializer.INSTANCE, viewStyling);
                i2 |= 2;
            } else if (iO == 2) {
                str = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str);
                i2 |= 4;
            } else if (iO == 3) {
                str2 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str2);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    c.f(iO);
                    return null;
                }
                lpgType = (LpgCallout.LpgType) aVarB.x(serialDescriptor, 4, (b) lazyArr[4].getF87262a(), lpgType);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new LpgCallout(i2, calloutMedia, viewStyling, str, str2, lpgType, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull LpgCallout value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        LpgCallout.write$Self$instamart_base(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
