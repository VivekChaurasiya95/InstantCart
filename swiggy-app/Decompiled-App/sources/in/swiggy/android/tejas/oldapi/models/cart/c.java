package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\n\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001aR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010\u0004\u0012\u0004\b\u000e\u0010\n\u001a\u0004\b\f\u0010\u0006\"\u0004\b\r\u0010\bR0\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0016\u0010\n\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R6\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001e\u0010\n\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/c;", "", "", "cartInitializationSource", "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "getCartInitializationSource$annotations", "()V", "cartCategoryType", "c", "g", "getCartCategoryType$annotations", "", "requestContexts", "Ljava/util/List;", "e", "()Ljava/util/List;", "i", "(Ljava/util/List;)V", "getRequestContexts$annotations", "", "additionalContext", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "f", "(Ljava/util/Map;)V", "getAdditionalContext$annotations", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class c {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("additional_context")
    private Map<String, String> additionalContext;

    @SerializedName("cart_category_type")
    private String cartCategoryType;

    @SerializedName("cart_initialization_source")
    private String cartInitializationSource;

    @SerializedName("request_contexts")
    private List<String> requestContexts;

    public static final /* synthetic */ class a implements kotlinx.serialization.internal.f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.oldapi.models.cart.CartContext", aVar, 4);
            l1Var.k("cart_initialization_source", true);
            l1Var.k("cart_category_type", true);
            l1Var.k("request_contexts", true);
            l1Var.k("additional_context", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            Lazy[] lazyArr = c.$childSerializers;
            z1 z1Var = z1.f88597a;
            return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x((KSerializer) lazyArr[2].getF87262a()), com.facebook.appevents.j.x((KSerializer) lazyArr[3].getF87262a())};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            Lazy[] lazyArr = c.$childSerializers;
            boolean z = true;
            int i2 = 0;
            String str = null;
            String str2 = null;
            List list = null;
            Map map = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                    i2 |= 1;
                } else if (iO == 1) {
                    str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                    i2 |= 2;
                } else if (iO == 2) {
                    list = (List) aVarB.n(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), list);
                    i2 |= 4;
                } else {
                    if (iO != 3) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    map = (Map) aVarB.n(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), map);
                    i2 |= 8;
                }
            }
            aVarB.c(serialDescriptor);
            return new c(i2, str, str2, list, map);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            c cVar = (c) obj;
            cVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            c.j(cVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(1)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(2))};
    }

    public c(int i2, String str, String str2, List list, Map map) {
        if ((i2 & 1) == 0) {
            this.cartInitializationSource = "";
        } else {
            this.cartInitializationSource = str;
        }
        if ((i2 & 2) == 0) {
            this.cartCategoryType = "";
        } else {
            this.cartCategoryType = str2;
        }
        if ((i2 & 4) == 0) {
            this.requestContexts = EmptyList.f87280a;
        } else {
            this.requestContexts = list;
        }
        if ((i2 & 8) == 0) {
            this.additionalContext = null;
        } else {
            this.additionalContext = map;
        }
    }

    public static final void j(c cVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cVar.cartInitializationSource, "")) {
            bVar.i(serialDescriptor, 0, z1.f88597a, cVar.cartInitializationSource);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cVar.cartCategoryType, "")) {
            bVar.i(serialDescriptor, 1, z1.f88597a, cVar.cartCategoryType);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cVar.requestContexts, EmptyList.f87280a)) {
            bVar.i(serialDescriptor, 2, lazyArr[2].getF87262a(), cVar.requestContexts);
        }
        if (!bVar.o(serialDescriptor) && cVar.additionalContext == null) {
            return;
        }
        bVar.i(serialDescriptor, 3, lazyArr[3].getF87262a(), cVar.additionalContext);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Map getAdditionalContext() {
        return this.additionalContext;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCartCategoryType() {
        return this.cartCategoryType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCartInitializationSource() {
        return this.cartInitializationSource;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getRequestContexts() {
        return this.requestContexts;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.cartInitializationSource, cVar.cartInitializationSource) && Intrinsics.e(this.cartCategoryType, cVar.cartCategoryType) && Intrinsics.e(this.requestContexts, cVar.requestContexts) && Intrinsics.e(this.additionalContext, cVar.additionalContext);
    }

    public final void f(Map map) {
        this.additionalContext = map;
    }

    public final void g(String str) {
        this.cartCategoryType = str;
    }

    public final void h(String str) {
        this.cartInitializationSource = str;
    }

    public final int hashCode() {
        String str = this.cartInitializationSource;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cartCategoryType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.requestContexts;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.additionalContext;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final void i(List list) {
        this.requestContexts = list;
    }

    public final String toString() {
        String str = this.cartInitializationSource;
        String str2 = this.cartCategoryType;
        List<String> list = this.requestContexts;
        Map<String, String> map = this.additionalContext;
        StringBuilder sbW = defpackage.w.w("CartContext(cartInitializationSource=", str, ", cartCategoryType=", str2, ", requestContexts=");
        sbW.append(list);
        sbW.append(", additionalContext=");
        sbW.append(map);
        sbW.append(")");
        return sbW.toString();
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.oldapi.models.cart.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public c() {
        this(0);
    }

    public c(String str, String str2, List list, Map map) {
        this.cartInitializationSource = str;
        this.cartCategoryType = str2;
        this.requestContexts = list;
        this.additionalContext = map;
    }

    public c(int i2) {
        this("", "", EmptyList.f87280a, null);
    }
}
