package in.swiggy.android.widget.commons.cardheader;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.a0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.referral.y;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends in.swiggy.android.widget.commons.d {
    public final boolean A;
    public final int B;
    public final int C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final int G;
    public final TextColor H;
    public final TextColor I;
    public final in.swiggy.android.mvvm.utils.e J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.f f69546a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f69547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f69548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f69549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f69550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f69551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f69552h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ThemeType f69553i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f69554j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f69555k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LabelFont f69556l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LabelFont f69557m;
    public boolean n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final Lazy s;
    public final Lazy t;
    public final boolean u;
    public final boolean v;
    public final Lazy w;
    public final Lazy x;
    public final boolean y;
    public final boolean z;

    /* JADX WARN: Code duplicated, block: B:77:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:96:0x020c  */
    public g(in.swiggy.android.tejas.feature.home.model.f fVar, in.swiggy.android.commons.utils.contextservice.c cVar, final k kVar, final in.swiggy.android.commonsui.view.fonts.d dVar, int i2, int i3, int i4, int i5, BusinessLine businessLine, IFeatureFlags iFeatureFlags, ThemeType themeType) {
        int iN;
        int iN2;
        String strN;
        String strH;
        Dimension width;
        Dimension height;
        String value;
        fVar.getClass();
        cVar.getClass();
        kVar.getClass();
        dVar.getClass();
        businessLine.getClass();
        this.f69546a = fVar;
        this.b = cVar;
        this.f69547c = i2;
        this.f69548d = i3;
        this.f69549e = i4;
        this.f69550f = i5;
        this.f69551g = businessLine;
        this.f69552h = iFeatureFlags;
        this.f69553i = themeType;
        this.f69554j = Boolean.parseBoolean((iFeatureFlags == null || (value = iFeatureFlags.getValue("wp_header_title_wrap_content")) == null) ? v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : value);
        final int i6 = 0;
        this.f69555k = 0;
        LabelFont labelFontO = fVar.o();
        labelFontO = labelFontO == null ? LabelFont.DlsHeader5 : labelFontO;
        this.f69556l = labelFontO;
        LabelFont labelFontI = fVar.i();
        labelFontI = labelFontI == null ? LabelFont.DlsBody1Regular : labelFontI;
        this.f69557m = labelFontI;
        in.swiggy.android.widget.clustercard.di.a.L(in.swiggy.android.instamart_widgets.di.b.Z(labelFontO, null));
        in.swiggy.android.widget.clustercard.di.a.L(in.swiggy.android.instamart_widgets.di.b.Z(labelFontI, null));
        this.o = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp);
        this.p = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_22dp);
        ItemStyle itemStyleC = fVar.c();
        this.q = F0((itemStyleC == null || (height = itemStyleC.getHeight()) == null) ? 0 : (int) height.getValue());
        ItemStyle itemStyleC2 = fVar.c();
        this.r = F0((itemStyleC2 == null || (width = itemStyleC2.getWidth()) == null) ? 0 : (int) width.getValue());
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.commons.cardheader.d
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                g gVar = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.tejas.feature.home.model.f fVar2 = gVar.f69546a;
                        boolean z = false;
                        if (StringsKt.K(fVar2.m(), "[[", false) && StringsKt.K(fVar2.m(), "]]", false)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        return Integer.valueOf(gVar.f69549e + gVar.f69547c + gVar.B + gVar.C + gVar.G);
                }
            }
        });
        this.t = LazyKt.lazy(new y(21, this, kVar, dVar));
        this.u = fVar.f();
        this.v = com.google.android.play.core.appupdate.b.v0(fVar.g());
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.commons.cardheader.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                in.swiggy.android.commonsui.view.fonts.d dVar2 = dVar;
                g gVar = this.b;
                switch (i7) {
                    case 0:
                        String strD = gVar.f69546a.d();
                        if (strD == null) {
                            return null;
                        }
                        Pattern pattern = a0.f32549a;
                        return a0.a(strD, dVar2);
                    default:
                        Pattern pattern2 = a0.f32549a;
                        return a0.a(gVar.f69546a.g(), dVar2);
                }
            }
        });
        final int i7 = 1;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.commons.cardheader.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                in.swiggy.android.commonsui.view.fonts.d dVar2 = dVar;
                g gVar = this.b;
                switch (i8) {
                    case 0:
                        String strD = gVar.f69546a.d();
                        if (strD == null) {
                            return null;
                        }
                        Pattern pattern = a0.f32549a;
                        return a0.a(strD, dVar2);
                    default:
                        Pattern pattern2 = a0.f32549a;
                        return a0.a(gVar.f69546a.g(), dVar2);
                }
            }
        });
        this.y = com.google.android.play.core.appupdate.b.v0(fVar.b());
        String strK = fVar.k();
        this.z = !(strK == null || StringsKt.T(strK));
        this.A = com.google.android.play.core.appupdate.b.v0(fVar.d());
        Integer numP = fVar.p();
        if ((numP != null ? numP.intValue() : 0) > 0) {
            Integer numP2 = fVar.p();
            iN = F0(numP2 != null ? numP2.intValue() : 19);
        } else {
            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_19dp);
        }
        this.B = iN;
        Integer numJ = fVar.j();
        if ((numJ != null ? numJ.intValue() : 0) > 0) {
            Integer numJ2 = fVar.j();
            iN2 = F0(numJ2 != null ? numJ2.intValue() : 15);
        } else {
            iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
        }
        this.C = iN2;
        this.D = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.commons.cardheader.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i8 = i6;
                k kVar2 = kVar;
                g gVar = this.b;
                switch (i8) {
                    case 0:
                        iQ = com.facebook.appevents.internal.e.Q(gVar.f69546a.n(), kVar2.a(in.swiggy.android.commonsui.ui.f.blackGrape90));
                        break;
                    default:
                        iQ = com.facebook.appevents.internal.e.Q(gVar.f69546a.h(), kVar2.a(in.swiggy.android.commonsui.ui.f.blackGrape70));
                        break;
                }
                return Integer.valueOf(iQ);
            }
        });
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.commons.cardheader.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i8 = i7;
                k kVar2 = kVar;
                g gVar = this.b;
                switch (i8) {
                    case 0:
                        iQ = com.facebook.appevents.internal.e.Q(gVar.f69546a.n(), kVar2.a(in.swiggy.android.commonsui.ui.f.blackGrape90));
                        break;
                    default:
                        iQ = com.facebook.appevents.internal.e.Q(gVar.f69546a.h(), kVar2.a(in.swiggy.android.commonsui.ui.f.blackGrape70));
                        break;
                }
                return Integer.valueOf(iQ);
            }
        });
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.commons.cardheader.d
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                g gVar = this.b;
                switch (i8) {
                    case 0:
                        in.swiggy.android.tejas.feature.home.model.f fVar2 = gVar.f69546a;
                        boolean z = false;
                        if (StringsKt.K(fVar2.m(), "[[", false) && StringsKt.K(fVar2.m(), "]]", false)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        return Integer.valueOf(gVar.f69549e + gVar.f69547c + gVar.B + gVar.C + gVar.G);
                }
            }
        });
        Integer numL = fVar.l();
        this.G = F0(numL != null ? numL.intValue() : 4);
        String strN2 = fVar.n();
        if (strN2 == null || StringsKt.T(strN2)) {
            strN = "text_color_highest_emphasis";
        } else {
            String strN3 = fVar.n();
            Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
            if (strN3 != null && (patternCompile.matcher(strN3).matches() || patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(strN3)).matches())) {
                strN = "text_color_highest_emphasis";
            } else {
                strN = fVar.n();
            }
        }
        String strH2 = fVar.h();
        if (strH2 == null || StringsKt.T(strH2)) {
            strH = "text_color_med_emphasis";
        } else {
            String strH3 = fVar.h();
            Pattern patternCompile2 = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
            if (strH3 == null || (!patternCompile2.matcher(strH3).matches() && !patternCompile2.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(strH3)).matches())) {
                i7 = 0;
            }
            if (i7 == 0) {
                strH = fVar.h();
            } else {
                strH = "text_color_med_emphasis";
            }
        }
        int iF = in.swiggy.android.dlsutils.e.f(strN, "button_background_primary");
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        this.H = in.swiggy.android.dlsutils.e.g(iF, textColor);
        this.I = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strH, "button_background_primary"), textColor);
        this.J = new in.swiggy.android.mvvm.utils.e(new in.swiggy.android.mvvm.utils.d(in.swiggy.android.dlsutils.e.f(strN, "button_background_primary"), 28), new in.swiggy.android.mvvm.utils.d(in.swiggy.android.dlsutils.e.f(strN, "button_background_primary"), 0));
    }

    public final int F0(int i2) {
        return com.google.android.play.core.appupdate.b.Q(i2, ((in.swiggy.android.commons.utils.contextservice.b) this.b).f31949a);
    }

    public final int I0() {
        return ((Number) this.F.getF87262a()).intValue();
    }

    public /* synthetic */ g(in.swiggy.android.tejas.feature.home.model.f fVar, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, int i2, int i3, int i4, int i5, BusinessLine businessLine, IFeatureFlags iFeatureFlags, int i6) {
        this(fVar, cVar, kVar, dVar, i2, i3, i4, i5, businessLine, (i6 & 512) != 0 ? null : iFeatureFlags, (ThemeType) null);
    }
}
