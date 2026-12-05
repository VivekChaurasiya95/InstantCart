package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.navigatetoscreen;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.d;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.f;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.n;
import kotlinx.serialization.json.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/navigatetoscreen/NavigateToScreenRequestPayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/navigatetoscreen/NavigateToScreenRequestPayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/navigatetoscreen/NavigateToScreenRequestPayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/navigatetoscreen/NavigateToScreenRequestPayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class NavigateToScreenRequestPayload$$serializer implements f0 {

    @NotNull
    public static final NavigateToScreenRequestPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        NavigateToScreenRequestPayload$$serializer navigateToScreenRequestPayload$$serializer = new NavigateToScreenRequestPayload$$serializer();
        INSTANCE = navigateToScreenRequestPayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.navigatetoscreen.NavigateToScreenRequestPayload", navigateToScreenRequestPayload$$serializer, 5);
        l1Var.k("type", false);
        l1Var.k("link", false);
        l1Var.k("params", true);
        l1Var.k("httpHeaders", true);
        l1Var.k("analyticsFunnel", true);
        descriptor = l1Var;
    }

    private NavigateToScreenRequestPayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        n nVar = n.f88699a;
        KSerializer kSerializerX = j.x(nVar);
        KSerializer kSerializerX2 = j.x(f.f88612a);
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, nVar, kSerializerX, kSerializerX2};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final NavigateToScreenRequestPayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        l lVar = null;
        l lVar2 = null;
        kotlinx.serialization.json.d dVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM2 = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                lVar = (l) aVarB.x(serialDescriptor, 2, n.f88699a, lVar);
                i2 |= 4;
            } else if (iO == 3) {
                lVar2 = (l) aVarB.n(serialDescriptor, 3, n.f88699a, lVar2);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    c.f(iO);
                    return null;
                }
                dVar = (kotlinx.serialization.json.d) aVarB.n(serialDescriptor, 4, f.f88612a, dVar);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new NavigateToScreenRequestPayload(i2, strM, strM2, lVar, lVar2, dVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull NavigateToScreenRequestPayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        com.swiggy.lynx.model.request.f.write$Self(value, bVarB, serialDescriptor);
        String str = value.f65786a;
        kotlinx.serialization.json.d dVar = value.f65789e;
        l lVar = value.f65788d;
        l lVar2 = value.f65787c;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, value.b);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(lVar2, new z(new HashMap()))) {
            bVarB.C(serialDescriptor, 2, n.f88699a, lVar2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(lVar, new z(new HashMap()))) {
            bVarB.i(serialDescriptor, 3, n.f88699a, lVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(dVar, new kotlinx.serialization.json.d(EmptyList.f87280a))) {
            bVarB.i(serialDescriptor, 4, f.f88612a, dVar);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
