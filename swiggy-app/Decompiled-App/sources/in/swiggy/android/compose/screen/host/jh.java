package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jh implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jh f35139a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        jh jhVar = new jh();
        f35139a = jhVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("search_result", jhVar, 4);
        l1Var.k("parentContentKey", false);
        l1Var.k("query", false);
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
        return new SearchResultRoute(i2, strM, strM2, str, strM3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        SearchResultRoute searchResultRoute = (SearchResultRoute) obj;
        searchResultRoute.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        String str = searchResultRoute.f34582a;
        String str2 = searchResultRoute.f34584d;
        String str3 = searchResultRoute.f34583c;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, searchResultRoute.b);
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, str.concat("/search-result"))) {
            bVarB.z(serialDescriptor, 3, str2);
        }
        bVarB.c(serialDescriptor);
    }
}
