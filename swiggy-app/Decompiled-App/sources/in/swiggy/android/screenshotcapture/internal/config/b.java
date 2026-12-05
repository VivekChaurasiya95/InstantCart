package in.swiggy.android.screenshotcapture.internal.config;

import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f63062a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f63062a = bVar;
        l1 l1Var = new l1("in.swiggy.android.screenshotcapture.internal.config.RolloutConfigDto", bVar, 3);
        l1Var.k("screenshot_capture_enabled", true);
        l1Var.k("sampling_percentage", true);
        l1Var.k("extra_params", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{h.f88527a, o0.f88561a, d.f63063d[2].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = d.f63063d;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        int iK = 0;
        Map map = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                z2 = aVarB.z(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                iK = aVarB.k(serialDescriptor, 1);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                map = (Map) aVarB.x(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), map);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new d(i2, z2, iK, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        Map map = dVar.f63065c;
        int i2 = dVar.b;
        boolean z = dVar.f63064a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = d.f63063d;
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 0, z);
        }
        if (bVarB.o(serialDescriptor) || i2 != 0) {
            bVarB.u(1, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(map, p0.c())) {
            bVarB.C(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), map);
        }
        bVarB.c(serialDescriptor);
    }
}
