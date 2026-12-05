package in.swiggy.koordinates.compass.directions.api.models.swiggy;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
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
public final /* synthetic */ class j implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f84907a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j jVar = new j();
        f84907a = jVar;
        l1 l1Var = new l1("in.swiggy.koordinates.compass.directions.api.models.swiggy.SwiggyDirectionsRequest", jVar, 4);
        l1Var.k("clientId", false);
        l1Var.k(FirebaseAnalytics.Param.ORIGIN, false);
        l1Var.k(FirebaseAnalytics.Param.DESTINATION, false);
        l1Var.k("wayPoints", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = l.f84908e;
        a aVar = a.f84901a;
        return new KSerializer[]{z1.f88597a, aVar, aVar, lazyArr[3].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = l.f84908e;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        c cVar = null;
        c cVar2 = null;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                cVar = (c) aVarB.x(serialDescriptor, 1, a.f84901a, cVar);
                i2 |= 2;
            } else if (iO == 2) {
                cVar2 = (c) aVarB.x(serialDescriptor, 2, a.f84901a, cVar2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                list = (List) aVarB.x(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), list);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new l(i2, strM, cVar, cVar2, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = l.f84908e;
        bVarB.z(serialDescriptor, 0, lVar.f84909a);
        a aVar = a.f84901a;
        bVarB.C(serialDescriptor, 1, aVar, lVar.b);
        bVarB.C(serialDescriptor, 2, aVar, lVar.f84910c);
        bVarB.C(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), lVar.f84911d);
        bVarB.c(serialDescriptor);
    }
}
