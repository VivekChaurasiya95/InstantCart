package in.swiggy.android.discovery.splitpage;

import android.text.TextUtils;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.listing.sharecta.model.ShareCTA;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.discovery.interfaces.f {
    public CTA A;
    public boolean B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final int F;
    public final TextUtils.TruncateAt G;
    public final ObservableBoolean H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f42534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f42535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CTA f42536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f42537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ShareCTA f42538i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f42539j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f42540k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f42541l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f42542m;
    public final String n;
    public final TextStyleV2 o;
    public final TextColor p;
    public final TextStyleV2 q;
    public final TextColor r;
    public final String s;
    public in.swiggy.android.discovery.services.a t;
    public in.swiggy.android.analytics.interfaces.a u;
    public d0 v;
    public IFeatureFlags w;
    public dagger.a x;
    public in.swiggy.android.commons.utils.contextservice.c y;
    public in.swiggy.android.mvvm.services.k z;

    /* JADX WARN: Multi-variable type inference failed */
    public i(String str, String str2, int i2, CTA cta, BusinessLine businessLine, ShareCTA shareCTA, boolean z, String str3, String str4, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextColor textColor, String str5, int i3) {
        ShareCTA shareCTA2 = (i3 & 64) != 0 ? null : shareCTA;
        final int i4 = 1;
        final int i5 = 0;
        boolean z2 = (i3 & 128) == 0;
        boolean z3 = (i3 & 256) != 0;
        boolean z4 = (i3 & 512) != 0 ? false : z;
        String str6 = (i3 & Barcode.FORMAT_PDF417) != 0 ? null : str4;
        TextStyleV2 textStyleV4 = (i3 & 4096) != 0 ? TextStyleV2.BODY1_NEUTRAL_BOLD : textStyleV2;
        TextColor textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        TextStyleV2 textStyleV5 = (i3 & 16384) != 0 ? TextStyleV2.BODY3_NEUTRAL_REGULAR : textStyleV3;
        TextColor textColor3 = (32768 & i3) != 0 ? textColor2 : textColor;
        String str7 = (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : str5;
        str.getClass();
        str2.getClass();
        businessLine.getClass();
        str3.getClass();
        textColor2.getClass();
        textColor3.getClass();
        this.f42533d = str;
        this.f42534e = str2;
        this.f42535f = i2;
        this.f42536g = cta;
        this.f42537h = businessLine;
        this.f42538i = shareCTA2;
        this.f42539j = z2;
        this.f42540k = z3;
        this.f42541l = z4;
        this.f42542m = str3;
        this.n = str6;
        this.o = textStyleV4;
        this.p = textColor2;
        this.q = textStyleV5;
        this.r = textColor3;
        this.s = str7;
        this.A = cta;
        this.C = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.splitpage.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fR3;
                String strI;
                int i6 = i5;
                i iVar = this.b;
                switch (i6) {
                    case 0:
                        return Float.valueOf(((Number) iVar.T3().f87263a).floatValue());
                    case 1:
                        return Float.valueOf(((Number) iVar.T3().b).floatValue());
                    case 2:
                        if (Intrinsics.e(iVar.s, "view_similar_item_half_card")) {
                            fR3 = iVar.R3(in.swiggy.android.dls.h.spacing_x_small);
                        } else {
                            fR3 = iVar.f42541l ? iVar.R3(in.swiggy.dls.im.componentkit.b.im_ck_dimen_36dp) : iVar.R3(in.swiggy.android.dls.h.spacing_medium);
                        }
                        return Float.valueOf(fR3);
                    case 3:
                        String str8 = iVar.n;
                        if (str8 == null || StringsKt.T(str8)) {
                            strI = "";
                        } else {
                            in.swiggy.android.mvvm.services.k kVar = iVar.z;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                            in.swiggy.android.commons.utils.contextservice.c cVar = iVar.y;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            strI = in.swiggy.android.commons.utils.contextservice.c.i(iN, iN, 224, cVar, null, str8, false, false);
                        }
                        return new ObservableField(strI);
                    case 4:
                        d0 d0Var = iVar.v;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        int i7 = h.f42532a[d0.f(d0Var, iVar.f42542m, iVar.f42537h, null, 4).ordinal()];
                        if (i7 != 1) {
                            return i7 != 2 ? new ObservableInt(in.swiggy.android.commonsui.ui.f.white100) : new ObservableInt(in.swiggy.android.dls.g.dineout_primary);
                        }
                        return new ObservableInt(in.swiggy.android.commonsui.ui.f.transparent);
                    case 5:
                        IFeatureFlags iFeatureFlags = iVar.w;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_share_image_url");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    default:
                        d0 d0Var2 = iVar.v;
                        if (d0Var2 != null) {
                            return d0.f(d0Var2, iVar.f42542m, iVar.f42537h, null, 4) == ThemeType.DARK ? new ObservableInt(TextColor.TEXT_COLOR_HIGH_EMPHASIS.getColorAttr()) : new ObservableInt(TextColor.TEXT_COLOR_MED_EMPHASIS.getColorAttr());
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                }
            }
        });
        this.D = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.splitpage.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fR3;
                String strI;
                int i6 = i4;
                i iVar = this.b;
                switch (i6) {
                    case 0:
                        return Float.valueOf(((Number) iVar.T3().f87263a).floatValue());
                    case 1:
                        return Float.valueOf(((Number) iVar.T3().b).floatValue());
                    case 2:
                        if (Intrinsics.e(iVar.s, "view_similar_item_half_card")) {
                            fR3 = iVar.R3(in.swiggy.android.dls.h.spacing_x_small);
                        } else {
                            fR3 = iVar.f42541l ? iVar.R3(in.swiggy.dls.im.componentkit.b.im_ck_dimen_36dp) : iVar.R3(in.swiggy.android.dls.h.spacing_medium);
                        }
                        return Float.valueOf(fR3);
                    case 3:
                        String str8 = iVar.n;
                        if (str8 == null || StringsKt.T(str8)) {
                            strI = "";
                        } else {
                            in.swiggy.android.mvvm.services.k kVar = iVar.z;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                            in.swiggy.android.commons.utils.contextservice.c cVar = iVar.y;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            strI = in.swiggy.android.commons.utils.contextservice.c.i(iN, iN, 224, cVar, null, str8, false, false);
                        }
                        return new ObservableField(strI);
                    case 4:
                        d0 d0Var = iVar.v;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        int i7 = h.f42532a[d0.f(d0Var, iVar.f42542m, iVar.f42537h, null, 4).ordinal()];
                        if (i7 != 1) {
                            return i7 != 2 ? new ObservableInt(in.swiggy.android.commonsui.ui.f.white100) : new ObservableInt(in.swiggy.android.dls.g.dineout_primary);
                        }
                        return new ObservableInt(in.swiggy.android.commonsui.ui.f.transparent);
                    case 5:
                        IFeatureFlags iFeatureFlags = iVar.w;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_share_image_url");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    default:
                        d0 d0Var2 = iVar.v;
                        if (d0Var2 != null) {
                            return d0.f(d0Var2, iVar.f42542m, iVar.f42537h, null, 4) == ThemeType.DARK ? new ObservableInt(TextColor.TEXT_COLOR_HIGH_EMPHASIS.getColorAttr()) : new ObservableInt(TextColor.TEXT_COLOR_MED_EMPHASIS.getColorAttr());
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                }
            }
        });
        final int i6 = 2;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.splitpage.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fR3;
                String strI;
                int i7 = i6;
                i iVar = this.b;
                switch (i7) {
                    case 0:
                        return Float.valueOf(((Number) iVar.T3().f87263a).floatValue());
                    case 1:
                        return Float.valueOf(((Number) iVar.T3().b).floatValue());
                    case 2:
                        if (Intrinsics.e(iVar.s, "view_similar_item_half_card")) {
                            fR3 = iVar.R3(in.swiggy.android.dls.h.spacing_x_small);
                        } else {
                            fR3 = iVar.f42541l ? iVar.R3(in.swiggy.dls.im.componentkit.b.im_ck_dimen_36dp) : iVar.R3(in.swiggy.android.dls.h.spacing_medium);
                        }
                        return Float.valueOf(fR3);
                    case 3:
                        String str8 = iVar.n;
                        if (str8 == null || StringsKt.T(str8)) {
                            strI = "";
                        } else {
                            in.swiggy.android.mvvm.services.k kVar = iVar.z;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                            in.swiggy.android.commons.utils.contextservice.c cVar = iVar.y;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            strI = in.swiggy.android.commons.utils.contextservice.c.i(iN, iN, 224, cVar, null, str8, false, false);
                        }
                        return new ObservableField(strI);
                    case 4:
                        d0 d0Var = iVar.v;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        int i8 = h.f42532a[d0.f(d0Var, iVar.f42542m, iVar.f42537h, null, 4).ordinal()];
                        if (i8 != 1) {
                            return i8 != 2 ? new ObservableInt(in.swiggy.android.commonsui.ui.f.white100) : new ObservableInt(in.swiggy.android.dls.g.dineout_primary);
                        }
                        return new ObservableInt(in.swiggy.android.commonsui.ui.f.transparent);
                    case 5:
                        IFeatureFlags iFeatureFlags = iVar.w;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_share_image_url");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    default:
                        d0 d0Var2 = iVar.v;
                        if (d0Var2 != null) {
                            return d0.f(d0Var2, iVar.f42542m, iVar.f42537h, null, 4) == ThemeType.DARK ? new ObservableInt(TextColor.TEXT_COLOR_HIGH_EMPHASIS.getColorAttr()) : new ObservableInt(TextColor.TEXT_COLOR_MED_EMPHASIS.getColorAttr());
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                }
            }
        });
        this.F = Intrinsics.e(str7, "view_similar_item_half_card") ? 1 : Integer.MAX_VALUE;
        this.G = Intrinsics.e(str7, "view_similar_item_half_card") ? TextUtils.TruncateAt.END : null;
        this.H = new ObservableBoolean(((str6 == null || StringsKt.T(str6)) ? 1 : 0) ^ 1);
        final int i7 = 3;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.splitpage.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fR3;
                String strI;
                int i8 = i7;
                i iVar = this.b;
                switch (i8) {
                    case 0:
                        return Float.valueOf(((Number) iVar.T3().f87263a).floatValue());
                    case 1:
                        return Float.valueOf(((Number) iVar.T3().b).floatValue());
                    case 2:
                        if (Intrinsics.e(iVar.s, "view_similar_item_half_card")) {
                            fR3 = iVar.R3(in.swiggy.android.dls.h.spacing_x_small);
                        } else {
                            fR3 = iVar.f42541l ? iVar.R3(in.swiggy.dls.im.componentkit.b.im_ck_dimen_36dp) : iVar.R3(in.swiggy.android.dls.h.spacing_medium);
                        }
                        return Float.valueOf(fR3);
                    case 3:
                        String str8 = iVar.n;
                        if (str8 == null || StringsKt.T(str8)) {
                            strI = "";
                        } else {
                            in.swiggy.android.mvvm.services.k kVar = iVar.z;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                            in.swiggy.android.commons.utils.contextservice.c cVar = iVar.y;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            strI = in.swiggy.android.commons.utils.contextservice.c.i(iN, iN, 224, cVar, null, str8, false, false);
                        }
                        return new ObservableField(strI);
                    case 4:
                        d0 d0Var = iVar.v;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        int i9 = h.f42532a[d0.f(d0Var, iVar.f42542m, iVar.f42537h, null, 4).ordinal()];
                        if (i9 != 1) {
                            return i9 != 2 ? new ObservableInt(in.swiggy.android.commonsui.ui.f.white100) : new ObservableInt(in.swiggy.android.dls.g.dineout_primary);
                        }
                        return new ObservableInt(in.swiggy.android.commonsui.ui.f.transparent);
                    case 5:
                        IFeatureFlags iFeatureFlags = iVar.w;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_share_image_url");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    default:
                        d0 d0Var2 = iVar.v;
                        if (d0Var2 != null) {
                            return d0.f(d0Var2, iVar.f42542m, iVar.f42537h, null, 4) == ThemeType.DARK ? new ObservableInt(TextColor.TEXT_COLOR_HIGH_EMPHASIS.getColorAttr()) : new ObservableInt(TextColor.TEXT_COLOR_MED_EMPHASIS.getColorAttr());
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                }
            }
        });
        final int i8 = 4;
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.splitpage.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fR3;
                String strI;
                int i9 = i8;
                i iVar = this.b;
                switch (i9) {
                    case 0:
                        return Float.valueOf(((Number) iVar.T3().f87263a).floatValue());
                    case 1:
                        return Float.valueOf(((Number) iVar.T3().b).floatValue());
                    case 2:
                        if (Intrinsics.e(iVar.s, "view_similar_item_half_card")) {
                            fR3 = iVar.R3(in.swiggy.android.dls.h.spacing_x_small);
                        } else {
                            fR3 = iVar.f42541l ? iVar.R3(in.swiggy.dls.im.componentkit.b.im_ck_dimen_36dp) : iVar.R3(in.swiggy.android.dls.h.spacing_medium);
                        }
                        return Float.valueOf(fR3);
                    case 3:
                        String str8 = iVar.n;
                        if (str8 == null || StringsKt.T(str8)) {
                            strI = "";
                        } else {
                            in.swiggy.android.mvvm.services.k kVar = iVar.z;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                            in.swiggy.android.commons.utils.contextservice.c cVar = iVar.y;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            strI = in.swiggy.android.commons.utils.contextservice.c.i(iN, iN, 224, cVar, null, str8, false, false);
                        }
                        return new ObservableField(strI);
                    case 4:
                        d0 d0Var = iVar.v;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        int i10 = h.f42532a[d0.f(d0Var, iVar.f42542m, iVar.f42537h, null, 4).ordinal()];
                        if (i10 != 1) {
                            return i10 != 2 ? new ObservableInt(in.swiggy.android.commonsui.ui.f.white100) : new ObservableInt(in.swiggy.android.dls.g.dineout_primary);
                        }
                        return new ObservableInt(in.swiggy.android.commonsui.ui.f.transparent);
                    case 5:
                        IFeatureFlags iFeatureFlags = iVar.w;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_share_image_url");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    default:
                        d0 d0Var2 = iVar.v;
                        if (d0Var2 != null) {
                            return d0.f(d0Var2, iVar.f42542m, iVar.f42537h, null, 4) == ThemeType.DARK ? new ObservableInt(TextColor.TEXT_COLOR_HIGH_EMPHASIS.getColorAttr()) : new ObservableInt(TextColor.TEXT_COLOR_MED_EMPHASIS.getColorAttr());
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                }
            }
        });
        final int i9 = 5;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.splitpage.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fR3;
                String strI;
                int i10 = i9;
                i iVar = this.b;
                switch (i10) {
                    case 0:
                        return Float.valueOf(((Number) iVar.T3().f87263a).floatValue());
                    case 1:
                        return Float.valueOf(((Number) iVar.T3().b).floatValue());
                    case 2:
                        if (Intrinsics.e(iVar.s, "view_similar_item_half_card")) {
                            fR3 = iVar.R3(in.swiggy.android.dls.h.spacing_x_small);
                        } else {
                            fR3 = iVar.f42541l ? iVar.R3(in.swiggy.dls.im.componentkit.b.im_ck_dimen_36dp) : iVar.R3(in.swiggy.android.dls.h.spacing_medium);
                        }
                        return Float.valueOf(fR3);
                    case 3:
                        String str8 = iVar.n;
                        if (str8 == null || StringsKt.T(str8)) {
                            strI = "";
                        } else {
                            in.swiggy.android.mvvm.services.k kVar = iVar.z;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                            in.swiggy.android.commons.utils.contextservice.c cVar = iVar.y;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            strI = in.swiggy.android.commons.utils.contextservice.c.i(iN, iN, 224, cVar, null, str8, false, false);
                        }
                        return new ObservableField(strI);
                    case 4:
                        d0 d0Var = iVar.v;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        int i11 = h.f42532a[d0.f(d0Var, iVar.f42542m, iVar.f42537h, null, 4).ordinal()];
                        if (i11 != 1) {
                            return i11 != 2 ? new ObservableInt(in.swiggy.android.commonsui.ui.f.white100) : new ObservableInt(in.swiggy.android.dls.g.dineout_primary);
                        }
                        return new ObservableInt(in.swiggy.android.commonsui.ui.f.transparent);
                    case 5:
                        IFeatureFlags iFeatureFlags = iVar.w;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_share_image_url");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    default:
                        d0 d0Var2 = iVar.v;
                        if (d0Var2 != null) {
                            return d0.f(d0Var2, iVar.f42542m, iVar.f42537h, null, 4) == ThemeType.DARK ? new ObservableInt(TextColor.TEXT_COLOR_HIGH_EMPHASIS.getColorAttr()) : new ObservableInt(TextColor.TEXT_COLOR_MED_EMPHASIS.getColorAttr());
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                }
            }
        });
        final int i10 = 6;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.splitpage.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fR3;
                String strI;
                int i11 = i10;
                i iVar = this.b;
                switch (i11) {
                    case 0:
                        return Float.valueOf(((Number) iVar.T3().f87263a).floatValue());
                    case 1:
                        return Float.valueOf(((Number) iVar.T3().b).floatValue());
                    case 2:
                        if (Intrinsics.e(iVar.s, "view_similar_item_half_card")) {
                            fR3 = iVar.R3(in.swiggy.android.dls.h.spacing_x_small);
                        } else {
                            fR3 = iVar.f42541l ? iVar.R3(in.swiggy.dls.im.componentkit.b.im_ck_dimen_36dp) : iVar.R3(in.swiggy.android.dls.h.spacing_medium);
                        }
                        return Float.valueOf(fR3);
                    case 3:
                        String str8 = iVar.n;
                        if (str8 == null || StringsKt.T(str8)) {
                            strI = "";
                        } else {
                            in.swiggy.android.mvvm.services.k kVar = iVar.z;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                            in.swiggy.android.commons.utils.contextservice.c cVar = iVar.y;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            strI = in.swiggy.android.commons.utils.contextservice.c.i(iN, iN, 224, cVar, null, str8, false, false);
                        }
                        return new ObservableField(strI);
                    case 4:
                        d0 d0Var = iVar.v;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        int i12 = h.f42532a[d0.f(d0Var, iVar.f42542m, iVar.f42537h, null, 4).ordinal()];
                        if (i12 != 1) {
                            return i12 != 2 ? new ObservableInt(in.swiggy.android.commonsui.ui.f.white100) : new ObservableInt(in.swiggy.android.dls.g.dineout_primary);
                        }
                        return new ObservableInt(in.swiggy.android.commonsui.ui.f.transparent);
                    case 5:
                        IFeatureFlags iFeatureFlags = iVar.w;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_share_image_url");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    default:
                        d0 d0Var2 = iVar.v;
                        if (d0Var2 != null) {
                            return d0.f(d0Var2, iVar.f42542m, iVar.f42537h, null, 4) == ThemeType.DARK ? new ObservableInt(TextColor.TEXT_COLOR_HIGH_EMPHASIS.getColorAttr()) : new ObservableInt(TextColor.TEXT_COLOR_MED_EMPHASIS.getColorAttr());
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                }
            }
        });
    }

    public final float R3(int i2) {
        in.swiggy.android.mvvm.services.k kVar = this.z;
        if (kVar != null) {
            return kVar.s(i2);
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final void S3() {
        String text;
        String creativeId;
        if (this.B) {
            return;
        }
        this.B = true;
        new ArrayList().add(androidx.compose.ui.unit.a.p("screenName", "instamart"));
        HashMap map = new HashMap();
        boolean zBooleanValue = ((Boolean) this.K.getF87262a()).booleanValue();
        ShareCTA shareCTA = this.f42538i;
        if (zBooleanValue) {
            if (shareCTA == null || (creativeId = shareCTA.getCreativeId()) == null) {
                creativeId = "";
            }
            map.put("shareImageUrl", creativeId);
        }
        if (shareCTA == null || (text = shareCTA.getText()) == null) {
            text = "";
        }
        map.put("shareTitle", text);
        map.put("shareMessage", (shareCTA != null ? shareCTA.getText() : null) + (shareCTA != null ? shareCTA.getLink() : null));
        map.put("shareCacheImagePath", "");
        map.put("sharePageType", "");
        in.swiggy.android.discovery.services.a aVar = this.t;
        if (aVar == null) {
            Intrinsics.l("clickActionNavigatorService");
            throw null;
        }
        aVar.n(map);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SplitCardHeaderViewModel$onShareClick$1(this, null), 3);
    }

    public final Pair T3() {
        return (Intrinsics.e(this.s, "view_similar_item_half_card") || this.f42539j) ? new Pair(Float.valueOf(R3(in.swiggy.android.dls.h.spacing_medium)), Float.valueOf(R3(in.swiggy.android.dls.h.spacing_medium))) : new Pair(Float.valueOf(R3(in.swiggy.android.dls.h.spacing_6)), Float.valueOf(R3(in.swiggy.android.dls.h.spacing_xxx_small)));
    }

    @Override // in.swiggy.android.discovery.interfaces.f
    public final void f1(in.swiggy.android.tejas.feature.listing.splitcard.model.a aVar) {
        CTA cta;
        if (aVar == null || (cta = aVar.getCta()) == null) {
            return;
        }
        this.A = cta;
    }
}
