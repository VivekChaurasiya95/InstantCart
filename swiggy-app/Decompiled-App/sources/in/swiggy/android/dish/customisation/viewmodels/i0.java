package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishStyle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerStyle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 extends in.swiggy.android.commonsui.ui.base.a implements in.swiggy.android.mvvm.recyclerview.adapter.f, in.swiggy.android.mvvm.recyclerview.adapter.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Variation f43449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f43450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f43451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f43452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f43453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f43454k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f43455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f43456m;
    public final ObservableBoolean n;
    public final boolean o;
    public final ObservableField p;
    public final boolean q;
    public final ObservableBoolean r;
    public final ObservableBoolean s;
    public final ObservableField t;
    public final ObservableField u;
    public final ObservableField v;
    public final ObservableBoolean w;
    public final ObservableBoolean x;
    public final IFeatureFlags y;

    public i0(Variation variation, boolean z, boolean z2, boolean z3, DishStyle dishStyle, in.swiggy.android.differentialapps.b bVar, IFeatureFlags iFeatureFlags) {
        boolean z4;
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.n = observableBoolean;
        ObservableField observableField = new ObservableField(1);
        this.p = observableField;
        ObservableBoolean observableBoolean2 = new ObservableBoolean(true);
        ObservableBoolean observableBoolean3 = new ObservableBoolean(false);
        this.r = observableBoolean3;
        ObservableBoolean observableBoolean4 = new ObservableBoolean(false);
        this.s = observableBoolean4;
        ObservableField observableField2 = new ObservableField("");
        this.t = observableField2;
        this.u = new ObservableField(TextColor.COLOR_SWIGGY_ONE);
        this.v = new ObservableField(TextStyleV2.BODY3_NEUTRAL_BOLD);
        this.w = new ObservableBoolean(false);
        this.x = new ObservableBoolean(false);
        this.y = iFeatureFlags;
        observableBoolean2.f(z3);
        this.f43449f = variation;
        this.f43450g = new ObservableBoolean(false);
        boolean z5 = variation.mIsEnabled;
        boolean z6 = z5 && variation.mIsInStock;
        ObservableBoolean observableBoolean5 = new ObservableBoolean(z6);
        this.f43451h = observableBoolean5;
        ObservableBoolean observableBoolean6 = new ObservableBoolean(true);
        this.f43456m = observableBoolean6;
        this.o = z;
        this.q = z2;
        if (z) {
            z4 = z5 && variation.mIsInStock;
            observableBoolean6.f(z6);
        } else {
            z4 = false;
        }
        this.f43452i = new ObservableBoolean(z4);
        if (z2) {
            this.f43453j = new ObservableField(kotlin.jvm.internal.m.Q(in.swiggy.android.dish.dishviewmodels.s.z(variation.mPrice / 100.0d)));
        } else {
            this.f43453j = new ObservableField(kotlin.jvm.internal.m.Q(variation.a()));
        }
        this.f43454k = new ObservableField(variation.a());
        this.f43455l = new ObservableBoolean(false);
        if (observableBoolean5.b) {
            observableField.f(1);
        } else {
            observableField.f(2);
        }
        bVar.getClass();
        ThemeType themeType = ThemeType.DEFAULT;
        observableBoolean3.f(themeType == ThemeType.POP);
        observableBoolean4.f(themeType == ThemeType.TOING);
        boolean z7 = (variation.getSocialMarkerType() == null || variation.getSocialMarkerType() == SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID) ? false : true;
        if (dishStyle == null || dishStyle.getSocialMarkerStyle() == null || dishStyle.getSocialMarkerStyle().isEmpty() || !z7 || !z3) {
            if (variation.getSocialMarkerText() == null || variation.getSocialMarkerText().isEmpty() || !z3) {
                return;
            }
            observableField2.f(variation.getSocialMarkerText());
            observableBoolean.f(true);
            return;
        }
        for (SocialMarkerStyle socialMarkerStyle : dishStyle.getSocialMarkerStyle()) {
            if (socialMarkerStyle != null && socialMarkerStyle.getSocialMarkerType() == this.f43449f.getSocialMarkerType()) {
                this.u.f(in.swiggy.android.dlsutils.e.c(socialMarkerStyle.getTextColor(), "text_color_high_emphasis"));
                LabelFont textStyle = socialMarkerStyle.getTextStyle();
                if (textStyle != null) {
                    this.v.f(androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(textStyle, DlsFontV2.V2Body3NeutralBold)));
                }
                this.t.f(socialMarkerStyle.getTitle());
                this.n.f(true);
                return;
            }
        }
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final Haptic P2() {
        return Haptic.Weak;
    }

    public final void V3(double d2) {
        Variation variation = this.f43449f;
        if (variation != null) {
            variation.mPrice = d2;
            boolean z = this.q;
            ObservableField observableField = this.f43453j;
            if (z) {
                observableField.f(kotlin.jvm.internal.m.Q(in.swiggy.android.dish.dishviewmodels.s.z(d2 / 100.0d)));
            } else {
                observableField.f(kotlin.jvm.internal.m.Q(variation.a()));
            }
        }
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final boolean g2() {
        return true;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        IFeatureFlags iFeatureFlags = this.y;
        if (iFeatureFlags != null) {
            this.x.f(Boolean.parseBoolean(iFeatureFlags.getValue("check_box_radio_btn_animation_enabled")));
        }
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.e
    public final void m1() {
        if (!this.f43450g.b && this.x.b) {
            this.w.f(true);
        }
    }
}
