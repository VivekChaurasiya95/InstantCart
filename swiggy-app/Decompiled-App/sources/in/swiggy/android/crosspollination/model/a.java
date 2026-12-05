package in.swiggy.android.crosspollination.model;

import com.facebook.appevents.j;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f39199a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f39199a = aVar;
        l1 l1Var = new l1("in.swiggy.android.crosspollination.model.CrossPollinationTimeStamps", aVar, 4);
        l1Var.k("tabIdentifier", true);
        l1Var.k("tabName", true);
        l1Var.k("homepageTakeoverTs", true);
        l1Var.k("bottomBarPopupTs", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        v0 v0Var = v0.f88578a;
        return new KSerializer[]{kSerializerX, kSerializerX2, j.x(v0Var), j.x(v0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        Long l2 = null;
        Long l3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else if (iO == 1) {
                str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                i2 |= 2;
            } else if (iO == 2) {
                l2 = (Long) aVarB.n(serialDescriptor, 2, v0.f88578a, l2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                l3 = (Long) aVarB.n(serialDescriptor, 3, v0.f88578a, l3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, str, str2, l2, l3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        Long l2 = cVar.f39202d;
        Long l3 = cVar.f39201c;
        String str = cVar.b;
        String str2 = cVar.f39200a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || l3 != null) {
            bVarB.i(serialDescriptor, 2, v0.f88578a, l3);
        }
        if (bVarB.o(serialDescriptor) || l2 != null) {
            bVarB.i(serialDescriptor, 3, v0.f88578a, l2);
        }
        bVarB.c(serialDescriptor);
    }
}
