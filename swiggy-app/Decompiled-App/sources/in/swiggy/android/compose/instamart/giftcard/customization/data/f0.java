package in.swiggy.android.compose.instamart.giftcard.customization.data;

import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f33202a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        f0 f0Var = new f0();
        f33202a = f0Var;
        l1 l1Var = new l1("in.swiggy.android.compose.instamart.giftcard.customization.data.RecipientOptionDto", f0Var, 4);
        l1Var.k("recipient_type", true);
        l1Var.l(new d(new String[]{"recipientType"}));
        l1Var.k("radio_button_input", true);
        l1Var.l(new d(new String[]{"radioButtonInput"}));
        l1Var.k("text_inputs", true);
        l1Var.l(new d(new String[]{"textInputs"}));
        l1Var.k("mobile_number", true);
        l1Var.l(new d(new String[]{"mobileNumber"}));
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{com.facebook.appevents.j.x(z1.f88597a), com.facebook.appevents.j.x(c0.f33198a), h0.f33207e[2].getF87262a(), com.facebook.appevents.j.x(z.f33242a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = h0.f33207e;
        boolean z = true;
        int i2 = 0;
        String str = null;
        e0 e0Var = null;
        List list = null;
        b0 b0Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else if (iO == 1) {
                e0Var = (e0) aVarB.n(serialDescriptor, 1, c0.f33198a, e0Var);
                i2 |= 2;
            } else if (iO == 2) {
                list = (List) aVarB.x(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), list);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                b0Var = (b0) aVarB.n(serialDescriptor, 3, z.f33242a, b0Var);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new h0(i2, str, e0Var, list, b0Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        h0 h0Var = (h0) obj;
        h0Var.getClass();
        b0 b0Var = h0Var.f33210d;
        List list = h0Var.f33209c;
        e0 e0Var = h0Var.b;
        String str = h0Var.f33208a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = h0.f33207e;
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || e0Var != null) {
            bVarB.i(serialDescriptor, 1, c0.f33198a, e0Var);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor) || b0Var != null) {
            bVarB.i(serialDescriptor, 3, z.f33242a, b0Var);
        }
        bVarB.c(serialDescriptor);
    }
}
