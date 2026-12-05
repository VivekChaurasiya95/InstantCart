package in.swiggy.android.widget.commons.mediapolicy;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f69595a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f69595a = dVar;
        l1 l1Var = new l1("in.swiggy.android.widget.commons.mediapolicy.VideoAutoplayPolicyFeatureConfig", dVar, 4);
        l1Var.k("video_autoplay_im_home_inline_reels_enabled", true);
        l1Var.k("video_autoplay_im_pdp_enabled", true);
        l1Var.k("video_autoplay_oic_listing_enabled", true);
        l1Var.k("video_autoplay_mxn_home_enabled", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{hVar, hVar, hVar, hVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                z2 = aVarB.z(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                z3 = aVarB.z(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                z4 = aVarB.z(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                z5 = aVarB.z(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new g(i2, z2, z3, z4, z5);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g gVar = (g) obj;
        gVar.getClass();
        boolean z = gVar.f69599d;
        boolean z2 = gVar.f69598c;
        boolean z3 = gVar.b;
        boolean z4 = gVar.f69597a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || z4) {
            bVarB.y(serialDescriptor, 0, z4);
        }
        if (bVarB.o(serialDescriptor) || z3) {
            bVarB.y(serialDescriptor, 1, z3);
        }
        if (bVarB.o(serialDescriptor) || z2) {
            bVarB.y(serialDescriptor, 2, z2);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 3, z);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
