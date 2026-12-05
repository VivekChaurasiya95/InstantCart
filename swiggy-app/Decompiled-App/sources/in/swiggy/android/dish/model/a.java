package in.swiggy.android.dish.model;

import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f43730a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f43730a = aVar;
        l1 l1Var = new l1("in.swiggy.android.dish.model.LocalSearchConfig", aVar, 3);
        l1Var.k("isBestSellerFlagWeight", true);
        l1Var.k("rankingGroupsDividers", true);
        l1Var.k("searchTypeWeights", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = c.f43731d;
        return new KSerializer[]{lazyArr[0].getF87262a(), lazyArr[1].getF87262a(), e.f43735a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = c.f43731d;
        boolean z = true;
        int i2 = 0;
        Map map = null;
        List list = null;
        g gVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                map = (Map) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), map);
                i2 |= 1;
            } else if (iO == 1) {
                list = (List) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                gVar = (g) aVarB.x(serialDescriptor, 2, e.f43735a, gVar);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, map, list, gVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        c.d(cVar, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
