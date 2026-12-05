package in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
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
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/CartSocialMarkerStyle.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/CartSocialMarkerStyle;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/CartSocialMarkerStyle;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/CartSocialMarkerStyle;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class CartSocialMarkerStyle$$serializer implements f0 {

    @NotNull
    public static final CartSocialMarkerStyle$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        CartSocialMarkerStyle$$serializer cartSocialMarkerStyle$$serializer = new CartSocialMarkerStyle$$serializer();
        INSTANCE = cartSocialMarkerStyle$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartSocialMarkerStyle", cartSocialMarkerStyle$$serializer, 4);
        l1Var.k("social_marker_type", false);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k("text_style", false);
        l1Var.k("text_color", false);
        descriptor = l1Var;
    }

    private CartSocialMarkerStyle$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = j.x((KSerializer) CartSocialMarkerStyle.f65101e[0].getF87262a());
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{kSerializerX, j.x(z1Var), j.x(z1Var), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final CartSocialMarkerStyle deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = CartSocialMarkerStyle.f65101e;
        boolean z = true;
        int i2 = 0;
        SocialMarkerType socialMarkerType = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                socialMarkerType = (SocialMarkerType) aVarB.n(serialDescriptor, 0, (b) lazyArr[0].getF87262a(), socialMarkerType);
                i2 |= 1;
            } else if (iO == 1) {
                str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                i2 |= 2;
            } else if (iO == 2) {
                str2 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    c.f(iO);
                    return null;
                }
                str3 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new CartSocialMarkerStyle(i2, socialMarkerType, str, str2, str3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull CartSocialMarkerStyle value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.i(serialDescriptor, 0, (h) CartSocialMarkerStyle.f65101e[0].getF87262a(), value.f65102a);
        z1 z1Var = z1.f88597a;
        bVarB.i(serialDescriptor, 1, z1Var, value.b);
        bVarB.i(serialDescriptor, 2, z1Var, value.f65103c);
        bVarB.i(serialDescriptor, 3, z1Var, value.f65104d);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
