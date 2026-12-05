package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.FestiveItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.commons.mediapolicy.VideoAutoplayPolicyFeatureConfig$Surface;
import in.swiggy.android.widget.instamart.item.kit.actionHandling.InstamartCtaType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 {
    public final Lazy A;
    public final Lazy B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f74195a;
    public final ItemWidgetType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f74197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.jvm.functions.d f74199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f74200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.imCart.listeners.k f74201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f74202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f74203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final GridItemOrdering f74204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f74205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f74206m;
    public final FestiveItemStyle n;
    public final in.swiggy.android.widget.instamart.item.dependencies.a o;
    public final ThemeType p;
    public final boolean q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public f0(Map map, ItemWidgetType itemWidgetType, int i2, int i3, int i4, String str, String str2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i5, int i6, GridItemOrdering gridItemOrdering, Function0 function0, HashMap map2, FestiveItemStyle festiveItemStyle, in.swiggy.android.widget.instamart.item.dependencies.a aVar, ThemeType themeType, boolean z) {
        itemWidgetType.getClass();
        str.getClass();
        str2.getClass();
        kVar.getClass();
        themeType.getClass();
        this.f74195a = map;
        this.b = itemWidgetType;
        this.f74196c = i2;
        this.f74197d = i4;
        this.f74198e = str;
        this.f74199f = dVar;
        this.f74200g = function1;
        this.f74201h = kVar;
        this.f74202i = i5;
        this.f74203j = i6;
        this.f74204k = gridItemOrdering;
        this.f74205l = function0;
        this.f74206m = map2;
        this.n = festiveItemStyle;
        this.o = aVar;
        this.p = themeType;
        this.q = z;
        final int i7 = 2;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.d0
            public final /* synthetic */ f0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0077  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zP;
                int i8 = i7;
                objB = null;
                objB = null;
                Object objB = null;
                boolean z2 = true;
                f0 f0Var = this.b;
                switch (i8) {
                    case 0:
                        IFeatureFlags iFeatureFlags = f0Var.o.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags != null ? iFeatureFlags.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                    case 1:
                        String strT = com.facebook.appevents.j.T(f0Var.o.f74126d.getValue("im_price_first_item_config"), com.facebook.appevents.j.T("{\"minItemWidth\":0,\"largerAddButtonWidthThreshold\":999}", ""));
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        if (strT != null && !StringsKt.T(strT)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(strT, in.swiggy.android.widget.instamart.item.utils.f.Companion.serializer());
                            } catch (Throwable th) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                            }
                            break;
                        }
                        in.swiggy.android.widget.instamart.item.utils.f fVar = (in.swiggy.android.widget.instamart.item.utils.f) objB;
                        return fVar == null ? new in.swiggy.android.widget.instamart.item.utils.f() : fVar;
                    case 2:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = f0Var.o;
                        return new i0(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(aVar2.f74126d).a(VideoAutoplayPolicyFeatureConfig$Surface.OIC_LISTING)), aVar2.p);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = f0Var.o;
                        if (!in.swiggy.android.orderdetails.utils.b.H(aVar3.f74126d) && !in.swiggy.android.orderdetails.utils.b.I(aVar3.f74126d)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 4:
                        zP = in.swiggy.android.feature.home.bookinghud.f.q(f0Var.o.f74126d).f69594d;
                        break;
                    case 5:
                        SharedPreferences sharedPreferences = f0Var.o.f74131i;
                        sharedPreferences.getClass();
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                    case 6:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = f0Var.o;
                        String value = aVar4.f74126d.getValue("im_pdp_popup");
                        if (value != null ? com.facebook.appevents.j.O(value, false) : com.facebook.appevents.j.O("true", false)) {
                            String value2 = aVar4.f74126d.getValue("android_enable_im_pdp_popup");
                            z2 = value2 != null ? com.facebook.appevents.j.O(value2, false) : com.facebook.appevents.j.O("true", false);
                        }
                        return Boolean.valueOf(z2);
                    case 7:
                        String value3 = f0Var.o.f74126d.getValue("android_wishlist_feature_flag");
                        return Boolean.valueOf(value3 != null ? com.facebook.appevents.j.O(value3, false) : com.facebook.appevents.j.O("true", false));
                    case 8:
                        zP = org.slf4j.helpers.g.p(f0Var.o.f74126d);
                        break;
                    default:
                        IFeatureFlags iFeatureFlags2 = f0Var.o.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
                return Boolean.valueOf(zP);
            }
        });
        final int i8 = 4;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.d0
            public final /* synthetic */ f0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0077  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zP;
                int i9 = i8;
                objB = null;
                objB = null;
                Object objB = null;
                boolean z2 = true;
                f0 f0Var = this.b;
                switch (i9) {
                    case 0:
                        IFeatureFlags iFeatureFlags = f0Var.o.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags != null ? iFeatureFlags.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                    case 1:
                        String strT = com.facebook.appevents.j.T(f0Var.o.f74126d.getValue("im_price_first_item_config"), com.facebook.appevents.j.T("{\"minItemWidth\":0,\"largerAddButtonWidthThreshold\":999}", ""));
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        if (strT != null && !StringsKt.T(strT)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(strT, in.swiggy.android.widget.instamart.item.utils.f.Companion.serializer());
                            } catch (Throwable th) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                            }
                            break;
                        }
                        in.swiggy.android.widget.instamart.item.utils.f fVar = (in.swiggy.android.widget.instamart.item.utils.f) objB;
                        return fVar == null ? new in.swiggy.android.widget.instamart.item.utils.f() : fVar;
                    case 2:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = f0Var.o;
                        return new i0(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(aVar2.f74126d).a(VideoAutoplayPolicyFeatureConfig$Surface.OIC_LISTING)), aVar2.p);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = f0Var.o;
                        if (!in.swiggy.android.orderdetails.utils.b.H(aVar3.f74126d) && !in.swiggy.android.orderdetails.utils.b.I(aVar3.f74126d)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 4:
                        zP = in.swiggy.android.feature.home.bookinghud.f.q(f0Var.o.f74126d).f69594d;
                        break;
                    case 5:
                        SharedPreferences sharedPreferences = f0Var.o.f74131i;
                        sharedPreferences.getClass();
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                    case 6:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = f0Var.o;
                        String value = aVar4.f74126d.getValue("im_pdp_popup");
                        if (value != null ? com.facebook.appevents.j.O(value, false) : com.facebook.appevents.j.O("true", false)) {
                            String value2 = aVar4.f74126d.getValue("android_enable_im_pdp_popup");
                            z2 = value2 != null ? com.facebook.appevents.j.O(value2, false) : com.facebook.appevents.j.O("true", false);
                        }
                        return Boolean.valueOf(z2);
                    case 7:
                        String value3 = f0Var.o.f74126d.getValue("android_wishlist_feature_flag");
                        return Boolean.valueOf(value3 != null ? com.facebook.appevents.j.O(value3, false) : com.facebook.appevents.j.O("true", false));
                    case 8:
                        zP = org.slf4j.helpers.g.p(f0Var.o.f74126d);
                        break;
                    default:
                        IFeatureFlags iFeatureFlags2 = f0Var.o.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
                return Boolean.valueOf(zP);
            }
        });
        final int i9 = 5;
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.d0
            public final /* synthetic */ f0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0077  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zP;
                int i10 = i9;
                objB = null;
                objB = null;
                Object objB = null;
                boolean z2 = true;
                f0 f0Var = this.b;
                switch (i10) {
                    case 0:
                        IFeatureFlags iFeatureFlags = f0Var.o.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags != null ? iFeatureFlags.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                    case 1:
                        String strT = com.facebook.appevents.j.T(f0Var.o.f74126d.getValue("im_price_first_item_config"), com.facebook.appevents.j.T("{\"minItemWidth\":0,\"largerAddButtonWidthThreshold\":999}", ""));
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        if (strT != null && !StringsKt.T(strT)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(strT, in.swiggy.android.widget.instamart.item.utils.f.Companion.serializer());
                            } catch (Throwable th) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                            }
                            break;
                        }
                        in.swiggy.android.widget.instamart.item.utils.f fVar = (in.swiggy.android.widget.instamart.item.utils.f) objB;
                        return fVar == null ? new in.swiggy.android.widget.instamart.item.utils.f() : fVar;
                    case 2:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = f0Var.o;
                        return new i0(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(aVar2.f74126d).a(VideoAutoplayPolicyFeatureConfig$Surface.OIC_LISTING)), aVar2.p);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = f0Var.o;
                        if (!in.swiggy.android.orderdetails.utils.b.H(aVar3.f74126d) && !in.swiggy.android.orderdetails.utils.b.I(aVar3.f74126d)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 4:
                        zP = in.swiggy.android.feature.home.bookinghud.f.q(f0Var.o.f74126d).f69594d;
                        break;
                    case 5:
                        SharedPreferences sharedPreferences = f0Var.o.f74131i;
                        sharedPreferences.getClass();
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                    case 6:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = f0Var.o;
                        String value = aVar4.f74126d.getValue("im_pdp_popup");
                        if (value != null ? com.facebook.appevents.j.O(value, false) : com.facebook.appevents.j.O("true", false)) {
                            String value2 = aVar4.f74126d.getValue("android_enable_im_pdp_popup");
                            z2 = value2 != null ? com.facebook.appevents.j.O(value2, false) : com.facebook.appevents.j.O("true", false);
                        }
                        return Boolean.valueOf(z2);
                    case 7:
                        String value3 = f0Var.o.f74126d.getValue("android_wishlist_feature_flag");
                        return Boolean.valueOf(value3 != null ? com.facebook.appevents.j.O(value3, false) : com.facebook.appevents.j.O("true", false));
                    case 8:
                        zP = org.slf4j.helpers.g.p(f0Var.o.f74126d);
                        break;
                    default:
                        IFeatureFlags iFeatureFlags2 = f0Var.o.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
                return Boolean.valueOf(zP);
            }
        });
        final int i10 = 6;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.d0
            public final /* synthetic */ f0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0077  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zP;
                int i11 = i10;
                objB = null;
                objB = null;
                Object objB = null;
                boolean z2 = true;
                f0 f0Var = this.b;
                switch (i11) {
                    case 0:
                        IFeatureFlags iFeatureFlags = f0Var.o.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags != null ? iFeatureFlags.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                    case 1:
                        String strT = com.facebook.appevents.j.T(f0Var.o.f74126d.getValue("im_price_first_item_config"), com.facebook.appevents.j.T("{\"minItemWidth\":0,\"largerAddButtonWidthThreshold\":999}", ""));
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        if (strT != null && !StringsKt.T(strT)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(strT, in.swiggy.android.widget.instamart.item.utils.f.Companion.serializer());
                            } catch (Throwable th) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                            }
                            break;
                        }
                        in.swiggy.android.widget.instamart.item.utils.f fVar = (in.swiggy.android.widget.instamart.item.utils.f) objB;
                        return fVar == null ? new in.swiggy.android.widget.instamart.item.utils.f() : fVar;
                    case 2:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = f0Var.o;
                        return new i0(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(aVar2.f74126d).a(VideoAutoplayPolicyFeatureConfig$Surface.OIC_LISTING)), aVar2.p);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = f0Var.o;
                        if (!in.swiggy.android.orderdetails.utils.b.H(aVar3.f74126d) && !in.swiggy.android.orderdetails.utils.b.I(aVar3.f74126d)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 4:
                        zP = in.swiggy.android.feature.home.bookinghud.f.q(f0Var.o.f74126d).f69594d;
                        break;
                    case 5:
                        SharedPreferences sharedPreferences = f0Var.o.f74131i;
                        sharedPreferences.getClass();
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                    case 6:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = f0Var.o;
                        String value = aVar4.f74126d.getValue("im_pdp_popup");
                        if (value != null ? com.facebook.appevents.j.O(value, false) : com.facebook.appevents.j.O("true", false)) {
                            String value2 = aVar4.f74126d.getValue("android_enable_im_pdp_popup");
                            z2 = value2 != null ? com.facebook.appevents.j.O(value2, false) : com.facebook.appevents.j.O("true", false);
                        }
                        return Boolean.valueOf(z2);
                    case 7:
                        String value3 = f0Var.o.f74126d.getValue("android_wishlist_feature_flag");
                        return Boolean.valueOf(value3 != null ? com.facebook.appevents.j.O(value3, false) : com.facebook.appevents.j.O("true", false));
                    case 8:
                        zP = org.slf4j.helpers.g.p(f0Var.o.f74126d);
                        break;
                    default:
                        IFeatureFlags iFeatureFlags2 = f0Var.o.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
                return Boolean.valueOf(zP);
            }
        });
        final int i11 = 7;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.d0
            public final /* synthetic */ f0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0077  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zP;
                int i12 = i11;
                objB = null;
                objB = null;
                Object objB = null;
                boolean z2 = true;
                f0 f0Var = this.b;
                switch (i12) {
                    case 0:
                        IFeatureFlags iFeatureFlags = f0Var.o.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags != null ? iFeatureFlags.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                    case 1:
                        String strT = com.facebook.appevents.j.T(f0Var.o.f74126d.getValue("im_price_first_item_config"), com.facebook.appevents.j.T("{\"minItemWidth\":0,\"largerAddButtonWidthThreshold\":999}", ""));
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        if (strT != null && !StringsKt.T(strT)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(strT, in.swiggy.android.widget.instamart.item.utils.f.Companion.serializer());
                            } catch (Throwable th) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                            }
                            break;
                        }
                        in.swiggy.android.widget.instamart.item.utils.f fVar = (in.swiggy.android.widget.instamart.item.utils.f) objB;
                        return fVar == null ? new in.swiggy.android.widget.instamart.item.utils.f() : fVar;
                    case 2:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = f0Var.o;
                        return new i0(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(aVar2.f74126d).a(VideoAutoplayPolicyFeatureConfig$Surface.OIC_LISTING)), aVar2.p);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = f0Var.o;
                        if (!in.swiggy.android.orderdetails.utils.b.H(aVar3.f74126d) && !in.swiggy.android.orderdetails.utils.b.I(aVar3.f74126d)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 4:
                        zP = in.swiggy.android.feature.home.bookinghud.f.q(f0Var.o.f74126d).f69594d;
                        break;
                    case 5:
                        SharedPreferences sharedPreferences = f0Var.o.f74131i;
                        sharedPreferences.getClass();
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                    case 6:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = f0Var.o;
                        String value = aVar4.f74126d.getValue("im_pdp_popup");
                        if (value != null ? com.facebook.appevents.j.O(value, false) : com.facebook.appevents.j.O("true", false)) {
                            String value2 = aVar4.f74126d.getValue("android_enable_im_pdp_popup");
                            z2 = value2 != null ? com.facebook.appevents.j.O(value2, false) : com.facebook.appevents.j.O("true", false);
                        }
                        return Boolean.valueOf(z2);
                    case 7:
                        String value3 = f0Var.o.f74126d.getValue("android_wishlist_feature_flag");
                        return Boolean.valueOf(value3 != null ? com.facebook.appevents.j.O(value3, false) : com.facebook.appevents.j.O("true", false));
                    case 8:
                        zP = org.slf4j.helpers.g.p(f0Var.o.f74126d);
                        break;
                    default:
                        IFeatureFlags iFeatureFlags2 = f0Var.o.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
                return Boolean.valueOf(zP);
            }
        });
        final int i12 = 8;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.d0
            public final /* synthetic */ f0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0077  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zP;
                int i13 = i12;
                objB = null;
                objB = null;
                Object objB = null;
                boolean z2 = true;
                f0 f0Var = this.b;
                switch (i13) {
                    case 0:
                        IFeatureFlags iFeatureFlags = f0Var.o.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags != null ? iFeatureFlags.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                    case 1:
                        String strT = com.facebook.appevents.j.T(f0Var.o.f74126d.getValue("im_price_first_item_config"), com.facebook.appevents.j.T("{\"minItemWidth\":0,\"largerAddButtonWidthThreshold\":999}", ""));
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        if (strT != null && !StringsKt.T(strT)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(strT, in.swiggy.android.widget.instamart.item.utils.f.Companion.serializer());
                            } catch (Throwable th) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                            }
                            break;
                        }
                        in.swiggy.android.widget.instamart.item.utils.f fVar = (in.swiggy.android.widget.instamart.item.utils.f) objB;
                        return fVar == null ? new in.swiggy.android.widget.instamart.item.utils.f() : fVar;
                    case 2:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = f0Var.o;
                        return new i0(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(aVar2.f74126d).a(VideoAutoplayPolicyFeatureConfig$Surface.OIC_LISTING)), aVar2.p);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = f0Var.o;
                        if (!in.swiggy.android.orderdetails.utils.b.H(aVar3.f74126d) && !in.swiggy.android.orderdetails.utils.b.I(aVar3.f74126d)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 4:
                        zP = in.swiggy.android.feature.home.bookinghud.f.q(f0Var.o.f74126d).f69594d;
                        break;
                    case 5:
                        SharedPreferences sharedPreferences = f0Var.o.f74131i;
                        sharedPreferences.getClass();
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                    case 6:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = f0Var.o;
                        String value = aVar4.f74126d.getValue("im_pdp_popup");
                        if (value != null ? com.facebook.appevents.j.O(value, false) : com.facebook.appevents.j.O("true", false)) {
                            String value2 = aVar4.f74126d.getValue("android_enable_im_pdp_popup");
                            z2 = value2 != null ? com.facebook.appevents.j.O(value2, false) : com.facebook.appevents.j.O("true", false);
                        }
                        return Boolean.valueOf(z2);
                    case 7:
                        String value3 = f0Var.o.f74126d.getValue("android_wishlist_feature_flag");
                        return Boolean.valueOf(value3 != null ? com.facebook.appevents.j.O(value3, false) : com.facebook.appevents.j.O("true", false));
                    case 8:
                        zP = org.slf4j.helpers.g.p(f0Var.o.f74126d);
                        break;
                    default:
                        IFeatureFlags iFeatureFlags2 = f0Var.o.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
                return Boolean.valueOf(zP);
            }
        });
        final int i13 = 9;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.d0
            public final /* synthetic */ f0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0077  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zP;
                int i14 = i13;
                objB = null;
                objB = null;
                Object objB = null;
                boolean z2 = true;
                f0 f0Var = this.b;
                switch (i14) {
                    case 0:
                        IFeatureFlags iFeatureFlags = f0Var.o.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags != null ? iFeatureFlags.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                    case 1:
                        String strT = com.facebook.appevents.j.T(f0Var.o.f74126d.getValue("im_price_first_item_config"), com.facebook.appevents.j.T("{\"minItemWidth\":0,\"largerAddButtonWidthThreshold\":999}", ""));
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        if (strT != null && !StringsKt.T(strT)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(strT, in.swiggy.android.widget.instamart.item.utils.f.Companion.serializer());
                            } catch (Throwable th) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                            }
                            break;
                        }
                        in.swiggy.android.widget.instamart.item.utils.f fVar = (in.swiggy.android.widget.instamart.item.utils.f) objB;
                        return fVar == null ? new in.swiggy.android.widget.instamart.item.utils.f() : fVar;
                    case 2:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = f0Var.o;
                        return new i0(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(aVar2.f74126d).a(VideoAutoplayPolicyFeatureConfig$Surface.OIC_LISTING)), aVar2.p);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = f0Var.o;
                        if (!in.swiggy.android.orderdetails.utils.b.H(aVar3.f74126d) && !in.swiggy.android.orderdetails.utils.b.I(aVar3.f74126d)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 4:
                        zP = in.swiggy.android.feature.home.bookinghud.f.q(f0Var.o.f74126d).f69594d;
                        break;
                    case 5:
                        SharedPreferences sharedPreferences = f0Var.o.f74131i;
                        sharedPreferences.getClass();
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                    case 6:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = f0Var.o;
                        String value = aVar4.f74126d.getValue("im_pdp_popup");
                        if (value != null ? com.facebook.appevents.j.O(value, false) : com.facebook.appevents.j.O("true", false)) {
                            String value2 = aVar4.f74126d.getValue("android_enable_im_pdp_popup");
                            z2 = value2 != null ? com.facebook.appevents.j.O(value2, false) : com.facebook.appevents.j.O("true", false);
                        }
                        return Boolean.valueOf(z2);
                    case 7:
                        String value3 = f0Var.o.f74126d.getValue("android_wishlist_feature_flag");
                        return Boolean.valueOf(value3 != null ? com.facebook.appevents.j.O(value3, false) : com.facebook.appevents.j.O("true", false));
                    case 8:
                        zP = org.slf4j.helpers.g.p(f0Var.o.f74126d);
                        break;
                    default:
                        IFeatureFlags iFeatureFlags2 = f0Var.o.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
                return Boolean.valueOf(zP);
            }
        });
        final int i14 = 3;
        this.y = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.l0(i14));
        final int i15 = 0;
        this.z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.d0
            public final /* synthetic */ f0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0077  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zP;
                int i16 = i15;
                objB = null;
                objB = null;
                Object objB = null;
                boolean z2 = true;
                f0 f0Var = this.b;
                switch (i16) {
                    case 0:
                        IFeatureFlags iFeatureFlags = f0Var.o.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags != null ? iFeatureFlags.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                    case 1:
                        String strT = com.facebook.appevents.j.T(f0Var.o.f74126d.getValue("im_price_first_item_config"), com.facebook.appevents.j.T("{\"minItemWidth\":0,\"largerAddButtonWidthThreshold\":999}", ""));
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        if (strT != null && !StringsKt.T(strT)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(strT, in.swiggy.android.widget.instamart.item.utils.f.Companion.serializer());
                            } catch (Throwable th) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                            }
                            break;
                        }
                        in.swiggy.android.widget.instamart.item.utils.f fVar = (in.swiggy.android.widget.instamart.item.utils.f) objB;
                        return fVar == null ? new in.swiggy.android.widget.instamart.item.utils.f() : fVar;
                    case 2:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = f0Var.o;
                        return new i0(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(aVar2.f74126d).a(VideoAutoplayPolicyFeatureConfig$Surface.OIC_LISTING)), aVar2.p);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = f0Var.o;
                        if (!in.swiggy.android.orderdetails.utils.b.H(aVar3.f74126d) && !in.swiggy.android.orderdetails.utils.b.I(aVar3.f74126d)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 4:
                        zP = in.swiggy.android.feature.home.bookinghud.f.q(f0Var.o.f74126d).f69594d;
                        break;
                    case 5:
                        SharedPreferences sharedPreferences = f0Var.o.f74131i;
                        sharedPreferences.getClass();
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                    case 6:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = f0Var.o;
                        String value = aVar4.f74126d.getValue("im_pdp_popup");
                        if (value != null ? com.facebook.appevents.j.O(value, false) : com.facebook.appevents.j.O("true", false)) {
                            String value2 = aVar4.f74126d.getValue("android_enable_im_pdp_popup");
                            z2 = value2 != null ? com.facebook.appevents.j.O(value2, false) : com.facebook.appevents.j.O("true", false);
                        }
                        return Boolean.valueOf(z2);
                    case 7:
                        String value3 = f0Var.o.f74126d.getValue("android_wishlist_feature_flag");
                        return Boolean.valueOf(value3 != null ? com.facebook.appevents.j.O(value3, false) : com.facebook.appevents.j.O("true", false));
                    case 8:
                        zP = org.slf4j.helpers.g.p(f0Var.o.f74126d);
                        break;
                    default:
                        IFeatureFlags iFeatureFlags2 = f0Var.o.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
                return Boolean.valueOf(zP);
            }
        });
        final int i16 = 1;
        this.A = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.d0
            public final /* synthetic */ f0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0077  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zP;
                int i17 = i16;
                objB = null;
                objB = null;
                Object objB = null;
                boolean z2 = true;
                f0 f0Var = this.b;
                switch (i17) {
                    case 0:
                        IFeatureFlags iFeatureFlags = f0Var.o.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags != null ? iFeatureFlags.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                    case 1:
                        String strT = com.facebook.appevents.j.T(f0Var.o.f74126d.getValue("im_price_first_item_config"), com.facebook.appevents.j.T("{\"minItemWidth\":0,\"largerAddButtonWidthThreshold\":999}", ""));
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        if (strT != null && !StringsKt.T(strT)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(strT, in.swiggy.android.widget.instamart.item.utils.f.Companion.serializer());
                            } catch (Throwable th) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                            }
                            break;
                        }
                        in.swiggy.android.widget.instamart.item.utils.f fVar = (in.swiggy.android.widget.instamart.item.utils.f) objB;
                        return fVar == null ? new in.swiggy.android.widget.instamart.item.utils.f() : fVar;
                    case 2:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = f0Var.o;
                        return new i0(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(aVar2.f74126d).a(VideoAutoplayPolicyFeatureConfig$Surface.OIC_LISTING)), aVar2.p);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = f0Var.o;
                        if (!in.swiggy.android.orderdetails.utils.b.H(aVar3.f74126d) && !in.swiggy.android.orderdetails.utils.b.I(aVar3.f74126d)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 4:
                        zP = in.swiggy.android.feature.home.bookinghud.f.q(f0Var.o.f74126d).f69594d;
                        break;
                    case 5:
                        SharedPreferences sharedPreferences = f0Var.o.f74131i;
                        sharedPreferences.getClass();
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                    case 6:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = f0Var.o;
                        String value = aVar4.f74126d.getValue("im_pdp_popup");
                        if (value != null ? com.facebook.appevents.j.O(value, false) : com.facebook.appevents.j.O("true", false)) {
                            String value2 = aVar4.f74126d.getValue("android_enable_im_pdp_popup");
                            z2 = value2 != null ? com.facebook.appevents.j.O(value2, false) : com.facebook.appevents.j.O("true", false);
                        }
                        return Boolean.valueOf(z2);
                    case 7:
                        String value3 = f0Var.o.f74126d.getValue("android_wishlist_feature_flag");
                        return Boolean.valueOf(value3 != null ? com.facebook.appevents.j.O(value3, false) : com.facebook.appevents.j.O("true", false));
                    case 8:
                        zP = org.slf4j.helpers.g.p(f0Var.o.f74126d);
                        break;
                    default:
                        IFeatureFlags iFeatureFlags2 = f0Var.o.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
                return Boolean.valueOf(zP);
            }
        });
        this.B = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.d0
            public final /* synthetic */ f0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0077  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zP;
                int i17 = i14;
                objB = null;
                objB = null;
                Object objB = null;
                boolean z2 = true;
                f0 f0Var = this.b;
                switch (i17) {
                    case 0:
                        IFeatureFlags iFeatureFlags = f0Var.o.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags != null ? iFeatureFlags.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                    case 1:
                        String strT = com.facebook.appevents.j.T(f0Var.o.f74126d.getValue("im_price_first_item_config"), com.facebook.appevents.j.T("{\"minItemWidth\":0,\"largerAddButtonWidthThreshold\":999}", ""));
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        if (strT != null && !StringsKt.T(strT)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(strT, in.swiggy.android.widget.instamart.item.utils.f.Companion.serializer());
                            } catch (Throwable th) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                            }
                            break;
                        }
                        in.swiggy.android.widget.instamart.item.utils.f fVar = (in.swiggy.android.widget.instamart.item.utils.f) objB;
                        return fVar == null ? new in.swiggy.android.widget.instamart.item.utils.f() : fVar;
                    case 2:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = f0Var.o;
                        return new i0(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(aVar2.f74126d).a(VideoAutoplayPolicyFeatureConfig$Surface.OIC_LISTING)), aVar2.p);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = f0Var.o;
                        if (!in.swiggy.android.orderdetails.utils.b.H(aVar3.f74126d) && !in.swiggy.android.orderdetails.utils.b.I(aVar3.f74126d)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 4:
                        zP = in.swiggy.android.feature.home.bookinghud.f.q(f0Var.o.f74126d).f69594d;
                        break;
                    case 5:
                        SharedPreferences sharedPreferences = f0Var.o.f74131i;
                        sharedPreferences.getClass();
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                    case 6:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = f0Var.o;
                        String value = aVar4.f74126d.getValue("im_pdp_popup");
                        if (value != null ? com.facebook.appevents.j.O(value, false) : com.facebook.appevents.j.O("true", false)) {
                            String value2 = aVar4.f74126d.getValue("android_enable_im_pdp_popup");
                            z2 = value2 != null ? com.facebook.appevents.j.O(value2, false) : com.facebook.appevents.j.O("true", false);
                        }
                        return Boolean.valueOf(z2);
                    case 7:
                        String value3 = f0Var.o.f74126d.getValue("android_wishlist_feature_flag");
                        return Boolean.valueOf(value3 != null ? com.facebook.appevents.j.O(value3, false) : com.facebook.appevents.j.O("true", false));
                    case 8:
                        zP = org.slf4j.helpers.g.p(f0Var.o.f74126d);
                        break;
                    default:
                        IFeatureFlags iFeatureFlags2 = f0Var.o.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
                return Boolean.valueOf(zP);
            }
        });
    }

    public static final String a(f0 f0Var, String str) {
        String strG = f0Var.o.r.f74363a.g(str);
        return strG == null ? "-" : strG;
    }

    public static final void b(f0 f0Var, InstamartProduct instamartProduct) {
        String str;
        kotlin.jvm.functions.d dVar = f0Var.f74199f;
        Pair pair = new Pair("INSTAMART_PRODUCT_ID", instamartProduct.getProductId());
        Iterator<T> it = instamartProduct.getVariations().iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            Variation variation = (Variation) it.next();
            List<String> couponLessOffers = variation.getCouponLessOffers();
            if (couponLessOffers != null && !couponLessOffers.isEmpty()) {
                str = variation.getCouponLessOffers().get(0);
                break;
            }
        }
        if (str == null) {
            str = "";
        }
        dVar.invoke("OPEN_BRAND_OFFERS_CARD", null, kotlin.collections.p0.e(pair, new Pair("INSTAMART_OFFER_ID", str)), null);
    }

    public final in.swiggy.dls.im.componentkit.items.l c(BusinessLine businessLine) {
        in.swiggy.android.dls.imageloading.e eVar;
        String backgroundImage;
        FestiveItemStyle festiveItemStyle = this.n;
        String itemDescriptionColor = festiveItemStyle != null ? festiveItemStyle.getItemDescriptionColor() : null;
        String finalPriceColor = festiveItemStyle != null ? festiveItemStyle.getFinalPriceColor() : null;
        String initialPriceColor = festiveItemStyle != null ? festiveItemStyle.getInitialPriceColor() : null;
        String ctaBackgroundColor = festiveItemStyle != null ? festiveItemStyle.getCtaBackgroundColor() : null;
        String ctaBorderColor = festiveItemStyle != null ? festiveItemStyle.getCtaBorderColor() : null;
        String ctaBackgroundColor2 = festiveItemStyle != null ? festiveItemStyle.getCtaBackgroundColor() : null;
        String ctaBackgroundColor3 = festiveItemStyle != null ? festiveItemStyle.getCtaBackgroundColor() : null;
        String ctaBackgroundColor4 = festiveItemStyle != null ? festiveItemStyle.getCtaBackgroundColor() : null;
        String ctaBackgroundColor5 = festiveItemStyle != null ? festiveItemStyle.getCtaBackgroundColor() : null;
        if (festiveItemStyle == null || (backgroundImage = festiveItemStyle.getBackgroundImage()) == null) {
            eVar = null;
        } else {
            in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.o;
            eVar = new in.swiggy.android.dls.imageloading.e(backgroundImage, in.swiggy.android.commonsui.utils.dls.j.a(aVar.f74128f, businessLine, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.c(aVar.f74129g, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 25));
        }
        return new in.swiggy.dls.im.componentkit.items.l(itemDescriptionColor, finalPriceColor, initialPriceColor, ctaBackgroundColor, ctaBorderColor, ctaBackgroundColor2, ctaBackgroundColor3, ctaBackgroundColor4, ctaBackgroundColor5, eVar, festiveItemStyle != null ? festiveItemStyle.getCtaIconColor() : null, festiveItemStyle != null ? festiveItemStyle.getCtaCornerRadius() : null, festiveItemStyle != null ? festiveItemStyle.getItemImageBackgroundColor() : null, festiveItemStyle != null ? festiveItemStyle.getItemImageCornerRadius() : null, festiveItemStyle != null ? festiveItemStyle.getItemQuantityTextColor() : null, festiveItemStyle != null ? festiveItemStyle.getItemQuantityBackgroundColor() : null, festiveItemStyle != null ? festiveItemStyle.getItemQuantityStrokeColor() : null, festiveItemStyle != null ? festiveItemStyle.getItemQuantityCornerRadius() : null, Integer.valueOf(this.f74196c));
    }

    public final m0 d(IMProductWithAnalytics iMProductWithAnalytics, int i2, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.model.a aVar, ObservableInt observableInt, boolean z) {
        int iW1;
        LinkedHashMap linkedHashMap;
        Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
        if (variation != null) {
            iW1 = this.f74201h.W1(variation.getItemId(), variation.getSpinId(), ItemType.SPIN_COLLECTION_ITEM);
        } else {
            iW1 = 0;
        }
        int i3 = iW1;
        Map map = this.f74195a;
        if (map != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
            String str = (String) linkedHashMap2.get("vposw");
            Integer intOrNull = str != null ? StringsKt.toIntOrNull(str) : null;
            if (intOrNull != null) {
                linkedHashMap2.put("vposw", String.valueOf(intOrNull.intValue() - 1));
            }
            linkedHashMap = linkedHashMap2;
        } else {
            linkedHashMap = null;
        }
        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = this.o;
        in.swiggy.android.widget.instamart.item.kit.analytics.a aVar3 = aVar2.r;
        Function0 function0 = this.f74205l;
        AnalyticsData analyticsDataA = aVar3.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
        in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.p;
        GridItemOrdering gridItemOrdering = this.f74204k;
        if (gridItemOrdering == null) {
            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        }
        m0 m0Var = new m0(iMProductWithAnalytics, analyticsDataA, this.f74200g, this.f74201h, i3, this.f74196c, aVar4, this.f74198e, linkedHashMap, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar, aVar2.s, aVar2.v, aVar2.y, aVar2.a(), new GenericInstamartItemViewModelFactory$createItemPass$1(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, this.o, k(), h(), z);
        m0Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
        return m0Var;
    }

    public final q1 e(IMProductWithAnalytics iMProductWithAnalytics, int i2, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.model.a aVar, ObservableInt observableInt, boolean z) {
        WidgetVariant widgetVariant;
        HashMap map = this.f74206m;
        if (map == null || (widgetVariant = (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.widget.instamart.item.kit.marker.b.class))) == null) {
            widgetVariant = WidgetVariant.DEFAULT;
        }
        WidgetVariant widgetVariant2 = widgetVariant;
        boolean z2 = (map != null ? (WidgetVariant) map.get(kotlin.jvm.internal.q.a(Variation.class)) : null) == WidgetVariant.VARIANT_INSTAMART_SPIN_COLLECTION_ITEM && iMProductWithAnalytics.getItem().getVariations().size() == 1 && n();
        in.swiggy.android.imCart.listeners.k kVar = this.f74201h;
        int iW1 = z2 ? kVar.W1(iMProductWithAnalytics.getItem().getVariations().get(0).getItemId(), iMProductWithAnalytics.getItem().getVariations().get(0).getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = this.o;
        in.swiggy.android.widget.instamart.item.kit.analytics.a aVar3 = aVar2.r;
        Function0 function0 = this.f74205l;
        AnalyticsData analyticsDataA = aVar3.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
        GenericInstamartItemViewModelFactory$createOpenCollectionV4$1 genericInstamartItemViewModelFactory$createOpenCollectionV4$1 = new GenericInstamartItemViewModelFactory$createOpenCollectionV4$1(2, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
        GenericInstamartItemViewModelFactory$createOpenCollectionV4$2 genericInstamartItemViewModelFactory$createOpenCollectionV4$2 = new GenericInstamartItemViewModelFactory$createOpenCollectionV4$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
        in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.p;
        GridItemOrdering gridItemOrdering = this.f74204k;
        if (gridItemOrdering == null) {
            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        }
        q1 q1Var = new q1(iMProductWithAnalytics, analyticsDataA, genericInstamartItemViewModelFactory$createOpenCollectionV4$1, genericInstamartItemViewModelFactory$createOpenCollectionV4$2, this.f74200g, this.f74201h, iW1, this.f74196c, aVar4, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar, aVar2.s, widgetVariant2, aVar2.u, aVar2.y, aVar2.a(), new GenericInstamartItemViewModelFactory$createOpenCollectionV4$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, this.o, m(), z2, l(), k(), h(), this.p, z);
        q1Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
        return q1Var;
    }

    public final m1 f(int i2, ObservableInt observableInt, BusinessLine businessLine, IMProductWithAnalytics iMProductWithAnalytics, in.swiggy.android.widget.instamart.item.kit.model.a aVar) {
        WidgetVariant widgetVariant;
        HashMap map = this.f74206m;
        if (map == null || (widgetVariant = (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.widget.instamart.item.kit.marker.b.class))) == null) {
            widgetVariant = WidgetVariant.DEFAULT;
        }
        WidgetVariant widgetVariant2 = widgetVariant;
        boolean z = (map != null ? (WidgetVariant) map.get(kotlin.jvm.internal.q.a(Variation.class)) : null) == WidgetVariant.VARIANT_INSTAMART_SPIN_COLLECTION_ITEM && iMProductWithAnalytics.getItem().getVariations().size() == 1 && n();
        in.swiggy.android.imCart.listeners.k kVar = this.f74201h;
        int iW1 = z ? kVar.W1(iMProductWithAnalytics.getItem().getVariations().get(0).getItemId(), iMProductWithAnalytics.getItem().getVariations().get(0).getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = this.o;
        in.swiggy.android.widget.instamart.item.kit.analytics.a aVar3 = aVar2.r;
        Function0 function0 = this.f74205l;
        AnalyticsData analyticsDataA = aVar3.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
        GenericInstamartItemViewModelFactory$createOpenCollectionV4PriceFirst$1 genericInstamartItemViewModelFactory$createOpenCollectionV4PriceFirst$1 = new GenericInstamartItemViewModelFactory$createOpenCollectionV4PriceFirst$1(2, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
        GenericInstamartItemViewModelFactory$createOpenCollectionV4PriceFirst$2 genericInstamartItemViewModelFactory$createOpenCollectionV4PriceFirst$2 = new GenericInstamartItemViewModelFactory$createOpenCollectionV4PriceFirst$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
        in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.p;
        GridItemOrdering gridItemOrdering = this.f74204k;
        if (gridItemOrdering == null) {
            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        }
        in.swiggy.android.widget.instamart.item.kit.b bVar = new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering);
        in.swiggy.android.commonsui.exoplayerpool.c cVar = aVar2.s;
        in.swiggy.android.imCart.y yVar = aVar2.u;
        boolean zM = m();
        boolean zL = l();
        in.swiggy.android.listingkit.interfaces.k kVar2 = aVar2.y;
        in.swiggy.android.listingkit.handlers.c cVarA = aVar2.a();
        GenericInstamartItemViewModelFactory$createOpenCollectionV4PriceFirst$3 genericInstamartItemViewModelFactory$createOpenCollectionV4PriceFirst$3 = new GenericInstamartItemViewModelFactory$createOpenCollectionV4PriceFirst$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0);
        boolean zK = k();
        boolean zH = h();
        boolean z2 = this.q;
        in.swiggy.android.widget.instamart.item.dependencies.a aVar5 = this.o;
        m1 m1Var = new m1(iMProductWithAnalytics, analyticsDataA, genericInstamartItemViewModelFactory$createOpenCollectionV4PriceFirst$1, genericInstamartItemViewModelFactory$createOpenCollectionV4PriceFirst$2, this.f74200g, this.f74201h, iW1, this.f74196c, aVar4, this.f74198e, this.f74195a, businessLine, bVar, this.f74205l, aVar, cVar, widgetVariant2, yVar, kVar2, cVarA, genericInstamartItemViewModelFactory$createOpenCollectionV4PriceFirst$3, observableInt, aVar5, zM, z, zL, zK, zH, this.p, z2 ? com.google.android.play.core.appupdate.b.Q(i().f74449a, ((in.swiggy.android.commons.utils.contextservice.b) aVar5.b).f31949a) : 0, com.google.android.play.core.appupdate.b.Q(i().b, ((in.swiggy.android.commons.utils.contextservice.b) aVar2.b).f31949a), 0);
        m1Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
        return m1Var;
    }

    public final AnalyticsData g(String str, InstamartProduct instamartProduct) {
        String storeId;
        Variation variation;
        String str2;
        ArrayList arrayList;
        Variation variation2 = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
        if (variation2 == null || (storeId = variation2.getStoreId()) == null) {
            storeId = "";
        }
        HashMap mapE = kotlin.collections.p0.e(new Pair("storeId", storeId));
        Function0 function0 = this.f74205l;
        if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                mapE.putAll((HashMap) it.next());
            }
        }
        Map map = in.swiggy.android.accounts.utils.b.f29711g;
        if (map != null) {
            kotlin.collections.p0.k(mapE, map);
        }
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.o;
        String strG = aVar.r.f74363a.g(storeId);
        aVar.r.getClass();
        String strB = in.swiggy.android.widget.instamart.item.kit.analytics.a.b(instamartProduct);
        if (strG != null) {
            mapE.put("storeIDflag", strG);
        }
        if (strB != null) {
            mapE.put("sla", strB);
        }
        mapE.put("oos-flag", String.valueOf((instamartProduct.isAvailable() && instamartProduct.getInStock()) ? false : true));
        if (!instamartProduct.getVariations().isEmpty()) {
            Iterator<T> it2 = instamartProduct.getVariations().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    variation = instamartProduct.getVariations().get(0);
                    break;
                }
                Variation variation3 = (Variation) it2.next();
                if (variation3.isListingVariant()) {
                    variation = variation3;
                    break;
                }
            }
        } else {
            variation = null;
        }
        if (variation == null) {
            return new AnalyticsData(str, null, "{}", "item-impression", "click-item", null, null, mapE, 98, null);
        }
        String itemId = variation.getItemId();
        itemId.getClass();
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("itemId", itemId);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        return new AnalyticsData(str, null, str2, "item-impression", "click-item", null, null, mapE, 98, null);
    }

    public final boolean h() {
        return ((Boolean) this.B.getF87262a()).booleanValue();
    }

    public final in.swiggy.android.widget.instamart.item.utils.f i() {
        return (in.swiggy.android.widget.instamart.item.utils.f) this.A.getF87262a();
    }

    public final d j(int i2, ObservableInt observableInt, BusinessLine businessLine, IMProductWithAnalytics iMProductWithAnalytics, in.swiggy.android.widget.instamart.item.kit.model.a aVar) {
        d dVarF;
        WidgetVariant widgetVariant;
        d k2Var;
        f0 f0Var;
        WidgetVariant widgetVariant2;
        WidgetVariant widgetVariant3;
        WidgetVariant widgetVariant4;
        String value;
        f0 f0Var2;
        WidgetVariant widgetVariant5;
        f0 f0Var3;
        WidgetVariant widgetVariant6;
        String value2;
        WidgetVariant widgetVariant7;
        WidgetVariant widgetVariant8;
        iMProductWithAnalytics.getClass();
        businessLine.getClass();
        observableInt.getClass();
        int i3 = e0.f74191a[this.b.ordinal()];
        boolean z = this.q;
        Lazy lazy = this.w;
        int iN = this.f74196c;
        String str = this.f74198e;
        HashMap map = this.f74206m;
        Function0 function0 = this.f74205l;
        in.swiggy.android.imCart.listeners.k kVar = this.f74201h;
        GridItemOrdering gridItemOrdering = this.f74204k;
        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = this.o;
        switch (i3) {
            case 1:
                dVarF = f(i2, observableInt, businessLine, iMProductWithAnalytics, aVar);
                break;
            case 2:
                if (map == null || (widgetVariant = (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.widget.instamart.item.kit.marker.b.class))) == null) {
                    widgetVariant = WidgetVariant.DEFAULT;
                }
                WidgetVariant widgetVariant9 = widgetVariant;
                boolean z2 = (map != null ? (WidgetVariant) map.get(kotlin.jvm.internal.q.a(Variation.class)) : null) == WidgetVariant.VARIANT_INSTAMART_SPIN_COLLECTION_ITEM && iMProductWithAnalytics.getItem().getVariations().size() == 1 && n();
                in.swiggy.android.imCart.listeners.k kVar2 = this.f74201h;
                int iW1 = z2 ? kVar2.W1(iMProductWithAnalytics.getItem().getVariations().get(0).getItemId(), iMProductWithAnalytics.getItem().getVariations().get(0).getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : kVar2.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                AnalyticsData analyticsDataA = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                GenericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$1 genericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$1 = new GenericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$1(2, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$2 genericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$2 = new GenericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                in.swiggy.android.widget.instamart.item.kit.b bVar = new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering);
                in.swiggy.android.commonsui.exoplayerpool.c cVar = aVar2.s;
                in.swiggy.android.imCart.y yVar = aVar2.u;
                boolean zM = m();
                boolean zL = l();
                in.swiggy.android.listingkit.interfaces.k kVar3 = aVar2.y;
                in.swiggy.android.listingkit.handlers.c cVarA = aVar2.a();
                GenericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$3 genericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$3 = new GenericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0);
                boolean zK = k();
                boolean zH = h();
                in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = this.o;
                k2Var = new k2(iMProductWithAnalytics, analyticsDataA, genericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$1, genericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$2, this.f74200g, this.f74201h, iW1, this.f74196c, aVar3, this.f74198e, this.f74195a, businessLine, bVar, this.f74205l, aVar, cVar, widgetVariant9, yVar, kVar3, cVarA, genericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$3, observableInt, aVar4, zM, z2, zL, zK, zH, this.p, z ? com.google.android.play.core.appupdate.b.Q(i().f74449a, ((in.swiggy.android.commons.utils.contextservice.b) aVar4.b).f31949a) : 0, com.google.android.play.core.appupdate.b.Q(i().b, ((in.swiggy.android.commons.utils.contextservice.b) aVar2.b).f31949a), c(businessLine));
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case 3:
                f0Var = this;
                dVarF = f0Var.e(iMProductWithAnalytics, i2, businessLine, aVar, observableInt, false);
                break;
            case 4:
                boolean z3 = iMProductWithAnalytics.getItem().getVariations().size() == 1;
                Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
                int iW2 = variation != null ? kVar.W1(variation.getItemId(), variation.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0;
                AnalyticsData analyticsDataA2 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                in.swiggy.android.analytics.interfaces.a aVar5 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                k2Var = new k1(iMProductWithAnalytics, analyticsDataA2, this.f74201h, iW2, this.f74196c, aVar5, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar, aVar2.s, aVar2.u, aVar2.y, aVar2.a(), new GenericInstamartItemViewModelFactory$createOpenCollectionV4Lite$1(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, this.o, z3, k(), h());
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case 5:
                Variation variation2 = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
                int iW3 = variation2 != null ? kVar.W1(variation2.getItemId(), variation2.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0;
                AnalyticsData analyticsDataA3 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                in.swiggy.android.analytics.interfaces.a aVar6 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                in.swiggy.android.widget.instamart.item.kit.b bVar2 = new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering);
                in.swiggy.android.commonsui.exoplayerpool.c cVar2 = aVar2.s;
                in.swiggy.android.discovery.usecases.i1 i1Var = aVar2.v;
                in.swiggy.android.listingkit.interfaces.k kVar4 = aVar2.y;
                in.swiggy.android.listingkit.handlers.c cVarA2 = aVar2.a();
                GenericInstamartItemViewModelFactory$createItemPassPriceFirst$1 genericInstamartItemViewModelFactory$createItemPassPriceFirst$1 = new GenericInstamartItemViewModelFactory$createItemPassPriceFirst$1(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0);
                boolean zK2 = k();
                boolean zH2 = h();
                in.swiggy.android.widget.instamart.item.dependencies.a aVar7 = this.o;
                k2Var = new l0(iMProductWithAnalytics, analyticsDataA3, this.f74200g, this.f74201h, iW3, this.f74196c, aVar6, this.f74198e, this.f74195a, businessLine, bVar2, this.f74205l, aVar, cVar2, i1Var, kVar4, cVarA2, genericInstamartItemViewModelFactory$createItemPassPriceFirst$1, observableInt, aVar7, zK2, zH2, z ? com.google.android.play.core.appupdate.b.Q(i().f74449a, ((in.swiggy.android.commons.utils.contextservice.b) aVar7.b).f31949a) : 0, com.google.android.play.core.appupdate.b.Q(i().b, ((in.swiggy.android.commons.utils.contextservice.b) aVar2.b).f31949a));
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case 6:
                f0Var = this;
                dVarF = f0Var.d(iMProductWithAnalytics, i2, businessLine, aVar, observableInt, false);
                break;
            case 7:
                dVarF = d(iMProductWithAnalytics, i2, businessLine, aVar, observableInt, true);
                break;
            case 8:
                AnalyticsData analyticsDataA4 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                GenericInstamartItemViewModelFactory$createOpenCollection$1 genericInstamartItemViewModelFactory$createOpenCollection$1 = new GenericInstamartItemViewModelFactory$createOpenCollection$1(1, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createOpenCollection$2 genericInstamartItemViewModelFactory$createOpenCollection$2 = new GenericInstamartItemViewModelFactory$createOpenCollection$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                int iA3 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                in.swiggy.android.analytics.interfaces.a aVar8 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                k2Var = new w1(iMProductWithAnalytics, analyticsDataA4, genericInstamartItemViewModelFactory$createOpenCollection$1, genericInstamartItemViewModelFactory$createOpenCollection$2, kVar, iA3, this.f74196c, aVar8, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, new GenericInstamartItemViewModelFactory$createOpenCollection$3(1, this, f0.class, "onBrandOffersClick", "onBrandOffersClick(Lin/swiggy/android/instamart_base/product/InstamartProduct;)V", 0), aVar, null, aVar2.s, aVar2.u, aVar2.y, new GenericInstamartItemViewModelFactory$createOpenCollection$4(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, k(), h(), this.o, 6422528);
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case 9:
                IFeatureFlags iFeatureFlags = aVar2.f74126d;
                dagger.a aVar9 = aVar2.q;
                in.swiggy.android.imCart.y yVar2 = aVar2.u;
                in.swiggy.android.widget.instamart.item.kit.analytics.a aVar10 = aVar2.r;
                String value3 = iFeatureFlags.getValue("enable_oic_v3_for_ygti");
                if (value3 == null) {
                    value3 = "true";
                }
                if (com.facebook.appevents.j.O(value3, com.facebook.appevents.j.O("enable_oic_v3_for_ygti", false))) {
                    int i4 = iN + 48;
                    if (map == null || (widgetVariant2 = (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.widget.instamart.item.kit.marker.b.class))) == null) {
                        widgetVariant2 = WidgetVariant.DEFAULT;
                    }
                    WidgetVariant widgetVariant10 = widgetVariant2;
                    AnalyticsData analyticsDataA5 = aVar10.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                    GenericInstamartItemViewModelFactory$createXSmallOpenCollectionV3$1 genericInstamartItemViewModelFactory$createXSmallOpenCollectionV3$1 = new GenericInstamartItemViewModelFactory$createXSmallOpenCollectionV3$1(2, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                    GenericInstamartItemViewModelFactory$createXSmallOpenCollectionV3$2 genericInstamartItemViewModelFactory$createXSmallOpenCollectionV3$2 = new GenericInstamartItemViewModelFactory$createXSmallOpenCollectionV3$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                    int iA4 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                    in.swiggy.android.analytics.interfaces.a aVar11 = aVar2.p;
                    if (gridItemOrdering == null) {
                        gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                    }
                    k2Var = new x1(iMProductWithAnalytics, analyticsDataA5, genericInstamartItemViewModelFactory$createXSmallOpenCollectionV3$1, genericInstamartItemViewModelFactory$createXSmallOpenCollectionV3$2, this.f74200g, kVar, iA4, i4, aVar11, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar, aVar2.s, widgetVariant10, yVar2, aVar2.y, aVar2.a(), new GenericInstamartItemViewModelFactory$createXSmallOpenCollectionV3$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, ((Boolean) lazy.getF87262a()).booleanValue(), k(), h(), this.o);
                    k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar9.get()).a().f53999a;
                } else {
                    AnalyticsData analyticsDataA6 = aVar10.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                    GenericInstamartItemViewModelFactory$createYGTI$1 genericInstamartItemViewModelFactory$createYGTI$1 = new GenericInstamartItemViewModelFactory$createYGTI$1(1, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                    GenericInstamartItemViewModelFactory$createYGTI$2 genericInstamartItemViewModelFactory$createYGTI$2 = new GenericInstamartItemViewModelFactory$createYGTI$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                    int iA5 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                    in.swiggy.android.analytics.interfaces.a aVar12 = aVar2.p;
                    if (gridItemOrdering == null) {
                        gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                    }
                    k2Var = new q2(iMProductWithAnalytics, analyticsDataA6, genericInstamartItemViewModelFactory$createYGTI$1, genericInstamartItemViewModelFactory$createYGTI$2, kVar, iA5, this.f74196c, aVar12, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, yVar2, aVar2.y, new GenericInstamartItemViewModelFactory$createYGTI$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, k(), h(), this.o);
                    k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar9.get()).a().f53999a;
                }
                dVarF = k2Var;
                break;
            case 10:
                int i5 = iN + 48;
                if (map == null || (widgetVariant3 = (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.widget.instamart.item.kit.marker.b.class))) == null) {
                    widgetVariant3 = WidgetVariant.DEFAULT;
                }
                WidgetVariant widgetVariant11 = widgetVariant3;
                AnalyticsData analyticsDataA7 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                GenericInstamartItemViewModelFactory$createOpenCollectionV3CrossSell$1 genericInstamartItemViewModelFactory$createOpenCollectionV3CrossSell$1 = new GenericInstamartItemViewModelFactory$createOpenCollectionV3CrossSell$1(2, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                androidx.compose.animation.graphics.res.e eVar = new androidx.compose.animation.graphics.res.e(14);
                in.swiggy.android.widget.grid.open.item.v4.compose.a aVar13 = new in.swiggy.android.widget.grid.open.item.v4.compose.a(2);
                int iA6 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                in.swiggy.android.analytics.interfaces.a aVar14 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                k2Var = new d1(iMProductWithAnalytics, analyticsDataA7, genericInstamartItemViewModelFactory$createOpenCollectionV3CrossSell$1, eVar, aVar13, kVar, iA6, i5, aVar14, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar2.s, widgetVariant11, aVar2.u, aVar2.y, new GenericInstamartItemViewModelFactory$createOpenCollectionV3CrossSell$4(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, k(), h(), this.o);
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case 11:
                AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
                GenericInstamartItemViewModelFactory$createYGTIV2$1 genericInstamartItemViewModelFactory$createYGTIV2$1 = new GenericInstamartItemViewModelFactory$createYGTIV2$1(1, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createYGTIV2$2 genericInstamartItemViewModelFactory$createYGTIV2$2 = new GenericInstamartItemViewModelFactory$createYGTIV2$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                int iA7 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                in.swiggy.android.analytics.interfaces.a aVar15 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                k2Var = new p2(iMProductWithAnalytics, analyticsData, genericInstamartItemViewModelFactory$createYGTIV2$1, genericInstamartItemViewModelFactory$createYGTIV2$2, kVar, iA7, this.f74196c, aVar15, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar2.u, aVar2.y, new GenericInstamartItemViewModelFactory$createYGTIV2$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, k(), h(), this.o);
                dVarF = k2Var;
                break;
            case 12:
                if (map == null || (widgetVariant4 = (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.widget.instamart.item.kit.marker.a.class))) == null) {
                    widgetVariant4 = WidgetVariant.DEFAULT;
                }
                WidgetVariant widgetVariant12 = widgetVariant4;
                if (widgetVariant12 == WidgetVariant.VARIANT_SPLIT_CARD_ITEM) {
                    iN -= aVar2.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_33dp);
                }
                int i6 = iN;
                IFeatureFlags iFeatureFlags2 = aVar2.f74126d;
                iFeatureFlags2.getClass();
                String value4 = iFeatureFlags2.getValue("filters_and_badges_enhancements");
                boolean z4 = value4 != null && com.facebook.appevents.j.O(value4, false) && (value = iFeatureFlags2.getValue("android_filters_and_badges_enhancements_enabled")) != null && com.facebook.appevents.j.O(value, false);
                AnalyticsData analyticsDataA8 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                GenericInstamartItemViewModelFactory$createFullWidthOpenCollectionV3$1 genericInstamartItemViewModelFactory$createFullWidthOpenCollectionV3$1 = new GenericInstamartItemViewModelFactory$createFullWidthOpenCollectionV3$1(2, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createFullWidthOpenCollectionV3$2 genericInstamartItemViewModelFactory$createFullWidthOpenCollectionV3$2 = new GenericInstamartItemViewModelFactory$createFullWidthOpenCollectionV3$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                int iA8 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                in.swiggy.android.analytics.interfaces.a aVar16 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                k2Var = new a1(iMProductWithAnalytics, analyticsDataA8, genericInstamartItemViewModelFactory$createFullWidthOpenCollectionV3$1, genericInstamartItemViewModelFactory$createFullWidthOpenCollectionV3$2, this.f74200g, kVar, iA8, i6, aVar16, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar, aVar2.s, widgetVariant12, aVar2.u, m(), aVar2.y, aVar2.a(), new GenericInstamartItemViewModelFactory$createFullWidthOpenCollectionV3$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, z4, ((Boolean) lazy.getF87262a()).booleanValue(), k(), h(), this.o);
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case 13:
            case 14:
                AnalyticsData analyticsDataA9 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                if (analyticsDataA9 == null) {
                    f0Var2 = this;
                    analyticsDataA9 = f0Var2.g(str, iMProductWithAnalytics.getItem());
                } else {
                    f0Var2 = this;
                }
                AnalyticsData analyticsData2 = analyticsDataA9;
                GenericInstamartItemViewModelFactory$createFullWidthHorizontalItem$1 genericInstamartItemViewModelFactory$createFullWidthHorizontalItem$1 = new GenericInstamartItemViewModelFactory$createFullWidthHorizontalItem$1(1, f0Var2, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createFullWidthHorizontalItem$2 genericInstamartItemViewModelFactory$createFullWidthHorizontalItem$2 = new GenericInstamartItemViewModelFactory$createFullWidthHorizontalItem$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                int iA9 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                in.swiggy.android.analytics.interfaces.a aVar17 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                in.swiggy.android.widget.instamart.item.kit.b bVar3 = new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering);
                GenericInstamartItemViewModelFactory$createFullWidthHorizontalItem$3 genericInstamartItemViewModelFactory$createFullWidthHorizontalItem$3 = new GenericInstamartItemViewModelFactory$createFullWidthHorizontalItem$3(1, this, f0.class, "onBrandOffersClick", "onBrandOffersClick(Lin/swiggy/android/instamart_base/product/InstamartProduct;)V", 0);
                in.swiggy.android.commonsui.exoplayerpool.c cVar3 = aVar2.s;
                in.swiggy.android.imCart.y yVar3 = aVar2.u;
                in.swiggy.android.listingkit.interfaces.k kVar5 = aVar2.y;
                GenericInstamartItemViewModelFactory$createFullWidthHorizontalItem$4 genericInstamartItemViewModelFactory$createFullWidthHorizontalItem$4 = new GenericInstamartItemViewModelFactory$createFullWidthHorizontalItem$4(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0);
                boolean zK3 = k();
                if (map == null || (widgetVariant5 = (WidgetVariant) map.get(kotlin.jvm.internal.q.a(c0.class))) == null) {
                    widgetVariant5 = WidgetVariant.DEFAULT;
                }
                k2Var = new c0(iMProductWithAnalytics, analyticsData2, genericInstamartItemViewModelFactory$createFullWidthHorizontalItem$1, genericInstamartItemViewModelFactory$createFullWidthHorizontalItem$2, kVar, iA9, this.f74196c, aVar17, this.f74198e, this.f74195a, businessLine, bVar3, genericInstamartItemViewModelFactory$createFullWidthHorizontalItem$3, aVar, cVar3, yVar3, kVar5, genericInstamartItemViewModelFactory$createFullWidthHorizontalItem$4, observableInt, zK3, widgetVariant5, h(), this.o, this.q);
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case 15:
                AnalyticsData analyticsDataA10 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                if (analyticsDataA10 == null) {
                    f0Var3 = this;
                    analyticsDataA10 = f0Var3.g(str, iMProductWithAnalytics.getItem());
                } else {
                    f0Var3 = this;
                }
                AnalyticsData analyticsData3 = analyticsDataA10;
                GenericInstamartItemViewModelFactory$createThreeColumnCardItem$1 genericInstamartItemViewModelFactory$createThreeColumnCardItem$1 = new GenericInstamartItemViewModelFactory$createThreeColumnCardItem$1(1, f0Var3, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createThreeColumnCardItem$2 genericInstamartItemViewModelFactory$createThreeColumnCardItem$2 = new GenericInstamartItemViewModelFactory$createThreeColumnCardItem$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                int iA10 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                in.swiggy.android.analytics.interfaces.a aVar18 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                k2Var = new l2(iMProductWithAnalytics, analyticsData3, genericInstamartItemViewModelFactory$createThreeColumnCardItem$1, genericInstamartItemViewModelFactory$createThreeColumnCardItem$2, kVar, iA10, aVar18, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar2.u, aVar2.y, new GenericInstamartItemViewModelFactory$createThreeColumnCardItem$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, k(), h(), this.o);
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case 16:
                AnalyticsData analyticsDataA11 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                GenericInstamartItemViewModelFactory$createOpenCollectionHorizontal$1 genericInstamartItemViewModelFactory$createOpenCollectionHorizontal$1 = new GenericInstamartItemViewModelFactory$createOpenCollectionHorizontal$1(1, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createOpenCollectionHorizontal$2 genericInstamartItemViewModelFactory$createOpenCollectionHorizontal$2 = new GenericInstamartItemViewModelFactory$createOpenCollectionHorizontal$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                int iA11 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                in.swiggy.android.analytics.interfaces.a aVar19 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                k2Var = new g0(iMProductWithAnalytics, analyticsDataA11, genericInstamartItemViewModelFactory$createOpenCollectionHorizontal$1, genericInstamartItemViewModelFactory$createOpenCollectionHorizontal$2, kVar, iA11, this.f74196c, aVar19, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar, aVar2.s, aVar2.u, aVar2.y, new GenericInstamartItemViewModelFactory$createOpenCollectionHorizontal$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, k(), h(), this.o);
                k2Var.x = "";
                dVarF = k2Var;
                break;
            case 17:
                in.swiggy.android.widget.grid.meals.view.di.a aVar20 = Intrinsics.e(str, "store-menu-instamart") ? in.swiggy.dls.im.componentkit.items.y.f84199e : in.swiggy.dls.im.componentkit.items.x.f84194e;
                if (map == null || (widgetVariant6 = (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.widget.instamart.item.kit.marker.b.class))) == null) {
                    widgetVariant6 = WidgetVariant.DEFAULT;
                }
                WidgetVariant widgetVariant13 = widgetVariant6;
                boolean z5 = (map != null ? (WidgetVariant) map.get(kotlin.jvm.internal.q.a(Variation.class)) : null) == WidgetVariant.VARIANT_INSTAMART_SPIN_COLLECTION_ITEM && iMProductWithAnalytics.getItem().getVariations().size() == 1 && n();
                IFeatureFlags iFeatureFlags3 = aVar2.f74126d;
                iFeatureFlags3.getClass();
                String value5 = iFeatureFlags3.getValue("filters_and_badges_enhancements");
                boolean z6 = value5 != null && com.facebook.appevents.j.O(value5, false) && (value2 = iFeatureFlags3.getValue("android_filters_and_badges_enhancements_enabled")) != null && com.facebook.appevents.j.O(value2, false);
                AnalyticsData analyticsDataA12 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                GenericInstamartItemViewModelFactory$createOpenCollectionV3$1 genericInstamartItemViewModelFactory$createOpenCollectionV3$1 = new GenericInstamartItemViewModelFactory$createOpenCollectionV3$1(2, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createOpenCollectionV3$2 genericInstamartItemViewModelFactory$createOpenCollectionV3$2 = new GenericInstamartItemViewModelFactory$createOpenCollectionV3$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                in.swiggy.android.imCart.listeners.k kVar6 = this.f74201h;
                int iW4 = z5 ? kVar6.W1(iMProductWithAnalytics.getItem().getVariations().get(0).getItemId(), iMProductWithAnalytics.getItem().getVariations().get(0).getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : kVar6.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                in.swiggy.android.analytics.interfaces.a aVar21 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                k2Var = new h1(iMProductWithAnalytics, analyticsDataA12, genericInstamartItemViewModelFactory$createOpenCollectionV3$1, genericInstamartItemViewModelFactory$createOpenCollectionV3$2, this.f74200g, kVar6, iW4, this.f74196c, aVar21, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar, aVar2.s, widgetVariant13, aVar2.u, aVar2.y, m(), z5, aVar20, aVar2.a(), new GenericInstamartItemViewModelFactory$createOpenCollectionV3$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, z6, ((Boolean) lazy.getF87262a()).booleanValue(), k(), h(), this.o);
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case 18:
                AnalyticsData analyticsDataA13 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                GenericInstamartItemViewModelFactory$createFestiveYGTI$1 genericInstamartItemViewModelFactory$createFestiveYGTI$1 = new GenericInstamartItemViewModelFactory$createFestiveYGTI$1(1, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createFestiveYGTI$2 genericInstamartItemViewModelFactory$createFestiveYGTI$2 = new GenericInstamartItemViewModelFactory$createFestiveYGTI$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                int iA12 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                in.swiggy.android.analytics.interfaces.a aVar22 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                k2Var = new u(iMProductWithAnalytics, analyticsDataA13, genericInstamartItemViewModelFactory$createFestiveYGTI$1, genericInstamartItemViewModelFactory$createFestiveYGTI$2, kVar, iA12, this.f74196c, aVar22, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar2.u, aVar2.y, new GenericInstamartItemViewModelFactory$createFestiveYGTI$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), c(businessLine), observableInt, k(), h(), this.o);
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                AnalyticsData analyticsDataA14 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                GenericInstamartItemViewModelFactory$createFestiveYGTIV2PriceFirst$1 genericInstamartItemViewModelFactory$createFestiveYGTIV2PriceFirst$1 = new GenericInstamartItemViewModelFactory$createFestiveYGTIV2PriceFirst$1(1, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createFestiveYGTIV2PriceFirst$2 genericInstamartItemViewModelFactory$createFestiveYGTIV2PriceFirst$2 = new GenericInstamartItemViewModelFactory$createFestiveYGTIV2PriceFirst$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                int iA13 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                in.swiggy.android.analytics.interfaces.a aVar23 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                k2Var = new z(iMProductWithAnalytics, analyticsDataA14, genericInstamartItemViewModelFactory$createFestiveYGTIV2PriceFirst$1, genericInstamartItemViewModelFactory$createFestiveYGTIV2PriceFirst$2, kVar, iA13, this.f74196c, aVar23, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar2.u, aVar2.y, new GenericInstamartItemViewModelFactory$createFestiveYGTIV2PriceFirst$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), c(businessLine), observableInt, l(), k(), h(), this.o);
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case 20:
                AnalyticsData analyticsDataA15 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                GenericInstamartItemViewModelFactory$createFestiveYGTIV2$1 genericInstamartItemViewModelFactory$createFestiveYGTIV2$1 = new GenericInstamartItemViewModelFactory$createFestiveYGTIV2$1(1, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createFestiveYGTIV2$2 genericInstamartItemViewModelFactory$createFestiveYGTIV2$2 = new GenericInstamartItemViewModelFactory$createFestiveYGTIV2$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                int iA14 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
                in.swiggy.android.analytics.interfaces.a aVar24 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                k2Var = new x(iMProductWithAnalytics, analyticsDataA15, genericInstamartItemViewModelFactory$createFestiveYGTIV2$1, genericInstamartItemViewModelFactory$createFestiveYGTIV2$2, kVar, iA14, this.f74196c, aVar24, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar2.u, aVar2.y, new GenericInstamartItemViewModelFactory$createFestiveYGTIV2$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), c(businessLine), observableInt, l(), k(), h(), this.o);
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case 21:
            case 22:
            case 23:
            case 24:
                if (map == null || (widgetVariant7 = (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.widget.instamart.item.kit.marker.b.class))) == null) {
                    widgetVariant7 = WidgetVariant.DEFAULT;
                }
                WidgetVariant widgetVariant14 = widgetVariant7;
                AnalyticsData analyticsDataA16 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                GenericInstamartItemViewModelFactory$createStealDealItemCollectionV3$1 genericInstamartItemViewModelFactory$createStealDealItemCollectionV3$1 = new GenericInstamartItemViewModelFactory$createStealDealItemCollectionV3$1(2, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createStealDealItemCollectionV3$2 genericInstamartItemViewModelFactory$createStealDealItemCollectionV3$2 = new GenericInstamartItemViewModelFactory$createStealDealItemCollectionV3$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                int iA15 = kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.STEAL_DEAL);
                in.swiggy.android.analytics.interfaces.a aVar25 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                k2Var = new h2(iMProductWithAnalytics, analyticsDataA16, genericInstamartItemViewModelFactory$createStealDealItemCollectionV3$1, genericInstamartItemViewModelFactory$createStealDealItemCollectionV3$2, this.f74200g, kVar, iA15, this.f74196c, aVar25, this.f74198e, this.f74195a, businessLine, new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering), this.f74205l, aVar, aVar2.s, widgetVariant14, aVar2.u, aVar2.y, aVar2.a(), new GenericInstamartItemViewModelFactory$createStealDealItemCollectionV3$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, aVar2.w, k(), h(), this.o, this.b);
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            case 25:
            case 26:
                dVarF = e(iMProductWithAnalytics, i2, businessLine, aVar, observableInt, true);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (map == null || (widgetVariant8 = (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.widget.instamart.item.kit.marker.b.class))) == null) {
                    widgetVariant8 = WidgetVariant.DEFAULT;
                }
                WidgetVariant widgetVariant15 = widgetVariant8;
                boolean z7 = (map != null ? (WidgetVariant) map.get(kotlin.jvm.internal.q.a(Variation.class)) : null) == WidgetVariant.VARIANT_INSTAMART_SPIN_COLLECTION_ITEM && iMProductWithAnalytics.getItem().getVariations().size() == 1 && n();
                int iW5 = z7 ? kVar.W1(iMProductWithAnalytics.getItem().getVariations().get(0).getItemId(), iMProductWithAnalytics.getItem().getVariations().get(0).getSpinId(), ItemType.BXGY_FREEBIE) : kVar.A3(iMProductWithAnalytics.getItem().getProductId(), ItemType.BXGY_FREEBIE);
                AnalyticsData analyticsDataA17 = aVar2.r.a(iMProductWithAnalytics, function0 != null ? (ArrayList) function0.invoke() : null);
                GenericInstamartItemViewModelFactory$createBxGyFreebie$1 genericInstamartItemViewModelFactory$createBxGyFreebie$1 = new GenericInstamartItemViewModelFactory$createBxGyFreebie$1(2, this, f0.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Z)V", 0);
                GenericInstamartItemViewModelFactory$createBxGyFreebie$2 genericInstamartItemViewModelFactory$createBxGyFreebie$2 = new GenericInstamartItemViewModelFactory$createBxGyFreebie$2(4, this, f0.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
                in.swiggy.android.analytics.interfaces.a aVar26 = aVar2.p;
                if (gridItemOrdering == null) {
                    gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                in.swiggy.android.widget.instamart.item.kit.b bVar4 = new in.swiggy.android.widget.instamart.item.kit.b(this.f74202i, this.f74203j, i2, this.f74197d, gridItemOrdering);
                in.swiggy.android.commonsui.exoplayerpool.c cVar4 = aVar2.s;
                in.swiggy.android.imCart.y yVar4 = aVar2.u;
                in.swiggy.android.imCart.u uVar = aVar2.x;
                boolean zM2 = m();
                boolean zL2 = l();
                in.swiggy.android.listingkit.interfaces.k kVar7 = aVar2.y;
                in.swiggy.android.listingkit.handlers.c cVarA3 = aVar2.a();
                GenericInstamartItemViewModelFactory$createBxGyFreebie$3 genericInstamartItemViewModelFactory$createBxGyFreebie$3 = new GenericInstamartItemViewModelFactory$createBxGyFreebie$3(1, this, f0.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0);
                boolean zK4 = k();
                boolean zH3 = h();
                in.swiggy.android.widget.instamart.item.dependencies.a aVar27 = this.o;
                k2Var = new h(iMProductWithAnalytics, analyticsDataA17, genericInstamartItemViewModelFactory$createBxGyFreebie$1, genericInstamartItemViewModelFactory$createBxGyFreebie$2, this.f74200g, this.f74201h, iW5, this.f74196c, aVar26, this.f74198e, this.f74195a, businessLine, bVar4, this.f74205l, aVar, cVar4, widgetVariant15, yVar4, uVar, kVar7, cVarA3, genericInstamartItemViewModelFactory$createBxGyFreebie$3, observableInt, aVar27, zM2, z7, zL2, zK4, zH3, this.p, z ? com.google.android.play.core.appupdate.b.Q(i().f74449a, ((in.swiggy.android.commons.utils.contextservice.b) aVar27.b).f31949a) : 0, com.google.android.play.core.appupdate.b.Q(i().b, ((in.swiggy.android.commons.utils.contextservice.b) aVar2.b).f31949a));
                k2Var.x = ((in.swiggy.android.instamart.repository.g) aVar2.q.get()).a().f53999a;
                dVarF = k2Var;
                break;
            default:
                dVarF = e(iMProductWithAnalytics, i2, businessLine, aVar, observableInt, false);
                break;
        }
        w1 w1Var = dVarF instanceof w1 ? (w1) dVarF : null;
        if (w1Var != null) {
            i0 i0Var = (i0) this.r.getF87262a();
            i0Var.getClass();
            w1Var.S = i0Var;
        }
        return dVarF;
    }

    public final boolean k() {
        return ((Boolean) this.z.getF87262a()).booleanValue();
    }

    public final boolean l() {
        return ((Boolean) this.x.getF87262a()).booleanValue();
    }

    public final boolean m() {
        return Intrinsics.e(this.f74198e, "store-menu-reorder-instamart");
    }

    public final boolean n() {
        return ((Boolean) this.v.getF87262a()).booleanValue();
    }

    public final void o(IMProductWithAnalytics iMProductWithAnalytics, ArrayList arrayList, List list, int i2) {
        in.swiggy.dls.componentkit.tabs.b bVar;
        iMProductWithAnalytics.getClass();
        list.getClass();
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.o;
        boolean pdp = ((in.swiggy.android.discovery.datamanager.c) aVar.t).p().getPdp();
        kotlin.jvm.functions.d dVar = this.f74199f;
        if (!pdp) {
            String productId = iMProductWithAnalytics.getItem().getProductId();
            productId.getClass();
            dVar.invoke("OPEN_PDP", null, kotlin.collections.p0.e(new Pair("INSTAMART_PRODUCT_ID", productId)), arrayList);
            return;
        }
        in.swiggy.android.instamart.utils.e eVar = (in.swiggy.android.instamart.utils.e) this.t.getF87262a();
        if (eVar == null || (bVar = (in.swiggy.dls.componentkit.tabs.b) eVar.f54190c.getF87262a()) == null || !bVar.a()) {
            Boolean bool = (Boolean) this.y.getF87262a();
            bool.getClass();
            HashMap mapE = kotlin.collections.p0.e(new Pair("is_low_end_device", bool));
            boolean zBooleanValue = ((Boolean) this.s.getF87262a()).booleanValue();
            Map mapC = this.f74195a;
            if (!zBooleanValue) {
                if (mapC == null) {
                    mapC = kotlin.collections.p0.c();
                }
                Map mapC2 = mapC instanceof HashMap ? (HashMap) mapC : null;
                InstamartCtaType instamartCtaType = ((Boolean) this.u.getF87262a()).booleanValue() ? InstamartCtaType.IM_PDP_V2 : InstamartCtaType.OPEN_QUICK_OVERLAY;
                mapE.put("is_full_screen_pdp", Boolean.FALSE);
                aVar.z.a("im_pdp_opened", mapE);
                String strName = instamartCtaType.name();
                Pair pair = new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics);
                Pair pair2 = new Pair("INSTAMART_PRODUCT_POSITION", Integer.valueOf(i2));
                if (mapC2 == null) {
                    mapC2 = kotlin.collections.p0.c();
                }
                dVar.invoke(strName, null, kotlin.collections.p0.e(pair, pair2, new Pair("INSTAMART_EXTRA_ANALYTICS_DATA", mapC2), new Pair("QUICK_OVERLAY_SHARED_VIEWS", list)), arrayList);
                return;
            }
            mapE.put("is_full_screen_pdp", Boolean.TRUE);
            aVar.z.a("im_pdp_opened", mapE);
            Pair pair3 = new Pair("INSTAMART_PRODUCT_ID", iMProductWithAnalytics.getItem().getProductId());
            if (mapC == null) {
                mapC = kotlin.collections.p0.c();
            }
            Pair pair4 = new Pair("INSTAMART_EXTRA_ANALYTICS_DATA", mapC);
            String frontSpinId = iMProductWithAnalytics.getFrontSpinId();
            if (frontSpinId == null) {
                frontSpinId = "";
            }
            HashMap mapE2 = kotlin.collections.p0.e(pair3, pair4, new Pair("INSTAMART_SPIN_ID", frontSpinId), new Pair("INSTAMART_IS_IN_STOCK", Boolean.valueOf(iMProductWithAnalytics.getItem().getInStock())));
            String parentProductId = iMProductWithAnalytics.getItem().getParentProductId();
            if (parentProductId != null) {
                mapE2.put("INSTAMART_PARENT_PRODUCT_ID", parentProductId);
            }
            dVar.invoke("OPEN_PDP", null, mapE2, arrayList);
        }
    }

    public final void p(IMProductWithAnalytics iMProductWithAnalytics, boolean z) {
        ArrayList arrayListX;
        Map<String, String> mapC;
        PrebookInfo prebookInfo;
        Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
        boolean z2 = false;
        boolean showHalfCard = (variation == null || (prebookInfo = variation.getPrebookInfo()) == null) ? false : prebookInfo.getShowHalfCard();
        Pair pair = new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics);
        Pair pair2 = new Pair("INSTAMART_SHOW_CROSS_SELL", Boolean.valueOf(z));
        if (l() && !showHalfCard) {
            z2 = true;
        }
        HashMap mapE = kotlin.collections.p0.e(pair, pair2, new Pair("INSTAMART_SHOW_MULTI_VARIANT_HC", Boolean.valueOf(z2)));
        BusinessLine businessLine = BusinessLine.Instamart;
        AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        AnalyticsData analyticsData2 = iMProductWithAnalytics.getAnalyticsData();
        String screenName = analyticsData2 != null ? analyticsData2.getScreenName() : null;
        businessLine.getClass();
        if (extraData != null) {
            HashMap mapR = androidx.appcompat.widget.a1.r(extraData);
            if (screenName != null) {
                mapR.put("screenName", screenName);
            }
            arrayListX = in.swiggy.android.dagger.n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
            mapR.remove("storeId");
            arrayListX.add(mapR);
        } else {
            arrayListX = null;
        }
        Map mapC2 = this.f74195a;
        if (mapC2 != null) {
            mapE.putAll(mapC2);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (mapC2 == null) {
            mapC2 = kotlin.collections.p0.c();
        }
        linkedHashMap.putAll(mapC2);
        AnalyticsData analyticsData3 = iMProductWithAnalytics.getAnalyticsData();
        if (analyticsData3 == null || (mapC = analyticsData3.getExtraData()) == null) {
            mapC = kotlin.collections.p0.c();
        }
        linkedHashMap.putAll(mapC);
        mapE.put("variantParentWidgetData", linkedHashMap);
        this.f74199f.invoke("OPEN_VARIANT_SELECTION", null, mapE, arrayListX);
    }

    public /* synthetic */ f0(Map map, ItemWidgetType itemWidgetType, int i2, int i3, int i4, String str, String str2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i5, int i6, GridItemOrdering gridItemOrdering, Function0 function0, HashMap map2, in.swiggy.android.widget.instamart.item.dependencies.a aVar, boolean z) {
        this(map, itemWidgetType, i2, i3, i4, str, str2, dVar, function1, kVar, i5, i6, gridItemOrdering, function0, map2, null, aVar, ThemeType.THEME_TYPE_LIGHT, z);
    }
}
