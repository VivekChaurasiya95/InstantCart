package in.swiggy.android.swiggylynx.plugin.cart.getcart.response;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.searchresults.aisearchloader.b;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemCartCategoryType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variants;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/CartItem;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/ItemCartCategoryType;", "v", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/ItemCartCategoryType;", "b", "()Lin/swiggy/android/tejas/commons/oldapi/models/menu/ItemCartCategoryType;", "setCartCategoryType", "(Lin/swiggy/android/tejas/commons/oldapi/models/menu/ItemCartCategoryType;)V", "cartCategoryType", "", "w", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setItemNudgeType", "(Ljava/lang/String;)V", "itemNudgeType", "", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "I", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()I", "setMMaxFreeAddons", "(I)V", "mMaxFreeAddons", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class CartItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f65049a;
    public final Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f65050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f65051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f65054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f65055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final double f65056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final double f65057j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final double f65058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f65059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f65060m;
    public final l n;
    public final boolean o;
    public final double p;
    public final String q;
    public final String r;
    public final List s;
    public final String t;
    public final String u;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @SerializedName("item_cart_category_type")
    private ItemCartCategoryType cartCategoryType;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @SerializedName("itemNudgeType")
    private String itemNudgeType;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @SerializedName("maxFreeAddons")
    private int mMaxFreeAddons;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/CartItem$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/CartItem;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return CartItem$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        y = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new b(28)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new b(29)), null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(0)), null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(1)), null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(2)), null, null};
    }

    public CartItem(int i2, Integer num, Long l2, List list, List list2, String str, String str2, Integer num2, double d2, double d3, double d4, double d5, List list3, l lVar, l lVar2, boolean z, double d6, String str3, String str4, List list4, String str5, String str6, ItemCartCategoryType itemCartCategoryType, String str7, int i3) {
        if ((i2 & 1) == 0) {
            this.f65049a = null;
        } else {
            this.f65049a = num;
        }
        if ((i2 & 2) == 0) {
            this.b = 0L;
        } else {
            this.b = l2;
        }
        if ((i2 & 4) == 0) {
            this.f65050c = null;
        } else {
            this.f65050c = list;
        }
        if ((i2 & 8) == 0) {
            this.f65051d = null;
        } else {
            this.f65051d = list2;
        }
        if ((i2 & 16) == 0) {
            this.f65052e = null;
        } else {
            this.f65052e = str;
        }
        if ((i2 & 32) == 0) {
            this.f65053f = null;
        } else {
            this.f65053f = str2;
        }
        if ((i2 & 64) == 0) {
            this.f65054g = 0;
        } else {
            this.f65054g = num2;
        }
        int i4 = i2 & 128;
        double d7 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (i4 == 0) {
            this.f65055h = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.f65055h = d2;
        }
        if ((i2 & 256) == 0) {
            this.f65056i = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.f65056i = d3;
        }
        if ((i2 & 512) == 0) {
            this.f65057j = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.f65057j = d4;
        }
        if ((i2 & 1024) == 0) {
            this.f65058k = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.f65058k = d5;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f65059l = null;
        } else {
            this.f65059l = list3;
        }
        if ((i2 & 4096) == 0) {
            this.f65060m = null;
        } else {
            this.f65060m = lVar;
        }
        if ((i2 & 8192) == 0) {
            this.n = null;
        } else {
            this.n = lVar2;
        }
        if ((i2 & 16384) == 0) {
            this.o = false;
        } else {
            this.o = z;
        }
        this.p = (32768 & i2) != 0 ? d6 : d7;
        if ((65536 & i2) == 0) {
            this.q = null;
        } else {
            this.q = str3;
        }
        if ((131072 & i2) == 0) {
            this.r = null;
        } else {
            this.r = str4;
        }
        this.s = (262144 & i2) == 0 ? EmptyList.f87280a : list4;
        if ((524288 & i2) == 0) {
            this.t = null;
        } else {
            this.t = str5;
        }
        if ((1048576 & i2) == 0) {
            this.u = null;
        } else {
            this.u = str6;
        }
        if ((2097152 & i2) == 0) {
            this.cartCategoryType = null;
        } else {
            this.cartCategoryType = itemCartCategoryType;
        }
        if ((4194304 & i2) == 0) {
            this.itemNudgeType = null;
        } else {
            this.itemNudgeType = str7;
        }
        if ((i2 & 8388608) == 0) {
            this.mMaxFreeAddons = 0;
        } else {
            this.mMaxFreeAddons = i3;
        }
    }

    public static void f(List list, Addon addon, String str) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AddonGroup addonGroup = (AddonGroup) it.next();
                if (Intrinsics.e(addonGroup.mId, str)) {
                    List<Addon> list2 = addonGroup.mChoices;
                    list2.getClass();
                    for (Addon addon2 : list2) {
                        if (Intrinsics.e(addon2.mId, addon.mId)) {
                            addon.mIsVeg = addon2.mIsVeg;
                        }
                    }
                }
            }
        }
    }

    public static final void g(CartItem cartItem, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        Integer num;
        Long l2;
        if (bVar.o(serialDescriptor) || cartItem.f65049a != null) {
            bVar.i(serialDescriptor, 0, o0.f88561a, cartItem.f65049a);
        }
        if (bVar.o(serialDescriptor) || (l2 = cartItem.b) == null || l2.longValue() != 0) {
            bVar.i(serialDescriptor, 1, v0.f88578a, cartItem.b);
        }
        boolean zO = bVar.o(serialDescriptor);
        Lazy[] lazyArr = y;
        if (zO || cartItem.f65050c != null) {
            bVar.i(serialDescriptor, 2, (h) lazyArr[2].getF87262a(), cartItem.f65050c);
        }
        if (bVar.o(serialDescriptor) || cartItem.f65051d != null) {
            bVar.i(serialDescriptor, 3, (h) lazyArr[3].getF87262a(), cartItem.f65051d);
        }
        if (bVar.o(serialDescriptor) || cartItem.f65052e != null) {
            bVar.i(serialDescriptor, 4, z1.f88597a, cartItem.f65052e);
        }
        if (bVar.o(serialDescriptor) || cartItem.f65053f != null) {
            bVar.i(serialDescriptor, 5, z1.f88597a, cartItem.f65053f);
        }
        if (bVar.o(serialDescriptor) || (num = cartItem.f65054g) == null || num.intValue() != 0) {
            bVar.i(serialDescriptor, 6, o0.f88561a, cartItem.f65054g);
        }
        if (bVar.o(serialDescriptor) || Double.compare(cartItem.f65055h, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            bVar.E(serialDescriptor, 7, cartItem.f65055h);
        }
        if (bVar.o(serialDescriptor) || Double.compare(cartItem.f65056i, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            bVar.E(serialDescriptor, 8, cartItem.f65056i);
        }
        if (bVar.o(serialDescriptor) || Double.compare(cartItem.f65057j, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            bVar.E(serialDescriptor, 9, cartItem.f65057j);
        }
        if (bVar.o(serialDescriptor) || Double.compare(cartItem.f65058k, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            bVar.E(serialDescriptor, 10, cartItem.f65058k);
        }
        if (bVar.o(serialDescriptor) || cartItem.f65059l != null) {
            bVar.i(serialDescriptor, 11, (h) lazyArr[11].getF87262a(), cartItem.f65059l);
        }
        if (bVar.o(serialDescriptor) || cartItem.f65060m != null) {
            bVar.i(serialDescriptor, 12, n.f88699a, cartItem.f65060m);
        }
        if (bVar.o(serialDescriptor) || cartItem.n != null) {
            bVar.i(serialDescriptor, 13, n.f88699a, cartItem.n);
        }
        if (bVar.o(serialDescriptor) || cartItem.o) {
            bVar.y(serialDescriptor, 14, cartItem.o);
        }
        if (bVar.o(serialDescriptor) || Double.compare(cartItem.p, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            bVar.E(serialDescriptor, 15, cartItem.p);
        }
        if (bVar.o(serialDescriptor) || cartItem.q != null) {
            bVar.i(serialDescriptor, 16, z1.f88597a, cartItem.q);
        }
        if (bVar.o(serialDescriptor) || cartItem.r != null) {
            bVar.i(serialDescriptor, 17, z1.f88597a, cartItem.r);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartItem.s, EmptyList.f87280a)) {
            bVar.C(serialDescriptor, 18, (h) lazyArr[18].getF87262a(), cartItem.s);
        }
        if (bVar.o(serialDescriptor) || cartItem.t != null) {
            bVar.i(serialDescriptor, 19, z1.f88597a, cartItem.t);
        }
        if (bVar.o(serialDescriptor) || cartItem.u != null) {
            bVar.i(serialDescriptor, 20, z1.f88597a, cartItem.u);
        }
        if (bVar.o(serialDescriptor) || cartItem.cartCategoryType != null) {
            bVar.i(serialDescriptor, 21, (h) lazyArr[21].getF87262a(), cartItem.cartCategoryType);
        }
        if (bVar.o(serialDescriptor) || cartItem.itemNudgeType != null) {
            bVar.i(serialDescriptor, 22, z1.f88597a, cartItem.itemNudgeType);
        }
        if (!bVar.o(serialDescriptor) && cartItem.mMaxFreeAddons == 0) {
            return;
        }
        bVar.u(23, cartItem.mMaxFreeAddons, serialDescriptor);
    }

    public final HashMap a(List list) {
        HashMap map = new HashMap();
        List<CartAddon> list2 = this.f65051d;
        if (list2 != null) {
            for (CartAddon cartAddon : list2) {
                String mGroupId = cartAddon.getMGroupId();
                if (map.containsKey(mGroupId)) {
                    List list3 = (List) map.get(mGroupId);
                    Addon addonA = cartAddon.a();
                    f(list, addonA, mGroupId);
                    if (list3 != null) {
                        list3.add(addonA);
                    }
                    map.put(mGroupId, list3);
                } else {
                    ArrayList arrayList = new ArrayList();
                    Addon addonA2 = cartAddon.a();
                    f(list, addonA2, mGroupId);
                    arrayList.add(addonA2);
                    map.put(mGroupId, arrayList);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ItemCartCategoryType getCartCategoryType() {
        return this.cartCategoryType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getItemNudgeType() {
        return this.itemNudgeType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getMMaxFreeAddons() {
        return this.mMaxFreeAddons;
    }

    public final LinkedHashMap e(Variants variants, VariantsV2 variantsV2) {
        List<Variation> list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<GroupVariation2> list2 = this.f65050c;
        if (list2 != null) {
            for (GroupVariation2 groupVariation2 : list2) {
                Long mGroupId = groupVariation2.getMGroupId();
                if (!linkedHashMap.containsKey(String.valueOf(mGroupId))) {
                    Variation variationB = groupVariation2.b();
                    String strValueOf = String.valueOf(mGroupId);
                    List<VariantGroup> list3 = null;
                    List<VariantGroup> list4 = variants != null ? variants.mVariantGroups : null;
                    if (list4 == null || list4.isEmpty()) {
                        if (variantsV2 != null) {
                            list3 = variantsV2.mVariantGroups;
                        }
                    } else if (variants != null) {
                        list3 = variants.mVariantGroups;
                    }
                    if (list3 != null) {
                        for (VariantGroup variantGroup : list3) {
                            if (Intrinsics.e(variantGroup.mId, strValueOf) && (list = variantGroup.mVariations) != null) {
                                for (Variation variation : list) {
                                    if (Intrinsics.e(variation.mId, variationB.mId)) {
                                        variationB.j(variation.getMIsVeg());
                                    }
                                }
                            }
                        }
                    }
                    linkedHashMap.put(String.valueOf(mGroupId), variationB);
                }
            }
        }
        return linkedHashMap;
    }

    public CartItem() {
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.f65049a = null;
        this.b = 0L;
        this.f65050c = null;
        this.f65051d = null;
        this.f65052e = null;
        this.f65053f = null;
        this.f65054g = 0;
        this.f65055h = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f65056i = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f65057j = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f65058k = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f65059l = null;
        this.f65060m = null;
        this.n = null;
        this.o = false;
        this.p = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.q = null;
        this.r = null;
        this.s = emptyList;
        this.t = null;
        this.u = null;
        this.cartCategoryType = null;
        this.itemNudgeType = null;
        this.mMaxFreeAddons = 0;
    }
}
