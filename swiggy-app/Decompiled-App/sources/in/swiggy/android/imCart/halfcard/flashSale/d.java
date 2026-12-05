package in.swiggy.android.imCart.halfcard.flashSale;

import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.SpannedString;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.imCart.l0;
import in.swiggy.android.imCart.p0;
import in.swiggy.android.instamart_base.product.ViewStyling;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlin.text.x;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.n;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a {
    public static final /* synthetic */ k[] v;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f52350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f52351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f52352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f52353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IFeatureFlags f52354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f52355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f52356j;
    public final Lazy n;
    public final j0 r;
    public final d0 s;
    public final kotlinx.coroutines.channels.b t;
    public final kotlinx.coroutines.flow.b u;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f52357k = new in.swiggy.android.commonapp.navigator.e(28);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f52358l = new ObservableField(SpannedString.valueOf(""));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f52359m = new ObservableField();
    public final ObservableField o = new ObservableField();
    public final ObservableField p = new ObservableField();
    public final ObservableField q = new ObservableField();

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(d.class, "bundle", "getBundle()Landroid/os/Bundle;", 0);
        q.f87457a.getClass();
        v = new k[]{mutablePropertyReference1Impl};
    }

    public d() {
        final int i2 = 0;
        this.f52355i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.halfcard.flashSale.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        j jVar = dVar.f52352f;
                        if (jVar != null) {
                            return j.b(jVar, false, null, null, false, false, 511);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        i iVar = dVar.f52353g;
                        if (iVar != null) {
                            return i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        k[] kVarArr = d.v;
                        return (dVar.S3() == HalfCardType.QUANTITY_THRESHOLD || dVar.S3() == HalfCardType.SALE_PRICE || dVar.S3() == HalfCardType.PASS_CONFIG) ? dVar.U3().f(in.swiggy.dls.componentkit.f.item_pass_coupon) : dVar.U3().f(l0.im_ck_instarush_badge);
                }
            }
        });
        final int i3 = 1;
        this.f52356j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.halfcard.flashSale.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        j jVar = dVar.f52352f;
                        if (jVar != null) {
                            return j.b(jVar, false, null, null, false, false, 511);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        i iVar = dVar.f52353g;
                        if (iVar != null) {
                            return i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        k[] kVarArr = d.v;
                        return (dVar.S3() == HalfCardType.QUANTITY_THRESHOLD || dVar.S3() == HalfCardType.SALE_PRICE || dVar.S3() == HalfCardType.PASS_CONFIG) ? dVar.U3().f(in.swiggy.dls.componentkit.f.item_pass_coupon) : dVar.U3().f(l0.im_ck_instarush_badge);
                }
            }
        });
        final int i4 = 2;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.halfcard.flashSale.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        j jVar = dVar.f52352f;
                        if (jVar != null) {
                            return j.b(jVar, false, null, null, false, false, 511);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        i iVar = dVar.f52353g;
                        if (iVar != null) {
                            return i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        k[] kVarArr = d.v;
                        return (dVar.S3() == HalfCardType.QUANTITY_THRESHOLD || dVar.S3() == HalfCardType.SALE_PRICE || dVar.S3() == HalfCardType.PASS_CONFIG) ? dVar.U3().f(in.swiggy.dls.componentkit.f.item_pass_coupon) : dVar.U3().f(l0.im_ck_instarush_badge);
                }
            }
        });
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.r = j0VarB;
        this.s = kotlinx.coroutines.flow.i.c(j0VarB);
        kotlinx.coroutines.channels.b bVarA = l.a(0, 7, null);
        this.t = bVarA;
        this.u = kotlinx.coroutines.flow.i.r(bVarA);
    }

    public final Bundle R3() {
        return (Bundle) this.f52357k.getValue(this, v[0]);
    }

    public final HalfCardType S3() {
        String string;
        Object failure;
        Bundle bundleR3 = R3();
        if (bundleR3 != null && (string = bundleR3.getString("halfcard_type_key")) != null) {
            try {
                kotlin.k kVar = Result.b;
                failure = HalfCardType.valueOf(string);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            HalfCardType halfCardType = (HalfCardType) failure;
            if (halfCardType != null) {
                return halfCardType;
            }
        }
        return HalfCardType.FLASH_SALE;
    }

    public final boolean T3() {
        Bundle bundleR3 = R3();
        if (bundleR3 != null) {
            return bundleR3.getBoolean("flash_sale_handle_callback_key");
        }
        return false;
    }

    public final in.swiggy.android.mvvm.services.k U3() {
        in.swiggy.android.mvvm.services.k kVar = this.f52351e;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final void V3() {
        String string;
        f2(l(), l().getClickObjectName(), new ItemQuantityHalfCardBottomSheetViewModel$trackClick$1(1, k(), in.swiggy.android.analytics.interfaces.a.class, "handleOnClickEvent", "handleOnClickEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
        Bundle bundleR3 = R3();
        if (bundleR3 == null || (string = bundleR3.getString("flash_sale_redemption_product_key")) == null) {
            string = "";
        }
        if (T3()) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new ItemQuantityHalfCardBottomSheetViewModel$proceedClick$1(this, string, null), 3);
        } else {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new ItemQuantityHalfCardBottomSheetViewModel$sendDismissEvent$1(this, null), 3);
        }
    }

    public final void W3() {
        f2(l(), l().getImpressionObjectName(), new ItemQuantityHalfCardBottomSheetViewModel$trackImpression$1(1, k(), in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
    }

    public final void X3() {
        String string;
        Spanned spannedFromHtml;
        String string2;
        ViewStyling viewStyling;
        Bundle bundleR3 = R3();
        if (bundleR3 == null || (string = bundleR3.getString("flash_sale_redemption_description_text_key")) == null) {
            string = "";
        }
        try {
            spannedFromHtml = Html.fromHtml(x.t(x.t(x.t(x.t(string, "\n", "<br>", false), "\\n", "<br>", false), "{{", "<b>", false), "}}", "</b>", false), 0);
        } catch (Exception unused) {
            spannedFromHtml = null;
        }
        this.f52358l.f(spannedFromHtml);
        HalfCardType halfCardTypeS3 = S3();
        HalfCardType halfCardType = HalfCardType.QUANTITY_THRESHOLD;
        ObservableField observableField = this.q;
        ObservableField observableField2 = this.f52359m;
        if (halfCardTypeS3 == halfCardType) {
            Bundle bundleR4 = R3();
            observableField2.f(bundleR4 != null ? bundleR4.getString("qt_title_key") : null);
            Bundle bundleR5 = R3();
            observableField.f(bundleR5 != null ? bundleR5.getString("qt_cta_text_key") : null);
            return;
        }
        if (S3() == HalfCardType.PASS_CONFIG) {
            Bundle bundleR6 = R3();
            observableField2.f(bundleR6 != null ? bundleR6.getString("qt_title_key") : null);
            observableField.f(U3().getString(p0.continue_shopping));
            return;
        }
        if (S3() == HalfCardType.SALE_PRICE) {
            IFeatureFlags iFeatureFlags = this.f52354h;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            String value = iFeatureFlags.getValue("im_item_pass_sale_price_title");
            if (value == null) {
                value = "Pass limit reached!";
            }
            observableField2.f(value);
            observableField.f(U3().getString(p0.continue_shopping));
            return;
        }
        if (S3() != HalfCardType.KYC_POPUP) {
            Bundle bundleR7 = R3();
            if (bundleR7 == null || (string2 = bundleR7.getString("qt_title_key")) == null) {
                return;
            }
            observableField2.f(string2);
            return;
        }
        Bundle bundleR8 = R3();
        this.o.f(bundleR8 != null ? bundleR8.getString("kyc_image_asset_key") : null);
        Bundle bundleR9 = R3();
        if (bundleR9 == null) {
            viewStyling = null;
        } else {
            viewStyling = Build.VERSION.SDK_INT >= 33 ? (ViewStyling) bundleR9.getParcelable("kyc_image_size_key", ViewStyling.class) : (ViewStyling) bundleR9.getParcelable("kyc_image_size_key");
        }
        this.p.f(viewStyling);
        Bundle bundleR10 = R3();
        observableField2.f(bundleR10 != null ? bundleR10.getString("qt_title_key") : null);
        observableField.f(U3().getString(p0.kyc_popup_okay_got_it));
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f52350d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        String string;
        String string2;
        Bundle bundleR3 = R3();
        String str = "";
        if (bundleR3 == null || (string = bundleR3.getString("flash_sale_redemption_screen_name_key")) == null) {
            string = "";
        }
        Bundle bundleR4 = R3();
        if (bundleR4 != null && (string2 = bundleR4.getString("flash_sale_redemption_variant_key")) != null) {
            str = string2;
        }
        Pair[] pairArr = {new Pair("itemId", str)};
        JSONObject jSONObject = new JSONObject("{}");
        Pair pair = pairArr[0];
        return new AnalyticsData(string, "", a1.o(jSONObject, jSONObject, (String) pair.f87263a, (String) pair.b), "impression-price-update-halfcard", "click-price-update-halfcard", 0, null, androidx.compose.ui.unit.a.q("bl", "IM"), 64, null);
    }
}
