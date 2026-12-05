package in.swiggy.android.feature.print.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.print.data.z f49769a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.feature.print.d f49770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f49771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f49772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f49773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f49774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f49775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f49776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f49777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f49778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f49779l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f49780m;
    public final Lazy n;
    public final Lazy o;

    public b0(in.swiggy.android.tejas.print.data.z zVar, BusinessLine businessLine) {
        zVar.getClass();
        businessLine.getClass();
        this.f49769a = zVar;
        this.b = businessLine;
        this.f49773f = new ObservableBoolean(zVar.h());
        this.f49774g = zVar.f();
        this.f49775h = zVar.e();
        this.f49776i = new ObservableField();
        this.f49777j = new ObservableField();
        this.f49778k = new ObservableField();
        this.f49779l = new ObservableField("");
        final int i2 = 0;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.print.viewmodels.a0
            public final /* synthetic */ b0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b0 b0Var = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = b0Var.f49772e;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.android.dash.g.bg_top_label_eta_dash, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar = b0Var.f49771d;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, b0Var.b, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        final int i3 = 1;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.print.viewmodels.a0
            public final /* synthetic */ b0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b0 b0Var = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = b0Var.f49772e;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.android.dash.g.bg_top_label_eta_dash, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar = b0Var.f49771d;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, b0Var.b, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
    }

    public final void a() {
        in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.p;
        boolean z = this.f49773f.b;
        ObservableField observableField = this.f49779l;
        ObservableField observableField2 = this.f49777j;
        ObservableField observableField3 = this.f49778k;
        in.swiggy.android.dls.cardcontainer.h hVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
        in.swiggy.android.tejas.print.data.z zVar = this.f49769a;
        ObservableField observableField4 = this.f49776i;
        if (!z) {
            observableField4.f(new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.DIVIDER_COLOR), fVar, hVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
            observableField3.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            observableField2.f(TextColor.TEXT_COLOR_LOW_EMPHASIS);
            observableField.f(zVar.a());
            return;
        }
        String strB = zVar.b();
        CardThemeColor cardThemeColorA = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
        cardThemeColorA.getClass();
        if (Intrinsics.e(strB, "button_background_secondary")) {
            cardThemeColorA = CardThemeColor.COLOR_BACKGROUND_BUTTON_SECONDARY;
        } else if (!Intrinsics.e(strB, "background_primary")) {
            cardThemeColorA = in.swiggy.android.dlsutils.a.a(strB, cardThemeColorA);
        }
        observableField4.f(new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(cardThemeColorA), fVar, hVar, CardThemeColor.COLOR_PRIMARY_SUB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        observableField3.f(TextColor.COLOR_PRIMARY);
        observableField2.f(TextColor.TEXT_COLOR_MED_EMPHASIS);
        observableField.f(zVar.c());
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        a();
    }
}
