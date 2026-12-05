package in.swiggy.android.compass.reverseGeocode;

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
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f33104a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        u uVar = new u();
        f33104a = uVar;
        l1 l1Var = new l1("in.swiggy.android.compass.reverseGeocode.RgComponents", uVar, 6);
        l1Var.k("bounds", true);
        l1Var.k("long_name", false);
        l1Var.k("short_name", false);
        l1Var.k("types", false);
        l1Var.k("components", true);
        l1Var.k("enable_select_from_map", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = w.f33105g;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{lazyArr[0].getF87262a(), z1Var, z1Var, lazyArr[3].getF87262a(), com.facebook.appevents.j.x((KSerializer) lazyArr[4].getF87262a()), kotlinx.serialization.internal.h.f88527a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = w.f33105g;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        List list = null;
        String strM = null;
        String strM2 = null;
        List list2 = null;
        List list3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    list = (List) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                    i2 |= 1;
                    break;
                case 1:
                    strM = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    list2 = (List) aVarB.x(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), list2);
                    i2 |= 8;
                    break;
                case 4:
                    list3 = (List) aVarB.n(serialDescriptor, 4, (kotlinx.serialization.b) lazyArr[4].getF87262a(), list3);
                    i2 |= 16;
                    break;
                case 5:
                    z2 = aVarB.z(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new w(i2, list, strM, strM2, list2, list3, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        w wVar = (w) obj;
        wVar.getClass();
        List list = wVar.f33106a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = w.f33105g;
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 0, (kotlinx.serialization.h) lazyArr[0].getF87262a(), list);
        }
        String str = wVar.b;
        boolean z = wVar.f33110f;
        List list2 = wVar.f33109e;
        bVarB.z(serialDescriptor, 1, str);
        bVarB.z(serialDescriptor, 2, wVar.f33107c);
        bVarB.C(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), wVar.f33108d);
        if (bVarB.o(serialDescriptor) || list2 != null) {
            bVarB.i(serialDescriptor, 4, (kotlinx.serialization.h) lazyArr[4].getF87262a(), list2);
        }
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 5, z);
        }
        bVarB.c(serialDescriptor);
    }
}
