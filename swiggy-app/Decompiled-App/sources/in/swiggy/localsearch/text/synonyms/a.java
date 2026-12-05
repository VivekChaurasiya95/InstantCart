package in.swiggy.localsearch.text.synonyms;

import java.util.Collection;
import java.util.Map;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.u1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f85082a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f85082a = aVar;
        l1 l1Var = new l1("in.swiggy.localsearch.text.synonyms.SynonymsData", aVar, 2);
        l1Var.k("synonyms", true);
        l1Var.k("indices", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = SynonymsData.$childSerializers;
        return new KSerializer[]{lazyArr[0].getF87262a(), lazyArr[1].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = SynonymsData.$childSerializers;
        boolean z = true;
        int i2 = 0;
        Collection collection = null;
        Map map = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                collection = (Collection) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), collection);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                map = (Map) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), map);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new SynonymsData(i2, collection, map, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        SynonymsData synonymsData = (SynonymsData) obj;
        synonymsData.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        SynonymsData.write$Self$localsearch_release(synonymsData, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
