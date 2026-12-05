package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ah implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ah f34653a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        ah ahVar = new ah();
        f34653a = ahVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("search_auto_suggest", ahVar, 4);
        l1Var.k("parentContentKey", false);
        l1Var.k("query", true);
        l1Var.k("requestId", true);
        l1Var.k("contentKey", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, com.facebook.appevents.j.x(z1Var), z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String str = null;
        String strM3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM2 = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                str = (String) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM3 = aVarB.m(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new SearchAutoSuggestRoute(i2, strM, strM2, str, strM3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        SearchAutoSuggestRoute searchAutoSuggestRoute = (SearchAutoSuggestRoute) obj;
        searchAutoSuggestRoute.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        String str = searchAutoSuggestRoute.f34565a;
        String str2 = searchAutoSuggestRoute.f34567d;
        String str3 = searchAutoSuggestRoute.f34566c;
        String str4 = searchAutoSuggestRoute.b;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str4, "")) {
            bVarB.z(serialDescriptor, 1, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, str.concat("/search-auto-suggest"))) {
            bVarB.z(serialDescriptor, 3, str2);
        }
        bVarB.c(serialDescriptor);
    }
}
