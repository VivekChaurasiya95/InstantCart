package in.swiggy.android.dish.dishviewmodels;

import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class u extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a {
    public final ObservableBoolean A;
    public final int B;
    public boolean C;
    public final HashMap D;
    public final Lazy E;
    public final Lazy F;
    public LambdaSubscriber G;
    public String H;
    public final Lazy I;
    public final ObservableField J;
    public final ObservableField K;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MenuItemEntity f43686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f43687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f43688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v f43689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.repositories.cart.interfaces.cart.a f43690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f43691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MenuItem f43692j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f43693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f43694l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f43695m;
    public final String n;
    public final Restaurant o;
    public final String p;
    public final Lazy q;
    public final boolean r;
    public final String s;
    public SpannableString t;
    public final ObservableField u;
    public final String v;
    public final boolean w;
    public final ObservableInt x;
    public int y;
    public final boolean z;

    /* JADX WARN: Code duplicated, block: B:31:0x00c4  */
    public u(MenuItemEntity menuItemEntity, AnalyticsData analyticsData, io.reactivex.internal.disposables.a aVar, v vVar) {
        String strM;
        boolean z;
        String str;
        menuItemEntity.getClass();
        aVar.getClass();
        vVar.getClass();
        this.f43686d = menuItemEntity;
        this.f43687e = analyticsData;
        this.f43688f = aVar;
        this.f43689g = vVar;
        MenuItem menuItem = menuItemEntity.getData().getMenuItem();
        this.f43692j = menuItem;
        RibbonData ribbonData = menuItem.ribbonData;
        String str2 = menuItem.mImagePath;
        final int i2 = 0;
        final int i3 = 1;
        ObservableBoolean observableBoolean = new ObservableBoolean(str2 != null && str2.length() > 0);
        this.f43693k = observableBoolean;
        String str3 = menuItem.contentDescription;
        this.f43694l = (str3 == null || str3.length() == 0) ? androidx.camera.camera2.internal.l.o(menuItem.mName, " Dish") : menuItem.contentDescription;
        this.f43695m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.r
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:58:0x0128  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4;
                int i5 = i2;
                u uVar = this.b;
                switch (i5) {
                    case 0:
                        MenuItem menuItem2 = uVar.f43692j;
                        String strR = menuItem2.r();
                        String str4 = menuItem2.mName;
                        v vVar2 = uVar.f43689g;
                        in.swiggy.android.commonsui.view.fonts.d dVar = vVar2.f43701g;
                        if (dVar == null) {
                            Intrinsics.l("fontService");
                            throw null;
                        }
                        int i6 = in.swiggy.android.commonsui.ui.g.dimen_11dp;
                        int i7 = in.swiggy.android.commonsui.ui.g.font_size_15sp;
                        in.swiggy.android.mvvm.services.k kVarD = vVar2.d();
                        int i8 = 133;
                        if (strR != null) {
                            int iHashCode = strR.hashCode();
                            if (iHashCode != -1986526805) {
                                if (iHashCode != 68581) {
                                    if (iHashCode == 84856) {
                                        strR.equals(MenuItem.VEG);
                                    }
                                } else if (strR.equals(MenuItem.EGG)) {
                                    i8 = 132;
                                }
                            } else if (strR.equals(MenuItem.NON_VEG)) {
                                i8 = 132;
                            }
                        }
                        String strR2 = IconTextView.r(i8);
                        int length = strR2.length();
                        SpannableString spannableString = new SpannableString(defpackage.w.m(strR2, " ", str4));
                        spannableString.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(Font.IconFont), 2), 0, strR2.length(), 18);
                        if (strR == null) {
                            i4 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                        } else {
                            int iHashCode2 = strR.hashCode();
                            if (iHashCode2 != -1986526805) {
                                if (iHashCode2 != 68581) {
                                    if (iHashCode2 == 84856 && strR.equals(MenuItem.VEG)) {
                                        i4 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                                    }
                                } else if (strR.equals(MenuItem.EGG)) {
                                    i4 = in.swiggy.android.commonsui.ui.f.non_veg_indicator;
                                }
                                i4 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                            } else if (strR.equals(MenuItem.NON_VEG)) {
                                i4 = in.swiggy.android.commonsui.ui.f.non_veg_indicator;
                            } else {
                                i4 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                            }
                        }
                        spannableString.setSpan(new ForegroundColorSpan(kVarD.a(i4)), 0, strR2.length(), 18);
                        spannableString.setSpan(new AbsoluteSizeSpan(kVarD.n(i7)), 0, strR2.length(), 18);
                        spannableString.setSpan(new AbsoluteSizeSpan(kVarD.n(i6)), 0, length, 18);
                        return spannableString;
                    case 1:
                        v vVar3 = uVar.f43689g;
                        String str5 = uVar.p;
                        str5.getClass();
                        vVar3.getClass();
                        ICartServiceProvider iCartServiceProvider = vVar3.f43696a;
                        if (iCartServiceProvider == null) {
                            com.google.gson.internal.c.t("CartServiceProvider must be supplied when cartService is not set");
                            return null;
                        }
                        boolean z2 = vVar3.c().b.b;
                        ICartService iCartService = vVar3.c().f30324a;
                        return in.swiggy.android.dodineoutwidgets.di.a.p(iCartServiceProvider, str5, z2, iCartService != null ? iCartService : null);
                    case 2:
                        return in.swiggy.android.commons.utils.contextservice.c.h(uVar.f43689g.a(), uVar.f43692j.mImagePath, !StringsKt.T(uVar.s), uVar.D);
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVarA = uVar.f43689g.a();
                        int i9 = uVar.f43691i;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVarA).z(i9, i9, uVar.f43692j.mImagePath, !StringsKt.T(uVar.s), true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVarA).r() : null, uVar.D, false, false);
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        MenuItemEntity menuItemEntity2 = uVar.f43686d;
                        RequestContextMetadata contextMetadata = menuItemEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = menuItemEntity2.getWidgetId();
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        this.n = menuItem.r();
        Restaurant restaurant = menuItemEntity.getData().getRestaurant();
        this.o = restaurant;
        this.p = restaurant.mId;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.r
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:58:0x0128  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4;
                int i5 = i3;
                u uVar = this.b;
                switch (i5) {
                    case 0:
                        MenuItem menuItem2 = uVar.f43692j;
                        String strR = menuItem2.r();
                        String str4 = menuItem2.mName;
                        v vVar2 = uVar.f43689g;
                        in.swiggy.android.commonsui.view.fonts.d dVar = vVar2.f43701g;
                        if (dVar == null) {
                            Intrinsics.l("fontService");
                            throw null;
                        }
                        int i6 = in.swiggy.android.commonsui.ui.g.dimen_11dp;
                        int i7 = in.swiggy.android.commonsui.ui.g.font_size_15sp;
                        in.swiggy.android.mvvm.services.k kVarD = vVar2.d();
                        int i8 = 133;
                        if (strR != null) {
                            int iHashCode = strR.hashCode();
                            if (iHashCode != -1986526805) {
                                if (iHashCode != 68581) {
                                    if (iHashCode == 84856) {
                                        strR.equals(MenuItem.VEG);
                                    }
                                } else if (strR.equals(MenuItem.EGG)) {
                                    i8 = 132;
                                }
                            } else if (strR.equals(MenuItem.NON_VEG)) {
                                i8 = 132;
                            }
                        }
                        String strR2 = IconTextView.r(i8);
                        int length = strR2.length();
                        SpannableString spannableString = new SpannableString(defpackage.w.m(strR2, " ", str4));
                        spannableString.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(Font.IconFont), 2), 0, strR2.length(), 18);
                        if (strR == null) {
                            i4 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                        } else {
                            int iHashCode2 = strR.hashCode();
                            if (iHashCode2 != -1986526805) {
                                if (iHashCode2 != 68581) {
                                    if (iHashCode2 == 84856 && strR.equals(MenuItem.VEG)) {
                                        i4 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                                    }
                                } else if (strR.equals(MenuItem.EGG)) {
                                    i4 = in.swiggy.android.commonsui.ui.f.non_veg_indicator;
                                }
                                i4 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                            } else if (strR.equals(MenuItem.NON_VEG)) {
                                i4 = in.swiggy.android.commonsui.ui.f.non_veg_indicator;
                            } else {
                                i4 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                            }
                        }
                        spannableString.setSpan(new ForegroundColorSpan(kVarD.a(i4)), 0, strR2.length(), 18);
                        spannableString.setSpan(new AbsoluteSizeSpan(kVarD.n(i7)), 0, strR2.length(), 18);
                        spannableString.setSpan(new AbsoluteSizeSpan(kVarD.n(i6)), 0, length, 18);
                        return spannableString;
                    case 1:
                        v vVar3 = uVar.f43689g;
                        String str5 = uVar.p;
                        str5.getClass();
                        vVar3.getClass();
                        ICartServiceProvider iCartServiceProvider = vVar3.f43696a;
                        if (iCartServiceProvider == null) {
                            com.google.gson.internal.c.t("CartServiceProvider must be supplied when cartService is not set");
                            return null;
                        }
                        boolean z2 = vVar3.c().b.b;
                        ICartService iCartService = vVar3.c().f30324a;
                        return in.swiggy.android.dodineoutwidgets.di.a.p(iCartServiceProvider, str5, z2, iCartService != null ? iCartService : null);
                    case 2:
                        return in.swiggy.android.commons.utils.contextservice.c.h(uVar.f43689g.a(), uVar.f43692j.mImagePath, !StringsKt.T(uVar.s), uVar.D);
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVarA = uVar.f43689g.a();
                        int i9 = uVar.f43691i;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVarA).z(i9, i9, uVar.f43692j.mImagePath, !StringsKt.T(uVar.s), true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVarA).r() : null, uVar.D, false, false);
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        MenuItemEntity menuItemEntity2 = uVar.f43686d;
                        RequestContextMetadata contextMetadata = menuItemEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = menuItemEntity2.getWidgetId();
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        this.r = restaurant.q();
        if (menuItem.mIsInStock) {
            strM = "";
        } else {
            strM = menuItem.m();
            strM.getClass();
        }
        this.s = strM;
        this.u = new ObservableField("");
        String str4 = menuItem.mDescription;
        str4 = str4 == null ? "" : str4;
        this.v = str4;
        this.w = str4.length() > 0;
        this.x = new ObservableInt(0);
        if (menuItem.y()) {
            String strM2 = menuItem.m();
            strM2.getClass();
            if (StringsKt.T(strM2)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.z = z;
        this.A = new ObservableBoolean(false);
        final int i4 = 3;
        this.B = 3;
        this.D = kotlin.collections.p0.e(new Pair("id", menuItem.mId), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, menuItem.mRestaurantId));
        final int i5 = 2;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.r
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:58:0x0128  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6;
                int i7 = i5;
                u uVar = this.b;
                switch (i7) {
                    case 0:
                        MenuItem menuItem2 = uVar.f43692j;
                        String strR = menuItem2.r();
                        String str5 = menuItem2.mName;
                        v vVar2 = uVar.f43689g;
                        in.swiggy.android.commonsui.view.fonts.d dVar = vVar2.f43701g;
                        if (dVar == null) {
                            Intrinsics.l("fontService");
                            throw null;
                        }
                        int i8 = in.swiggy.android.commonsui.ui.g.dimen_11dp;
                        int i9 = in.swiggy.android.commonsui.ui.g.font_size_15sp;
                        in.swiggy.android.mvvm.services.k kVarD = vVar2.d();
                        int i10 = 133;
                        if (strR != null) {
                            int iHashCode = strR.hashCode();
                            if (iHashCode != -1986526805) {
                                if (iHashCode != 68581) {
                                    if (iHashCode == 84856) {
                                        strR.equals(MenuItem.VEG);
                                    }
                                } else if (strR.equals(MenuItem.EGG)) {
                                    i10 = 132;
                                }
                            } else if (strR.equals(MenuItem.NON_VEG)) {
                                i10 = 132;
                            }
                        }
                        String strR2 = IconTextView.r(i10);
                        int length = strR2.length();
                        SpannableString spannableString = new SpannableString(defpackage.w.m(strR2, " ", str5));
                        spannableString.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(Font.IconFont), 2), 0, strR2.length(), 18);
                        if (strR == null) {
                            i6 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                        } else {
                            int iHashCode2 = strR.hashCode();
                            if (iHashCode2 != -1986526805) {
                                if (iHashCode2 != 68581) {
                                    if (iHashCode2 == 84856 && strR.equals(MenuItem.VEG)) {
                                        i6 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                                    }
                                } else if (strR.equals(MenuItem.EGG)) {
                                    i6 = in.swiggy.android.commonsui.ui.f.non_veg_indicator;
                                }
                                i6 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                            } else if (strR.equals(MenuItem.NON_VEG)) {
                                i6 = in.swiggy.android.commonsui.ui.f.non_veg_indicator;
                            } else {
                                i6 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                            }
                        }
                        spannableString.setSpan(new ForegroundColorSpan(kVarD.a(i6)), 0, strR2.length(), 18);
                        spannableString.setSpan(new AbsoluteSizeSpan(kVarD.n(i9)), 0, strR2.length(), 18);
                        spannableString.setSpan(new AbsoluteSizeSpan(kVarD.n(i8)), 0, length, 18);
                        return spannableString;
                    case 1:
                        v vVar3 = uVar.f43689g;
                        String str6 = uVar.p;
                        str6.getClass();
                        vVar3.getClass();
                        ICartServiceProvider iCartServiceProvider = vVar3.f43696a;
                        if (iCartServiceProvider == null) {
                            com.google.gson.internal.c.t("CartServiceProvider must be supplied when cartService is not set");
                            return null;
                        }
                        boolean z2 = vVar3.c().b.b;
                        ICartService iCartService = vVar3.c().f30324a;
                        return in.swiggy.android.dodineoutwidgets.di.a.p(iCartServiceProvider, str6, z2, iCartService != null ? iCartService : null);
                    case 2:
                        return in.swiggy.android.commons.utils.contextservice.c.h(uVar.f43689g.a(), uVar.f43692j.mImagePath, !StringsKt.T(uVar.s), uVar.D);
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVarA = uVar.f43689g.a();
                        int i11 = uVar.f43691i;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVarA).z(i11, i11, uVar.f43692j.mImagePath, !StringsKt.T(uVar.s), true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVarA).r() : null, uVar.D, false, false);
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        MenuItemEntity menuItemEntity2 = uVar.f43686d;
                        RequestContextMetadata contextMetadata = menuItemEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = menuItemEntity2.getWidgetId();
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.r
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:58:0x0128  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6;
                int i7 = i4;
                u uVar = this.b;
                switch (i7) {
                    case 0:
                        MenuItem menuItem2 = uVar.f43692j;
                        String strR = menuItem2.r();
                        String str5 = menuItem2.mName;
                        v vVar2 = uVar.f43689g;
                        in.swiggy.android.commonsui.view.fonts.d dVar = vVar2.f43701g;
                        if (dVar == null) {
                            Intrinsics.l("fontService");
                            throw null;
                        }
                        int i8 = in.swiggy.android.commonsui.ui.g.dimen_11dp;
                        int i9 = in.swiggy.android.commonsui.ui.g.font_size_15sp;
                        in.swiggy.android.mvvm.services.k kVarD = vVar2.d();
                        int i10 = 133;
                        if (strR != null) {
                            int iHashCode = strR.hashCode();
                            if (iHashCode != -1986526805) {
                                if (iHashCode != 68581) {
                                    if (iHashCode == 84856) {
                                        strR.equals(MenuItem.VEG);
                                    }
                                } else if (strR.equals(MenuItem.EGG)) {
                                    i10 = 132;
                                }
                            } else if (strR.equals(MenuItem.NON_VEG)) {
                                i10 = 132;
                            }
                        }
                        String strR2 = IconTextView.r(i10);
                        int length = strR2.length();
                        SpannableString spannableString = new SpannableString(defpackage.w.m(strR2, " ", str5));
                        spannableString.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(Font.IconFont), 2), 0, strR2.length(), 18);
                        if (strR == null) {
                            i6 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                        } else {
                            int iHashCode2 = strR.hashCode();
                            if (iHashCode2 != -1986526805) {
                                if (iHashCode2 != 68581) {
                                    if (iHashCode2 == 84856 && strR.equals(MenuItem.VEG)) {
                                        i6 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                                    }
                                } else if (strR.equals(MenuItem.EGG)) {
                                    i6 = in.swiggy.android.commonsui.ui.f.non_veg_indicator;
                                }
                                i6 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                            } else if (strR.equals(MenuItem.NON_VEG)) {
                                i6 = in.swiggy.android.commonsui.ui.f.non_veg_indicator;
                            } else {
                                i6 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                            }
                        }
                        spannableString.setSpan(new ForegroundColorSpan(kVarD.a(i6)), 0, strR2.length(), 18);
                        spannableString.setSpan(new AbsoluteSizeSpan(kVarD.n(i9)), 0, strR2.length(), 18);
                        spannableString.setSpan(new AbsoluteSizeSpan(kVarD.n(i8)), 0, length, 18);
                        return spannableString;
                    case 1:
                        v vVar3 = uVar.f43689g;
                        String str6 = uVar.p;
                        str6.getClass();
                        vVar3.getClass();
                        ICartServiceProvider iCartServiceProvider = vVar3.f43696a;
                        if (iCartServiceProvider == null) {
                            com.google.gson.internal.c.t("CartServiceProvider must be supplied when cartService is not set");
                            return null;
                        }
                        boolean z2 = vVar3.c().b.b;
                        ICartService iCartService = vVar3.c().f30324a;
                        return in.swiggy.android.dodineoutwidgets.di.a.p(iCartServiceProvider, str6, z2, iCartService != null ? iCartService : null);
                    case 2:
                        return in.swiggy.android.commons.utils.contextservice.c.h(uVar.f43689g.a(), uVar.f43692j.mImagePath, !StringsKt.T(uVar.s), uVar.D);
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVarA = uVar.f43689g.a();
                        int i11 = uVar.f43691i;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVarA).z(i11, i11, uVar.f43692j.mImagePath, !StringsKt.T(uVar.s), true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVarA).r() : null, uVar.D, false, false);
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        MenuItemEntity menuItemEntity2 = uVar.f43686d;
                        RequestContextMetadata contextMetadata = menuItemEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = menuItemEntity2.getWidgetId();
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        final int i6 = 4;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.r
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:58:0x0128  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7;
                int i8 = i6;
                u uVar = this.b;
                switch (i8) {
                    case 0:
                        MenuItem menuItem2 = uVar.f43692j;
                        String strR = menuItem2.r();
                        String str5 = menuItem2.mName;
                        v vVar2 = uVar.f43689g;
                        in.swiggy.android.commonsui.view.fonts.d dVar = vVar2.f43701g;
                        if (dVar == null) {
                            Intrinsics.l("fontService");
                            throw null;
                        }
                        int i9 = in.swiggy.android.commonsui.ui.g.dimen_11dp;
                        int i10 = in.swiggy.android.commonsui.ui.g.font_size_15sp;
                        in.swiggy.android.mvvm.services.k kVarD = vVar2.d();
                        int i11 = 133;
                        if (strR != null) {
                            int iHashCode = strR.hashCode();
                            if (iHashCode != -1986526805) {
                                if (iHashCode != 68581) {
                                    if (iHashCode == 84856) {
                                        strR.equals(MenuItem.VEG);
                                    }
                                } else if (strR.equals(MenuItem.EGG)) {
                                    i11 = 132;
                                }
                            } else if (strR.equals(MenuItem.NON_VEG)) {
                                i11 = 132;
                            }
                        }
                        String strR2 = IconTextView.r(i11);
                        int length = strR2.length();
                        SpannableString spannableString = new SpannableString(defpackage.w.m(strR2, " ", str5));
                        spannableString.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(Font.IconFont), 2), 0, strR2.length(), 18);
                        if (strR == null) {
                            i7 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                        } else {
                            int iHashCode2 = strR.hashCode();
                            if (iHashCode2 != -1986526805) {
                                if (iHashCode2 != 68581) {
                                    if (iHashCode2 == 84856 && strR.equals(MenuItem.VEG)) {
                                        i7 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                                    }
                                } else if (strR.equals(MenuItem.EGG)) {
                                    i7 = in.swiggy.android.commonsui.ui.f.non_veg_indicator;
                                }
                                i7 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                            } else if (strR.equals(MenuItem.NON_VEG)) {
                                i7 = in.swiggy.android.commonsui.ui.f.non_veg_indicator;
                            } else {
                                i7 = in.swiggy.android.commonsui.ui.f.veg_indicator;
                            }
                        }
                        spannableString.setSpan(new ForegroundColorSpan(kVarD.a(i7)), 0, strR2.length(), 18);
                        spannableString.setSpan(new AbsoluteSizeSpan(kVarD.n(i10)), 0, strR2.length(), 18);
                        spannableString.setSpan(new AbsoluteSizeSpan(kVarD.n(i9)), 0, length, 18);
                        return spannableString;
                    case 1:
                        v vVar3 = uVar.f43689g;
                        String str6 = uVar.p;
                        str6.getClass();
                        vVar3.getClass();
                        ICartServiceProvider iCartServiceProvider = vVar3.f43696a;
                        if (iCartServiceProvider == null) {
                            com.google.gson.internal.c.t("CartServiceProvider must be supplied when cartService is not set");
                            return null;
                        }
                        boolean z2 = vVar3.c().b.b;
                        ICartService iCartService = vVar3.c().f30324a;
                        return in.swiggy.android.dodineoutwidgets.di.a.p(iCartServiceProvider, str6, z2, iCartService != null ? iCartService : null);
                    case 2:
                        return in.swiggy.android.commons.utils.contextservice.c.h(uVar.f43689g.a(), uVar.f43692j.mImagePath, !StringsKt.T(uVar.s), uVar.D);
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVarA = uVar.f43689g.a();
                        int i12 = uVar.f43691i;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVarA).z(i12, i12, uVar.f43692j.mImagePath, !StringsKt.T(uVar.s), true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVarA).r() : null, uVar.D, false, false);
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        MenuItemEntity menuItemEntity2 = uVar.f43686d;
                        RequestContextMetadata contextMetadata = menuItemEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = menuItemEntity2.getWidgetId();
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        if (ribbonData != null && (str = ribbonData.mText) != null && (!StringsKt.T(str))) {
            ribbonData.b();
            if (observableBoolean.b) {
                ribbonData.c(1);
            } else {
                ribbonData.c(100);
                ribbonData.a();
            }
        }
        this.J = new ObservableField("");
        this.K = new ObservableField("");
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a R3() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.f43690h;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("cart");
        throw null;
    }

    public final ICartService S3() {
        return (ICartService) this.q.getF87262a();
    }

    public String T3() {
        return this.H;
    }

    public final String U3(String str) {
        String strValueOf;
        Integer position;
        ArrayList arrayListB = this.f43690h != null ? in.swiggy.android.listingkit.e.B(R3()) : new ArrayList();
        String str2 = this.p;
        str2.getClass();
        String strN = androidx.camera.core.impl.utils.executor.i.n(androidx.camera.core.impl.utils.executor.i.k(str, "restaurantid", str2), arrayListB);
        AnalyticsData analyticsDataL = l();
        if (analyticsDataL == null || (position = analyticsDataL.getPosition()) == null || (strValueOf = String.valueOf(position.intValue())) == null) {
            strValueOf = "9999";
        }
        return androidx.camera.core.impl.utils.executor.i.j(androidx.camera.core.impl.utils.executor.i.k(strN, "clickTilePosition", strValueOf), this.f43692j);
    }

    public final void V3() {
        HashMap mapE = kotlin.collections.p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility"));
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        v vVar = this.f43689g;
        String strValueOf = String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) vVar.a()).H());
        Lazy lazy = this.I;
        k().d(aVarK.v(9999, "dish-accessibility", "click-a11y-go-to-cart", strValueOf, (Map) lazy.getF87262a()));
        AnalyticsData analyticsDataL = l();
        if (analyticsDataL != null) {
            in.swiggy.android.analytics.interfaces.a aVarK2 = k();
            String screenName = analyticsDataL.getScreenName();
            Map<String, String> extraData = analyticsDataL.getExtraData();
            if (extraData == null) {
                extraData = (Map) lazy.getF87262a();
            }
            k().d(aVarK2.s(screenName, "click-cart-button", this.p, 9999, "item_list", extraData));
        }
        vVar.b().f43725a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.t(mapE)));
    }

    public final void W3() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarR3 = R3();
        MenuItem menuItem = this.f43692j;
        int iC0 = aVarR3.c0(menuItem);
        ObservableInt observableInt = this.x;
        int i2 = observableInt.b;
        v vVar = this.f43689g;
        if (i2 < iC0) {
            if (iC0 == 1) {
                ((in.swiggy.android.commons.utils.contextservice.b) vVar.a()).M(s.class, vVar.d().getString(in.swiggy.android.dishkit.d0.cart_item_added_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) vVar.a()).M(s.class, vVar.d().d(in.swiggy.android.dishkit.d0.cart_item_added_content_description, menuItem.mName, Integer.valueOf(iC0)));
            }
        } else if (i2 > iC0) {
            if (iC0 == 0) {
                ((in.swiggy.android.commons.utils.contextservice.b) vVar.a()).M(s.class, vVar.d().getString(in.swiggy.android.dishkit.d0.cart_item_removed_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) vVar.a()).M(s.class, vVar.d().d(in.swiggy.android.dishkit.d0.cart_item_removed_content_description, menuItem.mName, Integer.valueOf(iC0)));
            }
        }
        observableInt.f(X3());
    }

    public final int X3() {
        boolean z = this.f43689g.c().b.b;
        MenuItem menuItem = this.f43692j;
        if (!z) {
            return R3().c0(menuItem);
        }
        in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart = S3().getDineoutCart();
        if (dineoutCart != null) {
            return ((in.swiggy.android.docart.cart.a) dineoutCart).e(menuItem);
        }
        return 0;
    }

    public void Y3(int i2, String str) {
        String strU3;
        AnalyticsData analyticsDataL = l();
        if (analyticsDataL != null) {
            String context = analyticsDataL.getContext();
            if (context != null) {
                try {
                    JSONObject jSONObject = new JSONObject(context);
                    jSONObject.put("Source", "null");
                    JSONObjectInstrumentation.toString(jSONObject).getClass();
                } catch (JSONException e2) {
                    in.swiggy.android.commons.utils.w.l("DishUtils", e2);
                }
                strU3 = U3(context);
            } else {
                strU3 = null;
            }
            k().d(k().s(analyticsDataL.getScreenName(), androidx.camera.camera2.internal.l.o(analyticsDataL.getClickObjectName(), str), analyticsDataL.getValue(), i2, strU3, (Map) this.I.getF87262a()));
        }
    }

    public void Z3(String str) {
        this.H = str;
    }

    public void a4() {
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.G);
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) S3().subscribeMenuItemChanged(this.f43692j.mId).i(io.reactivex.android.schedulers.b.a()).l(new b(2, new a(this, 1)), new b(3, new in.swiggy.android.discovery.pageviewmodels.z(27)));
        this.G = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.f43688f);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        SpannableString spannableString;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = S3().getCart();
        cart.getClass();
        this.f43690h = cart;
        v vVar = this.f43689g;
        this.o.occasionDate = vVar.n;
        vVar.d().f(com.bumptech.glide.d.Q()).getClass();
        this.f43691i = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_80dp);
        this.x.f(X3());
        a4();
        MenuItem menuItem = this.f43692j;
        boolean zU = menuItem.u();
        ObservableField observableField = this.u;
        ObservableField observableField2 = this.K;
        if (zU) {
            String strH = menuItem.h();
            String strF = menuItem.f();
            this.J.f(strH);
            observableField2.f(strF);
            observableField.f(vVar.d().d(in.swiggy.android.dish.j.menu_original_discount_price_description, strH, strF));
            StringBuilder sb = new StringBuilder();
            int i2 = 1;
            int i3 = this.B;
            if (1 <= i3) {
                while (true) {
                    sb.append(" ");
                    if (i2 == i3) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            spannableString = new SpannableString(defpackage.w.m(strH, sb.toString(), strF));
            spannableString.setSpan(new StrikethroughSpan(), 0, strH.length(), 18);
            spannableString.setSpan(new ForegroundColorSpan(vVar.d().a(in.swiggy.android.commonsui.ui.f.blackGrape50)), 0, strH.length(), 18);
            spannableString.setSpan(new AbsoluteSizeSpan(vVar.d().n(in.swiggy.android.commonsui.ui.g.font_size_12sp)), 0, strH.length(), 18);
        } else {
            observableField2.f(menuItem.h());
            observableField.f(vVar.d().d(in.swiggy.android.dish.j.menu_price_content_description, menuItem.h()));
            spannableString = new SpannableString(menuItem.h());
        }
        this.t = spannableString;
        if (((in.swiggy.android.commons.utils.contextservice.b) vVar.a()).H()) {
            com.facebook.appevents.j.O(vVar.e().getString("go_to_cart_enabled", "true"), false);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f43689g.f43700f;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public AnalyticsData l() {
        return this.f43687e;
    }
}
