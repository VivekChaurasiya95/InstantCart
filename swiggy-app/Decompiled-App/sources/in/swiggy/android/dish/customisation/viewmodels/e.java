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
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishStyle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerStyle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.commonsui.ui.base.a implements in.swiggy.android.mvvm.recyclerview.adapter.f, in.swiggy.android.mvvm.recyclerview.adapter.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Addon f43414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f43415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f43416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableField f43417i = new ObservableField("");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f43418j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f43419k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f43420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f43421m;
    public final ObservableBoolean n;
    public final ObservableField o;
    public final ObservableBoolean p;
    public final ObservableBoolean q;
    public final ObservableBoolean r;
    public final boolean s;
    public final boolean t;
    public final ObservableBoolean u;
    public final ObservableBoolean v;
    public final ObservableField w;
    public final ObservableField x;
    public final IFeatureFlags y;

    public e(Addon addon, boolean z, boolean z2, boolean z3, boolean z4, DishStyle dishStyle, in.swiggy.android.differentialapps.b bVar, IFeatureFlags iFeatureFlags) {
        boolean z5;
        ObservableField observableField = new ObservableField(1);
        this.f43421m = observableField;
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.n = observableBoolean;
        ObservableField observableField2 = new ObservableField("");
        this.o = observableField2;
        ObservableBoolean observableBoolean2 = new ObservableBoolean(false);
        this.p = observableBoolean2;
        ObservableBoolean observableBoolean3 = new ObservableBoolean(true);
        this.q = new ObservableBoolean(false);
        this.r = new ObservableBoolean(false);
        this.u = new ObservableBoolean(false);
        this.v = new ObservableBoolean(false);
        this.w = new ObservableField(TextColor.COLOR_SWIGGY_ONE);
        this.x = new ObservableField(TextStyleV2.BODY3_NEUTRAL_BOLD);
        this.y = iFeatureFlags;
        observableBoolean3.f(z4);
        this.f43414f = addon;
        this.s = z;
        this.t = z2;
        this.f43415g = new ObservableBoolean(false);
        ObservableBoolean observableBoolean4 = new ObservableBoolean(addon.mIsEnabled && addon.mIsInStock);
        this.f43416h = observableBoolean4;
        double d2 = addon.mPrice;
        if (z2) {
            this.f43418j = new ObservableField(kotlin.jvm.internal.m.Q("+".concat(in.swiggy.android.dish.dishviewmodels.s.z(d2 / 100.0d))));
        } else {
            this.f43418j = new ObservableField(kotlin.jvm.internal.m.Q("+".concat(in.swiggy.android.dish.dishviewmodels.s.y(d2 / 100.0d))));
        }
        ObservableBoolean observableBoolean5 = new ObservableBoolean(true);
        this.f43420l = observableBoolean5;
        if (z) {
            z5 = addon.mIsEnabled && addon.mIsInStock;
            observableBoolean5.f(observableBoolean4.b);
            if (z3 && observableBoolean5.b) {
                observableBoolean5.f(false);
                observableBoolean.f(true);
            }
        } else {
            z5 = true;
        }
        this.f43419k = new ObservableBoolean(z5);
        if (observableBoolean4.b) {
            observableField.f(1);
        } else {
            observableField.f(2);
        }
        SocialMarkerType socialMarkerType = addon.socialMarkerType;
        boolean z6 = (socialMarkerType == null || socialMarkerType == SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID) ? false : true;
        if (dishStyle != null && dishStyle.getSocialMarkerStyle() != null && !dishStyle.getSocialMarkerStyle().isEmpty() && z6 && observableBoolean3.b) {
            for (SocialMarkerStyle socialMarkerStyle : dishStyle.getSocialMarkerStyle()) {
                if (socialMarkerStyle != null && socialMarkerStyle.getSocialMarkerType() == this.f43414f.socialMarkerType) {
                    this.w.f(in.swiggy.android.dlsutils.e.c(socialMarkerStyle.getTextColor(), "text_color_high_emphasis"));
                    LabelFont textStyle = socialMarkerStyle.getTextStyle();
                    if (textStyle != null) {
                        this.x.f(androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(textStyle, DlsFontV2.V2Body3NeutralBold)));
                    }
                    this.o.f(socialMarkerStyle.getTitle());
                    this.p.f(true);
                    break;
                }
            }
        } else {
            String str = addon.socialMarkerText;
            if (str != null && !str.isEmpty() && observableBoolean3.b) {
                observableField2.f(addon.socialMarkerText);
                observableBoolean2.f(true);
            }
        }
        ObservableBoolean observableBoolean6 = this.u;
        bVar.getClass();
        ThemeType themeType = ThemeType.DEFAULT;
        observableBoolean6.f(themeType == ThemeType.POP);
        this.v.f(themeType == ThemeType.TOING);
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final Haptic P2() {
        return Haptic.Weak;
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final boolean g2() {
        return true;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        final androidx.databinding.n[] nVarArr = {this.f43415g};
        this.f43417i = new ObservableField<String>(nVarArr) { // from class: in.swiggy.android.dish.customisation.viewmodels.AddonViewModel$1
            @Override // androidx.databinding.ObservableField
            public final Object e() {
                return this.f43397c.f43415g.b ? "deselect" : "select";
            }
        };
        IFeatureFlags iFeatureFlags = this.y;
        if (iFeatureFlags != null) {
            this.q.f(Boolean.parseBoolean(iFeatureFlags.getValue("check_box_radio_btn_animation_enabled")));
        }
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.e
    public final void m1() {
        if (!this.f43415g.b && this.q.b) {
            this.r.f(true);
        }
    }
}
