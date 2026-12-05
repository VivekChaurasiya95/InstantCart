package in.swiggy.android.web.assetaggregator;

import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f68540a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f68540a = aVar;
        l1 l1Var = new l1("in.swiggy.android.web.assetaggregator.AssetAggregatorUrlsConfig", aVar, 1);
        l1Var.k("urls", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{c.b[0].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = c.b;
        boolean z = true;
        int i2 = 0;
        Map map = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else {
                if (iO != 0) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                map = (Map) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), map);
                i2 = 1;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        Map map = cVar.f68541a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = c.b;
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(map, p0.c())) {
            bVarB.C(serialDescriptor, 0, (h) lazyArr[0].getF87262a(), map);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
