package in.swiggy.android.swiggylocation.utils.eventmanager;

import com.facebook.appevents.j;
import in.swiggy.koordinates.compass.analytics.d;
import in.swiggy.koordinates.compass.analytics.f;
import in.swiggy.koordinates.compass.analytics.g;
import in.swiggy.koordinates.compass.analytics.i;
import in.swiggy.koordinates.compass.analytics.l;
import kotlin.jvm.internal.Intrinsics;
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
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f64819a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f64819a = aVar;
        l1 l1Var = new l1("in.swiggy.android.swiggylocation.utils.eventmanager.LocationEventManager", aVar, 11);
        l1Var.k("location-common-attributes", true);
        l1Var.k("half-card-details", true);
        l1Var.k("default-address", true);
        l1Var.k("changed-address", true);
        l1Var.k("cart-default-address", true);
        l1Var.k("cart-changed-address", true);
        l1Var.k("final-address", true);
        l1Var.k("last_order_details", true);
        l1Var.k("xp_flag_two_steps", true);
        l1Var.k("flow_id", true);
        l1Var.k("xp_enable_half_card_single_click_to_proceed", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = j.x(in.swiggy.koordinates.compass.analytics.j.f84834a);
        KSerializer kSerializerX2 = j.x(g.f84831a);
        in.swiggy.koordinates.compass.analytics.a aVar = in.swiggy.koordinates.compass.analytics.a.f84820a;
        KSerializer kSerializerX3 = j.x(aVar);
        KSerializer kSerializerX4 = j.x(aVar);
        KSerializer kSerializerX5 = j.x(aVar);
        KSerializer kSerializerX6 = j.x(aVar);
        KSerializer kSerializerX7 = j.x(aVar);
        KSerializer kSerializerX8 = j.x(d.f84826a);
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, kSerializerX6, kSerializerX7, kSerializerX8, j.x(z1Var), j.x(z1Var), j.x(z1Var)};
    }

    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [in.swiggy.koordinates.compass.analytics.c, in.swiggy.koordinates.compass.analytics.f, in.swiggy.koordinates.compass.analytics.i] */
    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        ?? r1;
        String str;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        String str2 = null;
        String str3 = null;
        boolean z = true;
        int i2 = 0;
        l lVar = null;
        i iVar = null;
        in.swiggy.koordinates.compass.analytics.c cVar = null;
        in.swiggy.koordinates.compass.analytics.c cVar2 = null;
        in.swiggy.koordinates.compass.analytics.c cVar3 = null;
        in.swiggy.koordinates.compass.analytics.c cVar4 = null;
        in.swiggy.koordinates.compass.analytics.c cVar5 = null;
        f fVar = null;
        String str4 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    lVar = (l) aVarB.n(serialDescriptor, 0, in.swiggy.koordinates.compass.analytics.j.f84834a, lVar);
                    i2 |= 1;
                    break;
                case 1:
                    iVar = (i) aVarB.n(serialDescriptor, 1, g.f84831a, iVar);
                    i2 |= 2;
                    break;
                case 2:
                    cVar = (in.swiggy.koordinates.compass.analytics.c) aVarB.n(serialDescriptor, 2, in.swiggy.koordinates.compass.analytics.a.f84820a, cVar);
                    i2 |= 4;
                    break;
                case 3:
                    cVar2 = (in.swiggy.koordinates.compass.analytics.c) aVarB.n(serialDescriptor, 3, in.swiggy.koordinates.compass.analytics.a.f84820a, cVar2);
                    i2 |= 8;
                    break;
                case 4:
                    cVar3 = (in.swiggy.koordinates.compass.analytics.c) aVarB.n(serialDescriptor, 4, in.swiggy.koordinates.compass.analytics.a.f84820a, cVar3);
                    i2 |= 16;
                    break;
                case 5:
                    cVar4 = (in.swiggy.koordinates.compass.analytics.c) aVarB.n(serialDescriptor, 5, in.swiggy.koordinates.compass.analytics.a.f84820a, cVar4);
                    i2 |= 32;
                    break;
                case 6:
                    cVar5 = (in.swiggy.koordinates.compass.analytics.c) aVarB.n(serialDescriptor, 6, in.swiggy.koordinates.compass.analytics.a.f84820a, cVar5);
                    i2 |= 64;
                    break;
                case 7:
                    fVar = (f) aVarB.n(serialDescriptor, 7, d.f84826a, fVar);
                    i2 |= 128;
                    break;
                case 8:
                    str4 = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str4);
                    i2 |= 256;
                    break;
                case 9:
                    str3 = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str3);
                    i2 |= 512;
                    break;
                case 10:
                    str2 = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str2);
                    i2 |= 1024;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
            z = z;
        }
        aVarB.c(serialDescriptor);
        c cVar6 = new c();
        if ((i2 & 1) == 0) {
            r1 = 0;
            cVar6.f64820a = null;
        } else {
            r1 = 0;
            cVar6.f64820a = lVar;
        }
        if ((i2 & 2) == 0) {
            cVar6.b = r1;
        } else {
            cVar6.b = iVar;
        }
        if ((i2 & 4) == 0) {
            cVar6.f64821c = r1;
        } else {
            cVar6.f64821c = cVar;
        }
        if ((i2 & 8) == 0) {
            cVar6.f64822d = r1;
        } else {
            cVar6.f64822d = cVar2;
        }
        if ((i2 & 16) == 0) {
            cVar6.f64823e = r1;
        } else {
            cVar6.f64823e = cVar3;
        }
        if ((i2 & 32) == 0) {
            cVar6.f64824f = r1;
        } else {
            cVar6.f64824f = cVar4;
        }
        if ((i2 & 64) == 0) {
            cVar6.f64825g = r1;
        } else {
            cVar6.f64825g = cVar5;
        }
        if ((i2 & 128) == 0) {
            cVar6.f64826h = r1;
        } else {
            cVar6.f64826h = fVar;
        }
        if ((i2 & 256) == 0) {
            cVar6.f64827i = "null";
        } else {
            cVar6.f64827i = str4;
        }
        if ((i2 & 512) == 0) {
            str = null;
            cVar6.f64828j = null;
        } else {
            str = null;
            cVar6.f64828j = str3;
        }
        if ((i2 & 1024) == 0) {
            cVar6.f64829k = str;
            return cVar6;
        }
        cVar6.f64829k = str2;
        return cVar6;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        String str = cVar.f64829k;
        String str2 = cVar.f64827i;
        f fVar = cVar.f64826h;
        in.swiggy.koordinates.compass.analytics.c cVar2 = cVar.f64824f;
        in.swiggy.koordinates.compass.analytics.c cVar3 = cVar.f64823e;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || cVar.f64820a != null) {
            bVarB.i(serialDescriptor, 0, in.swiggy.koordinates.compass.analytics.j.f84834a, cVar.f64820a);
        }
        if (bVarB.o(serialDescriptor) || cVar.b != null) {
            bVarB.i(serialDescriptor, 1, g.f84831a, cVar.b);
        }
        if (bVarB.o(serialDescriptor) || cVar.f64821c != null) {
            bVarB.i(serialDescriptor, 2, in.swiggy.koordinates.compass.analytics.a.f84820a, cVar.f64821c);
        }
        if (bVarB.o(serialDescriptor) || cVar.f64822d != null) {
            bVarB.i(serialDescriptor, 3, in.swiggy.koordinates.compass.analytics.a.f84820a, cVar.f64822d);
        }
        if (bVarB.o(serialDescriptor) || cVar3 != null) {
            bVarB.i(serialDescriptor, 4, in.swiggy.koordinates.compass.analytics.a.f84820a, cVar3);
        }
        if (bVarB.o(serialDescriptor) || cVar2 != null) {
            bVarB.i(serialDescriptor, 5, in.swiggy.koordinates.compass.analytics.a.f84820a, cVar2);
        }
        if (bVarB.o(serialDescriptor) || cVar.f64825g != null) {
            bVarB.i(serialDescriptor, 6, in.swiggy.koordinates.compass.analytics.a.f84820a, cVar.f64825g);
        }
        if (bVarB.o(serialDescriptor) || fVar != null) {
            bVarB.i(serialDescriptor, 7, d.f84826a, fVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "null")) {
            bVarB.i(serialDescriptor, 8, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || cVar.f64828j != null) {
            bVarB.i(serialDescriptor, 9, z1.f88597a, cVar.f64828j);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 10, z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
