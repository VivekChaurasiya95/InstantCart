package in.swiggy.android.commonsui.view.storyView.model;

import com.facebook.appevents.j;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f32958a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f32958a = bVar;
        l1 l1Var = new l1("in.swiggy.android.commonsui.view.storyView.model.BrandPagesData", bVar, 5);
        l1Var.k("mediaType", true);
        l1Var.k("mediaId", true);
        l1Var.k("durationSeen", true);
        l1Var.k("totalDuration", true);
        l1Var.k("thumbnail", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = j.x((KSerializer) d.f32959f[0].getF87262a());
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{kSerializerX, j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = d.f32959f;
        boolean z = true;
        int i2 = 0;
        BrandPageMediaType brandPageMediaType = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                brandPageMediaType = (BrandPageMediaType) aVarB.n(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), brandPageMediaType);
                i2 |= 1;
            } else if (iO == 1) {
                str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                i2 |= 2;
            } else if (iO == 2) {
                str2 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str2);
                i2 |= 4;
            } else if (iO == 3) {
                str3 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str3);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                str4 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str4);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new d(i2, brandPageMediaType, str, str2, str3, str4);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        String str = dVar.f32963e;
        String str2 = dVar.b;
        BrandPageMediaType brandPageMediaType = dVar.f32960a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = d.f32959f;
        if (bVarB.o(serialDescriptor) || brandPageMediaType != BrandPageMediaType.NONE) {
            bVarB.i(serialDescriptor, 0, (h) lazyArr[0].getF87262a(), brandPageMediaType);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || dVar.f32961c != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, dVar.f32961c);
        }
        if (bVarB.o(serialDescriptor) || dVar.f32962d != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, dVar.f32962d);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 4, z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }
}
