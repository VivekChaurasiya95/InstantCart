package in.swiggy.android.instamart.config;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f53411a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f53411a = aVar;
        l1 l1Var = new l1("in.swiggy.android.instamart.config.IMDifferentialAssortmentBrandingConfig", aVar, 2);
        l1Var.k("featuredProductCard", true);
        l1Var.k("imReel", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{com.facebook.appevents.j.x(c.f53412a), com.facebook.appevents.j.x(f.f53414a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        e eVar = null;
        h hVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                eVar = (e) aVarB.n(serialDescriptor, 0, c.f53412a, eVar);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                hVar = (h) aVarB.n(serialDescriptor, 1, f.f53414a, hVar);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new i(i2, eVar, hVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        h hVar = iVar.b;
        e eVar = iVar.f53420a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || eVar != null) {
            bVarB.i(serialDescriptor, 0, c.f53412a, eVar);
        }
        if (bVarB.o(serialDescriptor) || hVar != null) {
            bVarB.i(serialDescriptor, 1, f.f53414a, hVar);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
