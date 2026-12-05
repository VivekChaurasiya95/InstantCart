package in.swiggy.android.mndutils.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f57194a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        f57194a = cVar;
        l1 l1Var = new l1("in.swiggy.android.mndutils.model.FullscreenLottieData", cVar, 4);
        l1Var.k("start_time", true);
        l1Var.k("end_time", true);
        l1Var.k("lottie_url", true);
        l1Var.k("max_count", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        v0 v0Var = v0.f88578a;
        return new KSerializer[]{com.facebook.appevents.j.x(v0Var), com.facebook.appevents.j.x(v0Var), com.facebook.appevents.j.x(z1.f88597a), com.facebook.appevents.j.x(o0.f88561a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        Long l2 = null;
        Long l3 = null;
        String str = null;
        Integer num = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                l2 = (Long) aVarB.n(serialDescriptor, 0, v0.f88578a, l2);
                i2 |= 1;
            } else if (iO == 1) {
                l3 = (Long) aVarB.n(serialDescriptor, 1, v0.f88578a, l3);
                i2 |= 2;
            } else if (iO == 2) {
                str = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                num = (Integer) aVarB.n(serialDescriptor, 3, o0.f88561a, num);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new e(i2, l2, l3, str, num);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        Integer num = eVar.f57197d;
        String str = eVar.f57196c;
        Long l2 = eVar.b;
        Long l3 = eVar.f57195a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || l3 != null) {
            bVarB.i(serialDescriptor, 0, v0.f88578a, l3);
        }
        if (bVarB.o(serialDescriptor) || l2 != null) {
            bVarB.i(serialDescriptor, 1, v0.f88578a, l2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 3, o0.f88561a, num);
        }
        bVarB.c(serialDescriptor);
    }
}
