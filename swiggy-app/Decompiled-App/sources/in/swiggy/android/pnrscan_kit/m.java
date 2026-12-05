package in.swiggy.android.pnrscan_kit;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f62243a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        m mVar = new m();
        f62243a = mVar;
        l1 l1Var = new l1("in.swiggy.android.pnrscan_kit.PnrScanConfig", mVar, 4);
        l1Var.k(OptionalModuleUtils.OCR, true);
        l1Var.k("llm", true);
        l1Var.k("regex", true);
        l1Var.k("quality", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{f.f62233a, c.f62231a, o.f62244e[2].getF87262a(), o0.f88561a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = o.f62244e;
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        h hVar = null;
        e eVar = null;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                hVar = (h) aVarB.x(serialDescriptor, 0, f.f62233a, hVar);
                i2 |= 1;
            } else if (iO == 1) {
                eVar = (e) aVarB.x(serialDescriptor, 1, c.f62231a, eVar);
                i2 |= 2;
            } else if (iO == 2) {
                list = (List) aVarB.x(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), list);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iK = aVarB.k(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new o(i2, hVar, eVar, list, iK);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        int i2 = oVar.f62247d;
        List list = oVar.f62246c;
        e eVar = oVar.b;
        h hVar = oVar.f62245a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = o.f62244e;
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(hVar, new h())) {
            bVarB.C(serialDescriptor, 0, f.f62233a, hVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(eVar, new e())) {
            bVarB.C(serialDescriptor, 1, c.f62231a, eVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor) || i2 != 60) {
            bVarB.u(3, i2, serialDescriptor);
        }
        bVarB.c(serialDescriptor);
    }
}
