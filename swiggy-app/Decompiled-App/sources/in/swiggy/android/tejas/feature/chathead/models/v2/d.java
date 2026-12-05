package in.swiggy.android.tejas.feature.chathead.models.v2;

import com.facebook.appevents.j;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements f0 {

    @NotNull
    public static final d INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        INSTANCE = dVar;
        l1 l1Var = new l1("in.swiggy.android.tejas.feature.chathead.models.v2.ConversationV2", dVar, 9);
        l1Var.k("avatarUrl", false);
        l1Var.k("conversationId", false);
        l1Var.k("deepLink", false);
        l1Var.k(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, false);
        l1Var.k("lastMessage", false);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k("unreadCount", false);
        l1Var.k("orderType", false);
        l1Var.k("messagePriority", true);
        descriptor = l1Var;
    }

    private d() {
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(g.a.INSTANCE), j.x(z1Var), j.x(o0.f88561a), j.x(z1Var), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Object obj = null;
        boolean z = true;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        g gVar = null;
        String str6 = null;
        Integer num = null;
        String str7 = null;
        int i2 = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str2 = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str2);
                    i2 |= 1;
                    break;
                case 1:
                    str3 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str3);
                    i2 |= 2;
                    break;
                case 2:
                    str4 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str4);
                    i2 |= 4;
                    break;
                case 3:
                    str5 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str5);
                    i2 |= 8;
                    break;
                case 4:
                    gVar = (g) aVarB.n(serialDescriptor, 4, g.a.INSTANCE, gVar);
                    i2 |= 16;
                    break;
                case 5:
                    str6 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str6);
                    i2 |= 32;
                    break;
                case 6:
                    num = (Integer) aVarB.n(serialDescriptor, 6, o0.f88561a, num);
                    i2 |= 64;
                    break;
                case 7:
                    str7 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str7);
                    i2 |= 128;
                    break;
                case 8:
                    str = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str);
                    i2 |= 256;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new f(i2, str2, str3, str4, str5, gVar, str6, num, str7, str);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        f.k(fVar, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
