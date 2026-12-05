package in.swiggy.android.widget.commons.cardheader;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.listingkit.interfaces.r;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CollapseConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.u;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements r {
    public final boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CTA f69527a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f69529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f69530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f69531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CollapseConfig f69532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f69533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f69534i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f69535j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final BusinessLine f69536k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ThemeType f69537l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dls.theme.ThemeType f69538m;
    public final boolean n;
    public final boolean o;
    public boolean p;
    public final String q;
    public final String r;
    public final String s;
    public final Lazy t;
    public final TextColor u;
    public final Lazy v;
    public final Integer w;
    public final Lazy x;
    public final LabelFont y;
    public final Integer z;

    /* JADX WARN: Code duplicated, block: B:75:0x011e  */
    /* JADX WARN: Multi-variable type inference failed */
    public b(CTA cta, String str, in.swiggy.android.analytics.interfaces.a aVar, String str2, float f2, CollapseConfig collapseConfig, Function0 function0, Function0 function1, in.swiggy.android.differentialapps.b bVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, BusinessLine businessLine, ThemeType themeType, in.swiggy.android.dls.theme.ThemeType themeType2, boolean z, boolean z2, int i2) {
        Integer numValueOf;
        CtaMetaInfo meta;
        LabelFont ctaTextFont;
        CtaMetaInfo meta2;
        String ctaTextColor;
        CtaMetaInfo meta3;
        String str3 = (i2 & 2) != 0 ? null : str;
        float f3 = (i2 & 32) != 0 ? 16.0f : f2;
        CollapseConfig collapseConfig2 = (i2 & 64) != 0 ? null : collapseConfig;
        Function0 function2 = (i2 & 128) != 0 ? null : function0;
        Function0 function3 = (i2 & 256) != 0 ? null : function1;
        in.swiggy.android.commons.utils.contextservice.c cVar2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : cVar;
        BusinessLine businessLine2 = (i2 & 4096) != 0 ? BusinessLine.Food : businessLine;
        ThemeType themeType3 = (i2 & 8192) != 0 ? ThemeType.THEME_TYPE_LIGHT : themeType;
        in.swiggy.android.dls.theme.ThemeType themeType4 = (i2 & 16384) != 0 ? null : themeType2;
        Object[] objArr = 0;
        boolean z3 = (32768 & i2) != 0 ? false : z;
        boolean z4 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? false : z2;
        aVar.getClass();
        str2.getClass();
        bVar.getClass();
        kVar.getClass();
        businessLine2.getClass();
        themeType3.getClass();
        this.f69527a = cta;
        this.b = str3;
        this.f69528c = "impression-image-card-see-all";
        this.f69529d = aVar;
        this.f69530e = str2;
        this.f69531f = f3;
        this.f69532g = collapseConfig2;
        this.f69533h = function2;
        this.f69534i = function3;
        this.f69535j = cVar2;
        this.f69536k = businessLine2;
        this.f69537l = themeType3;
        this.f69538m = themeType4;
        this.n = z3;
        this.o = z4;
        this.q = str3;
        this.r = str3;
        this.s = cta != null ? cta.getText() : null;
        final Object[] objArr2 = objArr == true ? 1 : 0;
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.commons.cardheader.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CtaMetaInfo meta4;
                String ctaImage;
                String str4;
                String type;
                CtaMetaInfo meta5;
                String ctaTextColor2;
                int i3 = objArr2;
                boolean zEqualsIgnoreCase = false;
                b bVar2 = this.b;
                switch (i3) {
                    case 0:
                        CTA cta2 = bVar2.f69527a;
                        if (cta2 == null || (meta4 = cta2.getMeta()) == null || (ctaImage = meta4.getCtaImage()) == null) {
                            return null;
                        }
                        if (StringsKt.T(ctaImage)) {
                            ctaImage = null;
                        }
                        if (ctaImage == null) {
                            return null;
                        }
                        boolean z5 = bVar2.f69536k == BusinessLine.Dineout && bVar2.n;
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = bVar2.f69535j;
                        if (cVar3 == null) {
                            return null;
                        }
                        try {
                            str4 = StringsKt.K(ctaImage, "https://media-assets.swiggy.com/swiggy/image/upload/", false) ? (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(ctaImage, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null)) : ctaImage;
                        } catch (Exception unused) {
                        }
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar3).x(-1, -1, str4, bVar2.f69536k, z5, z5 && bVar2.o);
                    case 1:
                        CTA cta3 = bVar2.f69527a;
                        if (cta3 != null && (type = cta3.getType()) != null) {
                            zEqualsIgnoreCase = type.equalsIgnoreCase(u.CTA_TYPE_SHOPPING_LIST);
                        }
                        return Boolean.valueOf(zEqualsIgnoreCase);
                    default:
                        CTA cta4 = bVar2.f69527a;
                        TextColor textColor = bVar2.u;
                        if (cta4 == null || (meta5 = cta4.getMeta()) == null || (ctaTextColor2 = meta5.getCtaTextColor()) == null) {
                            return textColor;
                        }
                        TextColor textColorG = ctaTextColor2.length() > 0 ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(ctaTextColor2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : textColor;
                        return textColorG == null ? textColor : textColorG;
                }
            }
        });
        this.u = TextColor.SPECIAL_BUTTON_TEXT;
        final int i3 = 1;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.commons.cardheader.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CtaMetaInfo meta4;
                String ctaImage;
                String str4;
                String type;
                CtaMetaInfo meta5;
                String ctaTextColor2;
                int i4 = i3;
                boolean zEqualsIgnoreCase = false;
                b bVar2 = this.b;
                switch (i4) {
                    case 0:
                        CTA cta2 = bVar2.f69527a;
                        if (cta2 == null || (meta4 = cta2.getMeta()) == null || (ctaImage = meta4.getCtaImage()) == null) {
                            return null;
                        }
                        if (StringsKt.T(ctaImage)) {
                            ctaImage = null;
                        }
                        if (ctaImage == null) {
                            return null;
                        }
                        boolean z5 = bVar2.f69536k == BusinessLine.Dineout && bVar2.n;
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = bVar2.f69535j;
                        if (cVar3 == null) {
                            return null;
                        }
                        try {
                            str4 = StringsKt.K(ctaImage, "https://media-assets.swiggy.com/swiggy/image/upload/", false) ? (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(ctaImage, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null)) : ctaImage;
                        } catch (Exception unused) {
                        }
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar3).x(-1, -1, str4, bVar2.f69536k, z5, z5 && bVar2.o);
                    case 1:
                        CTA cta3 = bVar2.f69527a;
                        if (cta3 != null && (type = cta3.getType()) != null) {
                            zEqualsIgnoreCase = type.equalsIgnoreCase(u.CTA_TYPE_SHOPPING_LIST);
                        }
                        return Boolean.valueOf(zEqualsIgnoreCase);
                    default:
                        CTA cta4 = bVar2.f69527a;
                        TextColor textColor = bVar2.u;
                        if (cta4 == null || (meta5 = cta4.getMeta()) == null || (ctaTextColor2 = meta5.getCtaTextColor()) == null) {
                            return textColor;
                        }
                        TextColor textColorG = ctaTextColor2.length() > 0 ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(ctaTextColor2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : textColor;
                        return textColorG == null ? textColor : textColorG;
                }
            }
        });
        if (cta != null && (meta3 = cta.getMeta()) != null && (ctaBgColor = meta3.getCtaBgColor()) != null) {
            String ctaBgColor = StringsKt.T(ctaBgColor) ? null : ctaBgColor;
            if (ctaBgColor != null) {
                com.facebook.appevents.internal.e.Q(ctaBgColor, 0);
            }
        }
        if (cta == null || (meta2 = cta.getMeta()) == null || (ctaTextColor = meta2.getCtaTextColor()) == null) {
            numValueOf = null;
        } else {
            Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
            if (!patternCompile.matcher(ctaTextColor).matches() && !patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(ctaTextColor)).matches()) {
                ctaTextColor = null;
            }
            if (ctaTextColor != null) {
                numValueOf = Integer.valueOf(com.facebook.appevents.internal.e.Q(ctaTextColor, 0));
            } else {
                numValueOf = null;
            }
        }
        this.w = numValueOf;
        final int i4 = 2;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.commons.cardheader.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CtaMetaInfo meta4;
                String ctaImage;
                String str4;
                String type;
                CtaMetaInfo meta5;
                String ctaTextColor2;
                int i5 = i4;
                boolean zEqualsIgnoreCase = false;
                b bVar2 = this.b;
                switch (i5) {
                    case 0:
                        CTA cta2 = bVar2.f69527a;
                        if (cta2 == null || (meta4 = cta2.getMeta()) == null || (ctaImage = meta4.getCtaImage()) == null) {
                            return null;
                        }
                        if (StringsKt.T(ctaImage)) {
                            ctaImage = null;
                        }
                        if (ctaImage == null) {
                            return null;
                        }
                        boolean z5 = bVar2.f69536k == BusinessLine.Dineout && bVar2.n;
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = bVar2.f69535j;
                        if (cVar3 == null) {
                            return null;
                        }
                        try {
                            str4 = StringsKt.K(ctaImage, "https://media-assets.swiggy.com/swiggy/image/upload/", false) ? (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(ctaImage, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null)) : ctaImage;
                        } catch (Exception unused) {
                        }
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar3).x(-1, -1, str4, bVar2.f69536k, z5, z5 && bVar2.o);
                    case 1:
                        CTA cta3 = bVar2.f69527a;
                        if (cta3 != null && (type = cta3.getType()) != null) {
                            zEqualsIgnoreCase = type.equalsIgnoreCase(u.CTA_TYPE_SHOPPING_LIST);
                        }
                        return Boolean.valueOf(zEqualsIgnoreCase);
                    default:
                        CTA cta4 = bVar2.f69527a;
                        TextColor textColor = bVar2.u;
                        if (cta4 == null || (meta5 = cta4.getMeta()) == null || (ctaTextColor2 = meta5.getCtaTextColor()) == null) {
                            return textColor;
                        }
                        TextColor textColorG = ctaTextColor2.length() > 0 ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(ctaTextColor2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : textColor;
                        return textColorG == null ? textColor : textColorG;
                }
            }
        });
        this.y = (cta == null || (meta = cta.getMeta()) == null || (ctaTextFont = meta.getCtaTextFont()) == null) ? LabelFont.DlsButtonBT4 : ctaTextFont;
        this.z = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.v(collapseConfig2 != null ? collapseConfig2.getCollapseIcon() : null);
        this.A = collapseConfig2 != null ? collapseConfig2.getEnabled() : false;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.r;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.p;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.f69528c;
    }

    public final CTA a() {
        return this.f69527a;
    }

    public final CollapseConfig b() {
        return this.f69532g;
    }

    public final in.swiggy.android.dls.theme.ThemeType c() {
        return this.f69538m;
    }

    public final float d() {
        return this.f69531f;
    }

    public final String e() {
        return this.b;
    }

    public final Function0 f() {
        return this.f69533h;
    }

    public final ThemeType g() {
        return this.f69537l;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return null;
    }

    public final void h() {
        Function0 function0;
        CTA cta = this.f69527a;
        if ((cta != null ? cta.getLink() : null) == null || (function0 = this.f69534i) == null) {
            return;
        }
        function0.invoke();
    }

    public final void i() {
        m(null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.f69530e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.p = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f69529d;
    }
}
