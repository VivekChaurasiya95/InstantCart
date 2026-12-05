package in.swiggy.android.searchpagecommons.gifting;

import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f63842a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        f63842a = cVar;
        l1 l1Var = new l1("in.swiggy.android.searchpagecommons.gifting.GiftingSearchConfig.PlaceHolder", cVar, 2);
        l1Var.k("initialPlaceHolder", false);
        l1Var.k("tokens", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{z1.f88597a, e.f63843c[1].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = e.f63843c;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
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
        return new e(strM, i2, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = e.f63843c;
        bVarB.z(serialDescriptor, 0, eVar.f63844a);
        bVarB.C(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), eVar.b);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
