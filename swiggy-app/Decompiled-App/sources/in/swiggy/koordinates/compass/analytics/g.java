package in.swiggy.koordinates.compass.analytics;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f84831a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        g gVar = new g();
        f84831a = gVar;
        l1 l1Var = new l1("in.swiggy.koordinates.compass.analytics.HalfCardAttributes", gVar, 2);
        l1Var.k("half-card-source", true);
        l1Var.k("address-list", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{com.facebook.appevents.j.x(z1.f88597a), com.facebook.appevents.j.x((KSerializer) i.f84832c[1].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = i.f84832c;
        boolean z = true;
        int i2 = 0;
        String str = null;
        ArrayList arrayList = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                arrayList = (ArrayList) aVarB.n(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), arrayList);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        i iVar = new i();
        if ((i2 & 1) == 0) {
            iVar.f84833a = null;
        } else {
            iVar.f84833a = str;
        }
        if ((i2 & 2) == 0) {
            iVar.b = null;
            return iVar;
        }
        iVar.b = arrayList;
        return iVar;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = i.f84832c;
        if (bVarB.o(serialDescriptor) || iVar.f84833a != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, iVar.f84833a);
        }
        if (bVarB.o(serialDescriptor) || iVar.b != null) {
            bVarB.i(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), iVar.b);
        }
        bVarB.c(serialDescriptor);
    }
}
