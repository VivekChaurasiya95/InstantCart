package in.swiggy.android.swiggylynx.plugin.gifting;

import com.facebook.appevents.j;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.tejas.oldapi.models.cart.c;
import in.swiggy.android.tejas.oldapi.models.cart.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/gifting/UpdateGiftingCartItem.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/gifting/UpdateGiftingCartItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/gifting/UpdateGiftingCartItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/gifting/UpdateGiftingCartItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class UpdateGiftingCartItem$$serializer implements f0 {

    @NotNull
    public static final UpdateGiftingCartItem$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        UpdateGiftingCartItem$$serializer updateGiftingCartItem$$serializer = new UpdateGiftingCartItem$$serializer();
        INSTANCE = updateGiftingCartItem$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.gifting.UpdateGiftingCartItem", updateGiftingCartItem$$serializer, 17);
        l1Var.k(EditReceiverDetailsProcessor.KEY_ADDRESS_ID, true);
        l1Var.k(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, true);
        l1Var.k("cart_journey_ctx", true);
        l1Var.k("foodCartItems", true);
        l1Var.k("imCartItems", true);
        l1Var.k("subscriptionItems", true);
        l1Var.k("couponCodes", true);
        l1Var.k("tipDetails", true);
        l1Var.k("cartLatLong", true);
        l1Var.k("userLiveLat", true);
        l1Var.k("userLiveLng", true);
        l1Var.k("orderComment", true);
        l1Var.k("cutleryComments", true);
        l1Var.k("sld", true);
        l1Var.k("cart_type", true);
        l1Var.k("cart_saved_preferences", true);
        l1Var.k("useGiftBagPackaging", true);
        descriptor = l1Var;
    }

    private UpdateGiftingCartItem$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = UpdateGiftingCartItem.r;
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        KSerializer kSerializerX3 = j.x(c.a.INSTANCE);
        KSerializer kSerializerX4 = j.x((KSerializer) lazyArr[3].getF87262a());
        KSerializer kSerializerX5 = j.x((KSerializer) lazyArr[4].getF87262a());
        KSerializer kSerializerX6 = j.x((KSerializer) lazyArr[5].getF87262a());
        KSerializer kSerializerX7 = j.x((KSerializer) lazyArr[6].getF87262a());
        KSerializer kSerializerX8 = j.x(in.swiggy.android.tejas.oldapi.models.cart.detip.b.a.INSTANCE);
        KSerializer kSerializerX9 = j.x(e.a.INSTANCE);
        x xVar = x.f88583a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, kSerializerX6, kSerializerX7, kSerializerX8, kSerializerX9, j.x(xVar), j.x(xVar), j.x(z1Var), j.x(z1Var), j.x(o0.f88561a), j.x(z1Var), j.x((KSerializer) lazyArr[15].getF87262a()), j.x(h.f88527a)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final UpdateGiftingCartItem deserialize(@NotNull Decoder decoder) {
        int i2;
        String str;
        List list;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = UpdateGiftingCartItem.r;
        String str2 = null;
        Double d2 = null;
        Double d3 = null;
        e eVar = null;
        String str3 = null;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = null;
        int i3 = 0;
        Integer num = null;
        String str4 = null;
        Map map = null;
        Boolean bool = null;
        List list2 = null;
        List list3 = null;
        ArrayList arrayList = null;
        boolean z = true;
        String str5 = null;
        String str6 = null;
        c cVar = null;
        List list4 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    str = str5;
                    z = false;
                    d2 = d2;
                    list3 = list3;
                    str5 = str;
                    str2 = str2;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str5);
                    i3 |= 1;
                    d2 = d2;
                    list2 = list2;
                    list3 = list3;
                    str5 = str;
                    str2 = str2;
                    break;
                case 1:
                    list = list2;
                    str6 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str6);
                    i3 |= 2;
                    cVar = cVar;
                    list2 = list;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 2:
                    list = list2;
                    cVar = (c) aVarB.n(serialDescriptor, 2, c.a.INSTANCE, cVar);
                    i3 |= 4;
                    list2 = list;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 3:
                    list = list2;
                    list4 = (List) aVarB.n(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), list4);
                    i3 |= 8;
                    list2 = list;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 4:
                    str2 = str2;
                    list3 = list3;
                    list2 = (List) aVarB.n(serialDescriptor, 4, (kotlinx.serialization.b) lazyArr[4].getF87262a(), list2);
                    i3 |= 16;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 5:
                    str2 = str2;
                    list3 = (List) aVarB.n(serialDescriptor, 5, (kotlinx.serialization.b) lazyArr[5].getF87262a(), list3);
                    i3 |= 32;
                    list2 = list2;
                    str2 = str2;
                    break;
                case 6:
                    list2 = list2;
                    list3 = list3;
                    arrayList = (ArrayList) aVarB.n(serialDescriptor, 6, (kotlinx.serialization.b) lazyArr[6].getF87262a(), arrayList);
                    i3 |= 64;
                    list2 = list2;
                    list3 = list3;
                    break;
                case 7:
                    list2 = list2;
                    list3 = list3;
                    bVar = (in.swiggy.android.tejas.oldapi.models.cart.detip.b) aVarB.n(serialDescriptor, 7, in.swiggy.android.tejas.oldapi.models.cart.detip.b.a.INSTANCE, bVar);
                    i3 |= 128;
                    list2 = list2;
                    list3 = list3;
                    break;
                case 8:
                    list2 = list2;
                    list3 = list3;
                    eVar = (e) aVarB.n(serialDescriptor, 8, e.a.INSTANCE, eVar);
                    i3 |= 256;
                    list2 = list2;
                    list3 = list3;
                    break;
                case 9:
                    list2 = list2;
                    list3 = list3;
                    d3 = (Double) aVarB.n(serialDescriptor, 9, x.f88583a, d3);
                    i3 |= 512;
                    list2 = list2;
                    list3 = list3;
                    break;
                case 10:
                    list2 = list2;
                    list3 = list3;
                    d2 = (Double) aVarB.n(serialDescriptor, 10, x.f88583a, d2);
                    i3 |= 1024;
                    list2 = list2;
                    list3 = list3;
                    break;
                case 11:
                    list2 = list2;
                    list3 = list3;
                    str2 = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str2);
                    i3 |= Barcode.FORMAT_PDF417;
                    list2 = list2;
                    list3 = list3;
                    break;
                case 12:
                    list2 = list2;
                    list3 = list3;
                    str3 = (String) aVarB.n(serialDescriptor, 12, z1.f88597a, str3);
                    i3 |= 4096;
                    list2 = list2;
                    list3 = list3;
                    break;
                case 13:
                    list2 = list2;
                    list3 = list3;
                    num = (Integer) aVarB.n(serialDescriptor, 13, o0.f88561a, num);
                    i3 |= 8192;
                    list2 = list2;
                    list3 = list3;
                    break;
                case 14:
                    list2 = list2;
                    list3 = list3;
                    str4 = (String) aVarB.n(serialDescriptor, 14, z1.f88597a, str4);
                    i3 |= 16384;
                    list2 = list2;
                    list3 = list3;
                    break;
                case 15:
                    map = (Map) aVarB.n(serialDescriptor, 15, (kotlinx.serialization.b) lazyArr[15].getF87262a(), map);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    list2 = list2;
                    list3 = list3;
                    break;
                case 16:
                    bool = (Boolean) aVarB.n(serialDescriptor, 16, h.f88527a, bool);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    list2 = list2;
                    list3 = list3;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        String str7 = str2;
        List list5 = list3;
        aVarB.c(serialDescriptor);
        return new UpdateGiftingCartItem(i3, str5, str6, cVar, list4, list2, list5, arrayList, bVar, eVar, d3, d2, str7, str3, num, str4, map, bool);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0161  */
    /* JADX WARN: Code duplicated, block: B:77:0x0176  */
    /* JADX WARN: Code duplicated, block: B:78:0x0179  */
    /* JADX WARN: Code duplicated, block: B:84:0x018f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x0198  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x01c4  */
    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull UpdateGiftingCartItem value) {
        Double d2;
        String str;
        String str2;
        String str3;
        Boolean bool;
        encoder.getClass();
        value.getClass();
        Boolean bool2 = value.q;
        Map map = value.p;
        String str4 = value.o;
        Integer num = value.n;
        String str5 = value.f65350m;
        String str6 = value.f65349l;
        Double d3 = value.f65348k;
        Double d4 = value.f65347j;
        e eVar = value.f65346i;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = value.f65345h;
        ArrayList arrayList = value.f65344g;
        List list = value.f65343f;
        List list2 = value.f65342e;
        List list3 = value.f65341d;
        c cVar = value.f65340c;
        String str7 = value.b;
        String str8 = value.f65339a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        Lazy[] lazyArr = UpdateGiftingCartItem.r;
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str8, "")) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str8);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str7, "")) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str7);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(cVar, new c(0))) {
            bVarB.i(serialDescriptor, 2, c.a.INSTANCE, cVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list3, new ArrayList())) {
            bVarB.i(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), list3);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list2, new ArrayList())) {
            bVarB.i(serialDescriptor, 4, (kotlinx.serialization.h) lazyArr[4].getF87262a(), list2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, new ArrayList())) {
            bVarB.i(serialDescriptor, 5, (kotlinx.serialization.h) lazyArr[5].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(arrayList, new ArrayList())) {
            bVarB.i(serialDescriptor, 6, (kotlinx.serialization.h) lazyArr[6].getF87262a(), arrayList);
        }
        if (bVarB.o(serialDescriptor) || bVar != null) {
            bVarB.i(serialDescriptor, 7, in.swiggy.android.tejas.oldapi.models.cart.detip.b.a.INSTANCE, bVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(eVar, new e())) {
            bVarB.i(serialDescriptor, 8, e.a.INSTANCE, eVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(d4, dValueOf)) {
            bVarB.i(serialDescriptor, 9, x.f88583a, d4);
        }
        if (!bVarB.o(serialDescriptor)) {
            d2 = d3;
            if (!Intrinsics.e(d2, dValueOf)) {
            }
            if (bVarB.o(serialDescriptor)) {
                str = str6;
                if (!Intrinsics.e(str, "")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    str2 = str5;
                    if (!Intrinsics.e(str2, "")) {
                    }
                    if (bVarB.o(serialDescriptor) || num == null || num.intValue() != 0) {
                        bVarB.i(serialDescriptor, 13, o0.f88561a, num);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str3 = str4;
                        if (!Intrinsics.e(str3, "GIFTING")) {
                        }
                        if (bVarB.o(serialDescriptor) || map != null) {
                            bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bool = bool2;
                            if (!Intrinsics.e(bool, Boolean.FALSE)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        bool = bool2;
                        bVarB.i(serialDescriptor, 16, h.f88527a, bool);
                        bVarB.c(serialDescriptor);
                    }
                    str3 = str4;
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str3);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                    } else {
                        bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bool = bool2;
                        if (!Intrinsics.e(bool, Boolean.FALSE)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    bool = bool2;
                    bVarB.i(serialDescriptor, 16, h.f88527a, bool);
                    bVarB.c(serialDescriptor);
                }
                str2 = str5;
                bVarB.i(serialDescriptor, 12, z1.f88597a, str2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 13, o0.f88561a, num);
                } else {
                    bVarB.i(serialDescriptor, 13, o0.f88561a, num);
                }
                if (bVarB.o(serialDescriptor)) {
                    str3 = str4;
                    if (!Intrinsics.e(str3, "GIFTING")) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                    } else {
                        bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bool = bool2;
                        if (!Intrinsics.e(bool, Boolean.FALSE)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    bool = bool2;
                    bVarB.i(serialDescriptor, 16, h.f88527a, bool);
                    bVarB.c(serialDescriptor);
                }
                str3 = str4;
                bVarB.i(serialDescriptor, 14, z1.f88597a, str3);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                } else {
                    bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                }
                if (bVarB.o(serialDescriptor)) {
                    bool = bool2;
                    if (!Intrinsics.e(bool, Boolean.FALSE)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                bool = bool2;
                bVarB.i(serialDescriptor, 16, h.f88527a, bool);
                bVarB.c(serialDescriptor);
            }
            str = str6;
            bVarB.i(serialDescriptor, 11, z1.f88597a, str);
            if (bVarB.o(serialDescriptor)) {
                str2 = str5;
                if (!Intrinsics.e(str2, "")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 13, o0.f88561a, num);
                } else {
                    bVarB.i(serialDescriptor, 13, o0.f88561a, num);
                }
                if (bVarB.o(serialDescriptor)) {
                    str3 = str4;
                    if (!Intrinsics.e(str3, "GIFTING")) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                    } else {
                        bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bool = bool2;
                        if (!Intrinsics.e(bool, Boolean.FALSE)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    bool = bool2;
                    bVarB.i(serialDescriptor, 16, h.f88527a, bool);
                    bVarB.c(serialDescriptor);
                }
                str3 = str4;
                bVarB.i(serialDescriptor, 14, z1.f88597a, str3);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                } else {
                    bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                }
                if (bVarB.o(serialDescriptor)) {
                    bool = bool2;
                    if (!Intrinsics.e(bool, Boolean.FALSE)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                bool = bool2;
                bVarB.i(serialDescriptor, 16, h.f88527a, bool);
                bVarB.c(serialDescriptor);
            }
            str2 = str5;
            bVarB.i(serialDescriptor, 12, z1.f88597a, str2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 13, o0.f88561a, num);
            } else {
                bVarB.i(serialDescriptor, 13, o0.f88561a, num);
            }
            if (bVarB.o(serialDescriptor)) {
                str3 = str4;
                if (!Intrinsics.e(str3, "GIFTING")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                } else {
                    bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                }
                if (bVarB.o(serialDescriptor)) {
                    bool = bool2;
                    if (!Intrinsics.e(bool, Boolean.FALSE)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                bool = bool2;
                bVarB.i(serialDescriptor, 16, h.f88527a, bool);
                bVarB.c(serialDescriptor);
            }
            str3 = str4;
            bVarB.i(serialDescriptor, 14, z1.f88597a, str3);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
            } else {
                bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
            }
            if (bVarB.o(serialDescriptor)) {
                bool = bool2;
                if (!Intrinsics.e(bool, Boolean.FALSE)) {
                }
                bVarB.c(serialDescriptor);
            }
            bool = bool2;
            bVarB.i(serialDescriptor, 16, h.f88527a, bool);
            bVarB.c(serialDescriptor);
        }
        d2 = d3;
        bVarB.i(serialDescriptor, 10, x.f88583a, d2);
        if (bVarB.o(serialDescriptor)) {
            str = str6;
            if (!Intrinsics.e(str, "")) {
            }
            if (bVarB.o(serialDescriptor)) {
                str2 = str5;
                if (!Intrinsics.e(str2, "")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 13, o0.f88561a, num);
                } else {
                    bVarB.i(serialDescriptor, 13, o0.f88561a, num);
                }
                if (bVarB.o(serialDescriptor)) {
                    str3 = str4;
                    if (!Intrinsics.e(str3, "GIFTING")) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                    } else {
                        bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bool = bool2;
                        if (!Intrinsics.e(bool, Boolean.FALSE)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    bool = bool2;
                    bVarB.i(serialDescriptor, 16, h.f88527a, bool);
                    bVarB.c(serialDescriptor);
                }
                str3 = str4;
                bVarB.i(serialDescriptor, 14, z1.f88597a, str3);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                } else {
                    bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                }
                if (bVarB.o(serialDescriptor)) {
                    bool = bool2;
                    if (!Intrinsics.e(bool, Boolean.FALSE)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                bool = bool2;
                bVarB.i(serialDescriptor, 16, h.f88527a, bool);
                bVarB.c(serialDescriptor);
            }
            str2 = str5;
            bVarB.i(serialDescriptor, 12, z1.f88597a, str2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 13, o0.f88561a, num);
            } else {
                bVarB.i(serialDescriptor, 13, o0.f88561a, num);
            }
            if (bVarB.o(serialDescriptor)) {
                str3 = str4;
                if (!Intrinsics.e(str3, "GIFTING")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                } else {
                    bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                }
                if (bVarB.o(serialDescriptor)) {
                    bool = bool2;
                    if (!Intrinsics.e(bool, Boolean.FALSE)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                bool = bool2;
                bVarB.i(serialDescriptor, 16, h.f88527a, bool);
                bVarB.c(serialDescriptor);
            }
            str3 = str4;
            bVarB.i(serialDescriptor, 14, z1.f88597a, str3);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
            } else {
                bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
            }
            if (bVarB.o(serialDescriptor)) {
                bool = bool2;
                if (!Intrinsics.e(bool, Boolean.FALSE)) {
                }
                bVarB.c(serialDescriptor);
            }
            bool = bool2;
            bVarB.i(serialDescriptor, 16, h.f88527a, bool);
            bVarB.c(serialDescriptor);
        }
        str = str6;
        bVarB.i(serialDescriptor, 11, z1.f88597a, str);
        if (bVarB.o(serialDescriptor)) {
            str2 = str5;
            if (!Intrinsics.e(str2, "")) {
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 13, o0.f88561a, num);
            } else {
                bVarB.i(serialDescriptor, 13, o0.f88561a, num);
            }
            if (bVarB.o(serialDescriptor)) {
                str3 = str4;
                if (!Intrinsics.e(str3, "GIFTING")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                } else {
                    bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
                }
                if (bVarB.o(serialDescriptor)) {
                    bool = bool2;
                    if (!Intrinsics.e(bool, Boolean.FALSE)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                bool = bool2;
                bVarB.i(serialDescriptor, 16, h.f88527a, bool);
                bVarB.c(serialDescriptor);
            }
            str3 = str4;
            bVarB.i(serialDescriptor, 14, z1.f88597a, str3);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
            } else {
                bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
            }
            if (bVarB.o(serialDescriptor)) {
                bool = bool2;
                if (!Intrinsics.e(bool, Boolean.FALSE)) {
                }
                bVarB.c(serialDescriptor);
            }
            bool = bool2;
            bVarB.i(serialDescriptor, 16, h.f88527a, bool);
            bVarB.c(serialDescriptor);
        }
        str2 = str5;
        bVarB.i(serialDescriptor, 12, z1.f88597a, str2);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 13, o0.f88561a, num);
        } else {
            bVarB.i(serialDescriptor, 13, o0.f88561a, num);
        }
        if (bVarB.o(serialDescriptor)) {
            str3 = str4;
            if (!Intrinsics.e(str3, "GIFTING")) {
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
            } else {
                bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
            }
            if (bVarB.o(serialDescriptor)) {
                bool = bool2;
                if (!Intrinsics.e(bool, Boolean.FALSE)) {
                }
                bVarB.c(serialDescriptor);
            }
            bool = bool2;
            bVarB.i(serialDescriptor, 16, h.f88527a, bool);
            bVarB.c(serialDescriptor);
        }
        str3 = str4;
        bVarB.i(serialDescriptor, 14, z1.f88597a, str3);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
        } else {
            bVarB.i(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), map);
        }
        if (bVarB.o(serialDescriptor)) {
            bool = bool2;
            if (!Intrinsics.e(bool, Boolean.FALSE)) {
            }
            bVarB.c(serialDescriptor);
        }
        bool = bool2;
        bVarB.i(serialDescriptor, 16, h.f88527a, bool);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
