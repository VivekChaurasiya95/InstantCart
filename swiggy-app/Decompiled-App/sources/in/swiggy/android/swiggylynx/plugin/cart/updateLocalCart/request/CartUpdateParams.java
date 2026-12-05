package in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request;

import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.a;
import in.swiggy.android.tejas.feature.irctc.b;
import in.swiggy.android.tejas.oldapi.models.cart.c;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.x;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/CartUpdateParams;", "", "", "h", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "setOriginalCartId", "(Ljava/lang/Long;)V", "originalCartId", "", "m", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "setBatchOptIn", "(Ljava/lang/Boolean;)V", "batchOptIn", "Lkotlinx/serialization/json/l;", "y", "Lkotlinx/serialization/json/l;", "a", "()Lkotlinx/serialization/json/l;", "setAddressSortingWeight", "(Lkotlinx/serialization/json/l;)V", "addressSortingWeight", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class CartUpdateParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] P;
    public final String A;
    public final Boolean B;
    public final Boolean C;
    public final b D;
    public c E;
    public Boolean F;
    public final String G;
    public final String H;
    public final String I;
    public final Map J;
    public final Map K;
    public l L;
    public final String M;
    public final String N;
    public final l O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65106a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f65108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f65109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f65110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f65111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("originalCartId")
    private Long originalCartId;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f65113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f65114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Long f65115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f65116l;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName("batch_opt_in")
    private Boolean batchOptIn;
    public final String n;
    public final String o;
    public l p;
    public final String q;
    public final List r;
    public final List s;
    public Boolean t;
    public String u;
    public final Integer v;
    public l w;
    public final String x;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @SerializedName("address_sort")
    private l addressSortingWeight;
    public List z;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/CartUpdateParams$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/CartUpdateParams;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return CartUpdateParams$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        P = new Lazy[]{null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(7)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(8)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(9)), null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(10)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(11)), null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(12)), null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(13)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(14)), null, null, null, null};
    }

    public /* synthetic */ CartUpdateParams(int i2, int i3, String str, String str2, String str3, String str4, int i4, Long l2, Long l3, Long l4, List list, List list2, Long l5, List list3, Boolean bool, String str5, String str6, l lVar, String str7, List list4, List list5, Boolean bool2, String str8, Integer num, l lVar2, String str9, l lVar3, List list6, String str10, Boolean bool3, Boolean bool4, b bVar, c cVar, Boolean bool5, String str11, String str12, String str13, Map map, Map map2, l lVar4, String str14, String str15, l lVar5) {
        if ((i2 & 1) == 0) {
            this.f65106a = "";
        } else {
            this.f65106a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f65107c = "";
        } else {
            this.f65107c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f65108d = "";
        } else {
            this.f65108d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f65109e = 0;
        } else {
            this.f65109e = i4;
        }
        if ((i2 & 32) == 0) {
            this.f65110f = 0L;
        } else {
            this.f65110f = l2;
        }
        if ((i2 & 64) == 0) {
            this.f65111g = null;
        } else {
            this.f65111g = l3;
        }
        if ((i2 & 128) == 0) {
            this.originalCartId = 0L;
        } else {
            this.originalCartId = l4;
        }
        if ((i2 & 256) == 0) {
            this.f65113i = null;
        } else {
            this.f65113i = list;
        }
        if ((i2 & 512) == 0) {
            this.f65114j = null;
        } else {
            this.f65114j = list2;
        }
        if ((i2 & 1024) == 0) {
            this.f65115k = null;
        } else {
            this.f65115k = l5;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f65116l = null;
        } else {
            this.f65116l = list3;
        }
        this.batchOptIn = (i2 & 4096) == 0 ? Boolean.FALSE : bool;
        if ((i2 & 8192) == 0) {
            this.n = "";
        } else {
            this.n = str5;
        }
        if ((i2 & 16384) == 0) {
            this.o = "";
        } else {
            this.o = str6;
        }
        if ((32768 & i2) == 0) {
            this.p = null;
        } else {
            this.p = lVar;
        }
        if ((65536 & i2) == 0) {
            this.q = "";
        } else {
            this.q = str7;
        }
        if ((131072 & i2) == 0) {
            this.r = null;
        } else {
            this.r = list4;
        }
        if ((262144 & i2) == 0) {
            this.s = null;
        } else {
            this.s = list5;
        }
        this.t = (524288 & i2) == 0 ? Boolean.FALSE : bool2;
        if ((1048576 & i2) == 0) {
            this.u = "";
        } else {
            this.u = str8;
        }
        this.v = (2097152 & i2) == 0 ? 0 : num;
        if ((4194304 & i2) == 0) {
            this.w = null;
        } else {
            this.w = lVar2;
        }
        if ((8388608 & i2) == 0) {
            this.x = "";
        } else {
            this.x = str9;
        }
        if ((16777216 & i2) == 0) {
            this.addressSortingWeight = null;
        } else {
            this.addressSortingWeight = lVar3;
        }
        if ((33554432 & i2) == 0) {
            this.z = null;
        } else {
            this.z = list6;
        }
        if ((67108864 & i2) == 0) {
            this.A = "";
        } else {
            this.A = str10;
        }
        this.B = (134217728 & i2) == 0 ? Boolean.FALSE : bool3;
        this.C = (268435456 & i2) == 0 ? Boolean.FALSE : bool4;
        if ((536870912 & i2) == 0) {
            this.D = null;
        } else {
            this.D = bVar;
        }
        if ((1073741824 & i2) == 0) {
            this.E = null;
        } else {
            this.E = cVar;
        }
        this.F = (i2 & Integer.MIN_VALUE) == 0 ? Boolean.FALSE : bool5;
        if ((i3 & 1) == 0) {
            this.G = null;
        } else {
            this.G = str11;
        }
        if ((i3 & 2) == 0) {
            this.H = null;
        } else {
            this.H = str12;
        }
        if ((i3 & 4) == 0) {
            this.I = null;
        } else {
            this.I = str13;
        }
        if ((i3 & 8) == 0) {
            this.J = null;
        } else {
            this.J = map;
        }
        if ((i3 & 16) == 0) {
            this.K = null;
        } else {
            this.K = map2;
        }
        if ((i3 & 32) == 0) {
            this.L = null;
        } else {
            this.L = lVar4;
        }
        if ((i3 & 64) == 0) {
            this.M = null;
        } else {
            this.M = str14;
        }
        if ((i3 & 128) == 0) {
            this.N = null;
        } else {
            this.N = str15;
        }
        if ((i3 & 256) == 0) {
            this.O = null;
        } else {
            this.O = lVar5;
        }
    }

    public static final /* synthetic */ void e(CartUpdateParams cartUpdateParams, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        Integer num;
        Long l2;
        Long l3;
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.f65106a, "")) {
            bVar.i(serialDescriptor, 0, z1.f88597a, cartUpdateParams.f65106a);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.b, "")) {
            bVar.i(serialDescriptor, 1, z1.f88597a, cartUpdateParams.b);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.f65107c, "")) {
            bVar.i(serialDescriptor, 2, z1.f88597a, cartUpdateParams.f65107c);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.f65108d, "")) {
            bVar.i(serialDescriptor, 3, z1.f88597a, cartUpdateParams.f65108d);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.f65109e != 0) {
            bVar.u(4, cartUpdateParams.f65109e, serialDescriptor);
        }
        if (bVar.o(serialDescriptor) || (l3 = cartUpdateParams.f65110f) == null || l3.longValue() != 0) {
            bVar.i(serialDescriptor, 5, v0.f88578a, cartUpdateParams.f65110f);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.f65111g != null) {
            bVar.i(serialDescriptor, 6, v0.f88578a, cartUpdateParams.f65111g);
        }
        if (bVar.o(serialDescriptor) || (l2 = cartUpdateParams.originalCartId) == null || l2.longValue() != 0) {
            bVar.i(serialDescriptor, 7, v0.f88578a, cartUpdateParams.originalCartId);
        }
        boolean zO = bVar.o(serialDescriptor);
        Lazy[] lazyArr = P;
        if (zO || cartUpdateParams.f65113i != null) {
            bVar.i(serialDescriptor, 8, (h) lazyArr[8].getF87262a(), cartUpdateParams.f65113i);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.f65114j != null) {
            bVar.i(serialDescriptor, 9, (h) lazyArr[9].getF87262a(), cartUpdateParams.f65114j);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.f65115k != null) {
            bVar.i(serialDescriptor, 10, v0.f88578a, cartUpdateParams.f65115k);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.f65116l != null) {
            bVar.i(serialDescriptor, 11, (h) lazyArr[11].getF87262a(), cartUpdateParams.f65116l);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.batchOptIn, Boolean.FALSE)) {
            bVar.i(serialDescriptor, 12, kotlinx.serialization.internal.h.f88527a, cartUpdateParams.batchOptIn);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.n, "")) {
            bVar.i(serialDescriptor, 13, z1.f88597a, cartUpdateParams.n);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.o, "")) {
            bVar.i(serialDescriptor, 14, z1.f88597a, cartUpdateParams.o);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.p != null) {
            bVar.i(serialDescriptor, 15, n.f88699a, cartUpdateParams.p);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.q, "")) {
            bVar.i(serialDescriptor, 16, z1.f88597a, cartUpdateParams.q);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.r != null) {
            bVar.i(serialDescriptor, 17, (h) lazyArr[17].getF87262a(), cartUpdateParams.r);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.s != null) {
            bVar.i(serialDescriptor, 18, (h) lazyArr[18].getF87262a(), cartUpdateParams.s);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.t, Boolean.FALSE)) {
            bVar.i(serialDescriptor, 19, kotlinx.serialization.internal.h.f88527a, cartUpdateParams.t);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.u, "")) {
            bVar.i(serialDescriptor, 20, z1.f88597a, cartUpdateParams.u);
        }
        if (bVar.o(serialDescriptor) || (num = cartUpdateParams.v) == null || num.intValue() != 0) {
            bVar.i(serialDescriptor, 21, o0.f88561a, cartUpdateParams.v);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.w != null) {
            bVar.i(serialDescriptor, 22, n.f88699a, cartUpdateParams.w);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.x, "")) {
            bVar.i(serialDescriptor, 23, z1.f88597a, cartUpdateParams.x);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.addressSortingWeight != null) {
            bVar.i(serialDescriptor, 24, n.f88699a, cartUpdateParams.addressSortingWeight);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.z != null) {
            bVar.i(serialDescriptor, 25, (h) lazyArr[25].getF87262a(), cartUpdateParams.z);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.A, "")) {
            bVar.i(serialDescriptor, 26, z1.f88597a, cartUpdateParams.A);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.B, Boolean.FALSE)) {
            bVar.i(serialDescriptor, 27, kotlinx.serialization.internal.h.f88527a, cartUpdateParams.B);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.C, Boolean.FALSE)) {
            bVar.i(serialDescriptor, 28, kotlinx.serialization.internal.h.f88527a, cartUpdateParams.C);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.D != null) {
            bVar.i(serialDescriptor, 29, b.a.INSTANCE, cartUpdateParams.D);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.E != null) {
            bVar.i(serialDescriptor, 30, c.a.INSTANCE, cartUpdateParams.E);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cartUpdateParams.F, Boolean.FALSE)) {
            bVar.i(serialDescriptor, 31, kotlinx.serialization.internal.h.f88527a, cartUpdateParams.F);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.G != null) {
            bVar.i(serialDescriptor, 32, z1.f88597a, cartUpdateParams.G);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.H != null) {
            bVar.i(serialDescriptor, 33, z1.f88597a, cartUpdateParams.H);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.I != null) {
            bVar.i(serialDescriptor, 34, z1.f88597a, cartUpdateParams.I);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.J != null) {
            bVar.i(serialDescriptor, 35, (h) lazyArr[35].getF87262a(), cartUpdateParams.J);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.K != null) {
            bVar.i(serialDescriptor, 36, (h) lazyArr[36].getF87262a(), cartUpdateParams.K);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.L != null) {
            bVar.i(serialDescriptor, 37, n.f88699a, cartUpdateParams.L);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.M != null) {
            bVar.i(serialDescriptor, 38, z1.f88597a, cartUpdateParams.M);
        }
        if (bVar.o(serialDescriptor) || cartUpdateParams.N != null) {
            bVar.i(serialDescriptor, 39, z1.f88597a, cartUpdateParams.N);
        }
        if (!bVar.o(serialDescriptor) && cartUpdateParams.O == null) {
            return;
        }
        bVar.i(serialDescriptor, 40, n.f88699a, cartUpdateParams.O);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final l getAddressSortingWeight() {
        return this.addressSortingWeight;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getBatchOptIn() {
        return this.batchOptIn;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getOriginalCartId() {
        return this.originalCartId;
    }

    public final Long d() {
        Object next;
        Iterator it = x.v(new Long[]{this.f65110f, this.f65111g}).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((Number) next).longValue() != 0) {
                return (Long) next;
            }
        }
        next = null;
        return (Long) next;
    }

    public CartUpdateParams() {
        Boolean bool = Boolean.FALSE;
        this.f65106a = "";
        this.b = "";
        this.f65107c = "";
        this.f65108d = "";
        this.f65109e = 0;
        this.f65110f = 0L;
        this.f65111g = null;
        this.originalCartId = 0L;
        this.f65113i = null;
        this.f65114j = null;
        this.f65115k = null;
        this.f65116l = null;
        this.batchOptIn = bool;
        this.n = "";
        this.o = "";
        this.p = null;
        this.q = "";
        this.r = null;
        this.s = null;
        this.t = bool;
        this.u = "";
        this.v = 0;
        this.w = null;
        this.x = "";
        this.addressSortingWeight = null;
        this.z = null;
        this.A = "";
        this.B = bool;
        this.C = bool;
        this.D = null;
        this.E = null;
        this.F = bool;
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = null;
        this.L = null;
        this.M = null;
        this.N = null;
        this.O = null;
    }
}
