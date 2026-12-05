package in.swiggy.android.commonsui.ui.fragment;

import android.os.Bundle;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commonsui.utils.PaddingComposition;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f32442a;
    public final CharSequence b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f32444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f32445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f32446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f32447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f32448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f32449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f32450j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f32451k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f32452l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f32453m;
    public final ObservableField n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableField s;
    public final ObservableInt t;
    public final h u;
    public final h v;

    /* JADX WARN: Type inference failed for: r1v1, types: [in.swiggy.android.commonsui.ui.fragment.h] */
    /* JADX WARN: Type inference failed for: r1v2, types: [in.swiggy.android.commonsui.ui.fragment.h] */
    public i(Bundle bundle, Function0 function0) {
        int i2;
        DlsFont dlsFont;
        DlsFont dlsFont2;
        this.f32442a = function0;
        ObservableInt observableInt = new ObservableInt(0);
        this.f32446f = observableInt;
        ObservableInt observableInt2 = new ObservableInt(0);
        this.f32447g = observableInt2;
        ObservableInt observableInt3 = new ObservableInt(0);
        this.f32448h = observableInt3;
        ObservableInt observableInt4 = new ObservableInt(8);
        this.f32449i = observableInt4;
        ObservableInt observableInt5 = new ObservableInt(8);
        this.f32450j = observableInt5;
        ObservableInt observableInt6 = new ObservableInt(8);
        this.f32451k = observableInt6;
        this.f32453m = new MutableLiveData(-1);
        ObservableField observableField = new ObservableField();
        this.n = observableField;
        ObservableField observableField2 = new ObservableField(ThemeType.DEFAULT);
        this.o = observableField2;
        ObservableField observableField3 = new ObservableField();
        this.p = observableField3;
        ObservableField observableField4 = new ObservableField();
        this.q = observableField4;
        ObservableField observableField5 = new ObservableField(in.swiggy.android.widget.clustercard.di.a.L(DlsFont.Header4));
        this.r = observableField5;
        ObservableField observableField6 = new ObservableField(in.swiggy.android.widget.clustercard.di.a.L(DlsFont.Body2Regular));
        this.s = observableField6;
        ObservableInt observableInt7 = new ObservableInt(8388611);
        this.t = observableInt7;
        if (bundle != null) {
            bundle.getInt("mode");
            this.f32443c = bundle.getString("dialogTitleString");
            this.b = bundle.getCharSequence("dialogMessageString");
            this.f32444d = bundle.getString("positiveTextString");
            this.f32445e = bundle.getString("negativeTextString");
            boolean z = bundle.getBoolean("hideNegativeButton", false);
            boolean z2 = bundle.getBoolean("verticalButtonEnabled", false);
            observableInt4.f(z2 ? 0 : 8);
            observableInt.f((z || z2) ? 4 : 0);
            boolean z3 = bundle.getBoolean("hidePositiveButton", false);
            observableInt2.f((z3 || z2) ? 4 : 0);
            observableInt6.f(!z3 ? 0 : 8);
            observableInt5.f(!z ? 0 : 8);
            if (bundle.containsKey("paddingComposition")) {
                Serializable serializable = bundle.getSerializable("paddingComposition");
                if (serializable instanceof PaddingComposition) {
                    androidx.activity.a.z(serializable);
                    throw null;
                }
            }
            if (bundle.containsKey("roundedCornerRequired")) {
                bundle.getBoolean("roundedCornerRequired");
            }
            if (bundle.containsKey("headerMargin")) {
                Serializable serializable2 = bundle.getSerializable("headerMargin");
                if (serializable2 instanceof PaddingComposition) {
                    androidx.activity.a.z(serializable2);
                    throw null;
                }
            }
            if (bundle.containsKey("finishActivity")) {
                bundle.getBoolean("finishActivity");
            }
            if (bundle.containsKey("showFullWidthPositiveButton") && bundle.getBoolean("showFullWidthPositiveButton")) {
                i2 = 8;
                observableInt.f(8);
            } else {
                i2 = 8;
            }
            if (bundle.containsKey("showFullWidthNegativeButton") && bundle.getBoolean("showFullWidthNegativeButton")) {
                observableInt2.f(i2);
            }
            if (bundle.containsKey("closeButtonVisibility") && !bundle.getBoolean("closeButtonVisibility")) {
                observableInt3.f(i2);
            }
            if (bundle.containsKey("disableBackPress")) {
                this.f32452l = bundle.getBoolean("disableBackPress");
            }
            if (bundle.containsKey("themeType")) {
                Serializable serializable3 = bundle.getSerializable("themeType");
                ThemeType themeType = serializable3 instanceof ThemeType ? (ThemeType) serializable3 : null;
                if (themeType == ThemeType.POP) {
                    observableField.f(new in.swiggy.android.dls.button.a(in.swiggy.android.commonsui.ui.g.dimen_1_5dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
                    observableField2.f(themeType);
                } else if (themeType == ThemeType.INSTAMART_LIGHT || themeType == ThemeType.TOING) {
                    observableField2.f(themeType);
                }
            }
            if (bundle.containsKey("headerImageUrl")) {
                observableField3.f(bundle.getString("headerImageUrl"));
                observableField4.f(Boolean.TRUE);
            }
            if (bundle.containsKey("titleFontStyle") && (dlsFont2 = (DlsFont) CollectionsKt.W(bundle.getInt("titleFontStyle", -1), DlsFont.getEntries())) != null) {
                observableField5.f(in.swiggy.android.widget.clustercard.di.a.L(dlsFont2));
            }
            if (bundle.containsKey("subtitleFontStyle") && (dlsFont = (DlsFont) CollectionsKt.W(bundle.getInt("subtitleFontStyle", -1), DlsFont.getEntries())) != null) {
                observableField6.f(in.swiggy.android.widget.clustercard.di.a.L(dlsFont));
            }
            if (bundle.containsKey("textGravity")) {
                observableInt7.f(bundle.getInt("textGravity", 8388611));
            }
        }
        final int i3 = 0;
        this.u = new Function0(this) { // from class: in.swiggy.android.commonsui.ui.fragment.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                i iVar = this.b;
                switch (i4) {
                    case 0:
                        iVar.f32453m.setValue(1);
                        break;
                    default:
                        iVar.f32453m.setValue(0);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i4 = 1;
        this.v = new Function0(this) { // from class: in.swiggy.android.commonsui.ui.fragment.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                i iVar = this.b;
                switch (i5) {
                    case 0:
                        iVar.f32453m.setValue(1);
                        break;
                    default:
                        iVar.f32453m.setValue(0);
                        break;
                }
                return Unit.f87273a;
            }
        };
    }
}
