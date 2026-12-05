package in.swiggy.android.compose.instamart.giftcard.customization.data;

import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f33200a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e eVar = new e();
        f33200a = eVar;
        l1 l1Var = new l1("in.swiggy.android.compose.instamart.giftcard.customization.data.CustomizeItemWidgetDto", eVar, 3);
        l1Var.k("theme_selector", true);
        l1Var.l(new d(new String[]{"themeSelector"}));
        l1Var.k("recipient_options", true);
        l1Var.l(new d(new String[]{"recipientOptions"}));
        l1Var.k("message", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{com.facebook.appevents.j.x(r0.f33230a), g.f33203d[1].getF87262a(), com.facebook.appevents.j.x(o.f33225a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = g.f33203d;
        boolean z = true;
        int i2 = 0;
        t0 t0Var = null;
        List list = null;
        q qVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                t0Var = (t0) aVarB.n(serialDescriptor, 0, r0.f33230a, t0Var);
                i2 |= 1;
            } else if (iO == 1) {
                list = (List) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                qVar = (q) aVarB.n(serialDescriptor, 2, o.f33225a, qVar);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new g(i2, t0Var, list, qVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g gVar = (g) obj;
        gVar.getClass();
        q qVar = gVar.f33205c;
        List list = gVar.b;
        t0 t0Var = gVar.f33204a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = g.f33203d;
        if (bVarB.o(serialDescriptor) || t0Var != null) {
            bVarB.i(serialDescriptor, 0, r0.f33230a, t0Var);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor) || qVar != null) {
            bVarB.i(serialDescriptor, 2, o.f33225a, qVar);
        }
        bVarB.c(serialDescriptor);
    }
}
