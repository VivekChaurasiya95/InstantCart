package in.swiggy.android.compose.screen.host;

import com.newrelic.agent.android.agentdata.HexAttribute;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m3 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m3 f35227a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        m3 m3Var = new m3();
        f35227a = m3Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("in.swiggy.android.compose.screen.host.DocUploadStatusRouteItem", m3Var, 6);
        l1Var.k(HexAttribute.HEX_ATTR_FILENAME, false);
        l1Var.k("isSuccess", false);
        l1Var.k("errorMessage", true);
        l1Var.k("docId", true);
        l1Var.k("docType", true);
        l1Var.k("errorType", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{z1Var, kotlinx.serialization.internal.h.f88527a, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        String strM = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    z2 = aVarB.z(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    str = (String) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str);
                    i2 |= 4;
                    break;
                case 3:
                    str2 = (String) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str2);
                    i2 |= 8;
                    break;
                case 4:
                    str3 = (String) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str3);
                    i2 |= 16;
                    break;
                case 5:
                    str4 = (String) aVarB.n(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str4);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new DocUploadStatusRouteItem(strM, str, i2, str2, z2, str3, str4);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        DocUploadStatusRouteItem docUploadStatusRouteItem = (DocUploadStatusRouteItem) obj;
        docUploadStatusRouteItem.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        String str = docUploadStatusRouteItem.f33915a;
        String str2 = docUploadStatusRouteItem.f33919f;
        String str3 = docUploadStatusRouteItem.f33918e;
        String str4 = docUploadStatusRouteItem.f33917d;
        String str5 = docUploadStatusRouteItem.f33916c;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.y(serialDescriptor, 1, docUploadStatusRouteItem.b);
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        bVarB.c(serialDescriptor);
    }
}
