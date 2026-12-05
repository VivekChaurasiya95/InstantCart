package in.swiggy.android.instamart_base.store.data;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f54211a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        f54211a = cVar;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.store.data.Discount", cVar, 19);
        l1Var.k(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, false);
        l1Var.k("short_description", false);
        l1Var.k("discount_type", false);
        l1Var.k("logo_id", false);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k("sub_title", false);
        l1Var.k("tnc", false);
        l1Var.k("coupon_code", false);
        l1Var.k("super_offer", false);
        l1Var.k("discount_cap", false);
        l1Var.k("valid_till", false);
        l1Var.k("offer_id", false);
        l1Var.k("minimum_order_value", false);
        l1Var.k("discount_value", false);
        l1Var.k("nudge", false);
        l1Var.k("prev_mov_text", false);
        l1Var.k("post_mov_text", false);
        l1Var.k("discount_on_type", false);
        l1Var.k("inclusive_offer_tag", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = e.t;
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX3 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX4 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX5 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX6 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX7 = com.facebook.appevents.j.x((KSerializer) lazyArr[6].getF87262a());
        KSerializer kSerializerX8 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX9 = com.facebook.appevents.j.x(kotlinx.serialization.internal.h.f88527a);
        x xVar = x.f88583a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, kSerializerX6, kSerializerX7, kSerializerX8, kSerializerX9, com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(l.f54230a), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(i.f54226a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        String str;
        List list;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = e.t;
        String str2 = null;
        String str3 = null;
        Double d2 = null;
        Boolean bool = null;
        Double d3 = null;
        String str4 = null;
        int i3 = 0;
        Double d4 = null;
        n nVar = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        k kVar = null;
        List list2 = null;
        boolean z = true;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    str = str8;
                    z = false;
                    str3 = str3;
                    list2 = list2;
                    str8 = str;
                    str2 = str2;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str8);
                    i3 |= 1;
                    str3 = str3;
                    list2 = list2;
                    str4 = str4;
                    str8 = str;
                    str2 = str2;
                    break;
                case 1:
                    list = list2;
                    str9 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str9);
                    i3 |= 2;
                    str10 = str10;
                    list2 = list;
                    str4 = str4;
                    str2 = str2;
                    break;
                case 2:
                    list = list2;
                    str10 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str10);
                    i3 |= 4;
                    list2 = list;
                    str4 = str4;
                    str2 = str2;
                    break;
                case 3:
                    list = list2;
                    str11 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str11);
                    i3 |= 8;
                    list2 = list;
                    str4 = str4;
                    str2 = str2;
                    break;
                case 4:
                    list = list2;
                    str12 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str12);
                    i3 |= 16;
                    list2 = list;
                    str4 = str4;
                    str2 = str2;
                    break;
                case 5:
                    list = list2;
                    str13 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str13);
                    i3 |= 32;
                    list2 = list;
                    str4 = str4;
                    str2 = str2;
                    break;
                case 6:
                    str2 = str2;
                    str4 = str4;
                    list2 = (List) aVarB.n(serialDescriptor, 6, (kotlinx.serialization.b) lazyArr[6].getF87262a(), list2);
                    i3 |= 64;
                    str4 = str4;
                    str2 = str2;
                    break;
                case 7:
                    str2 = str2;
                    str4 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str4);
                    i3 |= 128;
                    list2 = list2;
                    str2 = str2;
                    break;
                case 8:
                    str4 = str4;
                    list2 = list2;
                    bool = (Boolean) aVarB.n(serialDescriptor, 8, kotlinx.serialization.internal.h.f88527a, bool);
                    i3 |= 256;
                    list2 = list2;
                    str4 = str4;
                    break;
                case 9:
                    str4 = str4;
                    list2 = list2;
                    d2 = (Double) aVarB.n(serialDescriptor, 9, x.f88583a, d2);
                    i3 |= 512;
                    list2 = list2;
                    str4 = str4;
                    break;
                case 10:
                    str4 = str4;
                    list2 = list2;
                    str3 = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str3);
                    i3 |= 1024;
                    list2 = list2;
                    str4 = str4;
                    break;
                case 11:
                    str4 = str4;
                    list2 = list2;
                    str2 = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str2);
                    i3 |= Barcode.FORMAT_PDF417;
                    list2 = list2;
                    str4 = str4;
                    break;
                case 12:
                    str4 = str4;
                    list2 = list2;
                    d3 = (Double) aVarB.n(serialDescriptor, 12, x.f88583a, d3);
                    i3 |= 4096;
                    list2 = list2;
                    str4 = str4;
                    break;
                case 13:
                    str4 = str4;
                    list2 = list2;
                    d4 = (Double) aVarB.n(serialDescriptor, 13, x.f88583a, d4);
                    i3 |= 8192;
                    list2 = list2;
                    str4 = str4;
                    break;
                case 14:
                    str4 = str4;
                    list2 = list2;
                    nVar = (n) aVarB.n(serialDescriptor, 14, l.f54230a, nVar);
                    i3 |= 16384;
                    list2 = list2;
                    str4 = str4;
                    break;
                case 15:
                    str5 = (String) aVarB.n(serialDescriptor, 15, z1.f88597a, str5);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    list2 = list2;
                    str4 = str4;
                    break;
                case 16:
                    str6 = (String) aVarB.n(serialDescriptor, 16, z1.f88597a, str6);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    list2 = list2;
                    str4 = str4;
                    break;
                case 17:
                    str7 = (String) aVarB.n(serialDescriptor, 17, z1.f88597a, str7);
                    i2 = 131072;
                    i3 |= i2;
                    list2 = list2;
                    str4 = str4;
                    break;
                case 18:
                    kVar = (k) aVarB.n(serialDescriptor, 18, i.f54226a, kVar);
                    i2 = 262144;
                    i3 |= i2;
                    list2 = list2;
                    str4 = str4;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        String str14 = str2;
        List list3 = list2;
        String str15 = str8;
        String str16 = str9;
        String str17 = str10;
        aVarB.c(serialDescriptor);
        return new e(i3, str15, str16, str17, str11, str12, str13, list3, str4, bool, d2, str3, str14, d3, d4, nVar, str5, str6, str7, kVar);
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
        e.d(eVar, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
