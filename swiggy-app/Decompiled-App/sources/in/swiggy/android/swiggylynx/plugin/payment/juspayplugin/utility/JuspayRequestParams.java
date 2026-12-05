package in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayRequestParams;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class JuspayRequestParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] E;
    public final Integer A;
    public final List B;
    public final String C;
    public final JuspayMetaData D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65516a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f65520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f65521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f65522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f65523i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f65524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f65525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f65526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f65527m;
    public final Boolean n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final Boolean x;
    public final List y;
    public final String z;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayRequestParams$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayRequestParams;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return JuspayRequestParams$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        E = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a(26)), null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a(27)), null, null};
    }

    public /* synthetic */ JuspayRequestParams(int i2, String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, String str7, String str8, String str9, String str10, String str11, Boolean bool3, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, Boolean bool4, List list, String str21, Integer num, List list2, String str22, JuspayMetaData juspayMetaData) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, JuspayRequestParams$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65516a = str;
        this.b = str2;
        this.f65517c = str3;
        if ((i2 & 8) == 0) {
            this.f65518d = null;
        } else {
            this.f65518d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f65519e = null;
        } else {
            this.f65519e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f65520f = null;
        } else {
            this.f65520f = bool;
        }
        if ((i2 & 64) == 0) {
            this.f65521g = null;
        } else {
            this.f65521g = bool2;
        }
        if ((i2 & 128) == 0) {
            this.f65522h = null;
        } else {
            this.f65522h = str6;
        }
        if ((i2 & 256) == 0) {
            this.f65523i = null;
        } else {
            this.f65523i = str7;
        }
        if ((i2 & 512) == 0) {
            this.f65524j = null;
        } else {
            this.f65524j = str8;
        }
        if ((i2 & 1024) == 0) {
            this.f65525k = null;
        } else {
            this.f65525k = str9;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f65526l = null;
        } else {
            this.f65526l = str10;
        }
        if ((i2 & 4096) == 0) {
            this.f65527m = null;
        } else {
            this.f65527m = str11;
        }
        if ((i2 & 8192) == 0) {
            this.n = null;
        } else {
            this.n = bool3;
        }
        if ((i2 & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str12;
        }
        if ((32768 & i2) == 0) {
            this.p = null;
        } else {
            this.p = str13;
        }
        if ((65536 & i2) == 0) {
            this.q = null;
        } else {
            this.q = str14;
        }
        if ((131072 & i2) == 0) {
            this.r = null;
        } else {
            this.r = str15;
        }
        if ((262144 & i2) == 0) {
            this.s = null;
        } else {
            this.s = str16;
        }
        if ((524288 & i2) == 0) {
            this.t = null;
        } else {
            this.t = str17;
        }
        if ((1048576 & i2) == 0) {
            this.u = null;
        } else {
            this.u = str18;
        }
        this.v = (2097152 & i2) == 0 ? "" : str19;
        if ((4194304 & i2) == 0) {
            this.w = null;
        } else {
            this.w = str20;
        }
        if ((8388608 & i2) == 0) {
            this.x = null;
        } else {
            this.x = bool4;
        }
        if ((16777216 & i2) == 0) {
            this.y = null;
        } else {
            this.y = list;
        }
        if ((33554432 & i2) == 0) {
            this.z = null;
        } else {
            this.z = str21;
        }
        if ((67108864 & i2) == 0) {
            this.A = null;
        } else {
            this.A = num;
        }
        if ((134217728 & i2) == 0) {
            this.B = null;
        } else {
            this.B = list2;
        }
        if ((268435456 & i2) == 0) {
            this.C = null;
        } else {
            this.C = str22;
        }
        if ((i2 & 536870912) == 0) {
            this.D = null;
        } else {
            this.D = juspayMetaData;
        }
    }
}
