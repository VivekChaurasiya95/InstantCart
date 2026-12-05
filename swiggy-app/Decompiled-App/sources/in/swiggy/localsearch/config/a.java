package in.swiggy.localsearch.config;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f85067a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f85067a = aVar;
        l1 l1Var = new l1("in.swiggy.localsearch.config.TextSearchConfig", aVar, 2);
        l1Var.k("synonyms", true);
        l1Var.k("scoreGroupDividers", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = c.f85068c;
        return new KSerializer[]{lazyArr[0].getF87262a(), lazyArr[1].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = c.f85068c;
        boolean z = true;
        int i2 = 0;
        Collection collection = null;
        List list = null;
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
                list = (List) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, collection, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        List list = cVar.b;
        Collection collection = cVar.f85069a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = c.f85068c;
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(collection, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 0, (h) lazyArr[0].getF87262a(), collection);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, a0.j(Float.valueOf(0.75f), Float.valueOf(0.25f)))) {
            bVarB.C(serialDescriptor, 1, (h) lazyArr[1].getF87262a(), list);
        }
        bVarB.c(serialDescriptor);
    }
}
