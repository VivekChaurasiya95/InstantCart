package in.swiggy.android.widget.instamart.item.grid.viewModel;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.model.LabelFont;

/* JADX INFO: loaded from: classes8.dex */
public final class b2 implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74167a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f74168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f74169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74170e;

    public b2(String str, double d2, String str2, String str3, boolean z) {
        String strConcat;
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L0;
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f74167a = str;
        this.b = z;
        LabelFont.INSTANCE.getClass();
        LabelFont labelFontA = LabelFont.Companion.a(str2);
        this.f74168c = (labelFontA == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontA, DlsFontV2.V2Body2NeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY2_NEUTRAL_MEDIUM : textStyleV2L0;
        this.f74169d = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(str3, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        if (d2 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            strConcat = androidx.camera.camera2.internal.l.i((int) d2, "₹");
        } else {
            strConcat = "-".concat("₹" + ((int) Math.abs(d2)));
        }
        this.f74170e = strConcat;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
