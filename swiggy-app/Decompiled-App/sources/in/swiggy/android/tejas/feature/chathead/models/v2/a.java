package in.swiggy.android.tejas.feature.chathead.models.v2;

import com.facebook.appevents.j;
import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements f0 {

    @NotNull
    public static final a INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        INSTANCE = aVar;
        l1 l1Var = new l1("in.swiggy.android.tejas.feature.chathead.models.v2.ChatResponseV2", aVar, 2);
        l1Var.k("conversations", false);
        l1Var.k("pollingInterval", false);
        descriptor = l1Var;
    }

    private a() {
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{j.x((KSerializer) c.$childSerializers[0].getF87262a()), j.x(o0.f88561a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = c.$childSerializers;
        boolean z = true;
        int i2 = 0;
        List list = null;
        Integer num = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                list = (List) aVarB.n(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                num = (Integer) aVarB.n(serialDescriptor, 1, o0.f88561a, num);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, list, num);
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
