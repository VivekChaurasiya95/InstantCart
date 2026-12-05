package in.swiggy.android.mxn.feature.stackedwidget.cta;

import androidx.appcompat.widget.a1;
import in.swiggy.android.apputils.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dlsutils.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.mxn.n;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaPresentation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.widget.commons.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.p0;
import kotlin.jvm.functions.d;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class a extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.c, in.swiggy.android.listingkit.interfaces.a {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public boolean E;
    public final i F;
    public final i G;
    public final in.swiggy.android.widget.commons.cardheader.b H;
    public final String I;
    public final x J;
    public final int K;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.stackedwidget.a f59139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f59140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f59141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f59142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f59143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f59144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59145j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f59146k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f59147l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f59148m;
    public final boolean n;
    public final in.swiggy.android.analytics.gtm.c o;
    public final BusinessLine p;
    public final float q;
    public final boolean r;
    public final boolean s;
    public final AnalyticsData t;
    public final ThemeType u;
    public final Integer v;
    public final TextColor w;
    public final String x;
    public final String y;
    public final boolean z;

    /* JADX WARN: Code duplicated, block: B:76:0x0161  */
    public a(in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVar, String str, String str2, String str3, String str4, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.analytics.interfaces.a aVar2, d dVar, String str5, Map map, boolean z, boolean z2, in.swiggy.android.analytics.gtm.c cVar2, BusinessLine businessLine, float f2, in.swiggy.android.differentialapps.b bVar, boolean z3, boolean z4, boolean z5, ThemeType themeType, boolean z6, boolean z7) {
        Integer numValueOf;
        String text;
        boolean z8;
        SeparatorConfig separatorConfigB;
        SeparatorConfig separatorConfigB2;
        i iVar;
        TextColor textColor;
        IconColor iconColorD0;
        in.swiggy.android.widget.commons.cardheader.b bVar2;
        CtaMetaInfo meta;
        CtaMetaInfo meta2;
        k kVar2 = kVar;
        aVar.getClass();
        str.getClass();
        str2.getClass();
        cVar.getClass();
        kVar2.getClass();
        aVar2.getClass();
        str5.getClass();
        businessLine.getClass();
        bVar.getClass();
        themeType.getClass();
        this.f59139d = aVar;
        this.f59140e = str;
        this.f59141f = str2;
        this.f59142g = str3;
        this.f59143h = str4;
        this.f59144i = kVar2;
        this.f59145j = aVar2;
        this.f59146k = dVar;
        this.f59147l = map;
        this.f59148m = z;
        this.n = z2;
        this.o = cVar2;
        this.p = businessLine;
        this.q = f2;
        this.r = z3;
        this.s = z4;
        Object objA = aVar.a();
        in.swiggy.android.widget.commons.cardheader.b bVar3 = null;
        CTA cta = objA instanceof CTA ? (CTA) objA : null;
        this.t = cta != null ? cta.getAnalytics() : null;
        this.u = (themeType == ThemeType.LIGHT || themeType == ThemeType.DEFAULT) ? ThemeType.INSTAMART_LIGHT : themeType;
        Integer numT3 = T3(f.colorPrimarySub);
        if (numT3 != null) {
            int iIntValue = numT3.intValue();
            Object objA2 = aVar.a();
            CTA cta2 = objA2 instanceof CTA ? (CTA) objA2 : null;
            String ctaBgColor = (cta2 == null || (meta2 = cta2.getMeta()) == null) ? null : meta2.getCtaBgColor();
            if (e.i(ctaBgColor)) {
                Integer numT4 = T3(e.f(ctaBgColor, "button_background_primary"));
                if (numT4 != null) {
                    iIntValue = numT4.intValue();
                }
            } else if (ctaBgColor != null && !StringsKt.T(ctaBgColor)) {
                iIntValue = com.facebook.appevents.internal.e.Q(ctaBgColor, iIntValue);
            }
            numValueOf = Integer.valueOf(iIntValue);
        } else {
            numValueOf = null;
        }
        this.v = numValueOf;
        this.w = z3 ? TextColor.GIFTABLE_SECONDARY : TextColor.COLOR_PRIMARY;
        String string = kVar2.getString(n.stacked_cta_a11y);
        if (aVar.a() instanceof CTA) {
            Object objA3 = aVar.a();
            objA3.getClass();
            text = ((CTA) objA3).getText();
        } else {
            text = null;
        }
        this.x = String.format(string, Arrays.copyOf(new Object[]{text, str5}, 2));
        this.y = kVar2.getString(w.open);
        this.z = z3 || z || z2;
        this.A = z3;
        boolean z9 = (businessLine != BusinessLine.Food || z3 || z || z2) ? false : true;
        this.B = z9;
        BusinessLine businessLine2 = BusinessLine.Dineout;
        if (businessLine == businessLine2) {
            Object objA4 = aVar.a();
            CTA cta3 = objA4 instanceof CTA ? (CTA) objA4 : null;
            if (((cta3 == null || (meta = cta3.getMeta()) == null) ? null : meta.getCtaPresentation()) == CtaPresentation.INLINE_TEXT) {
                z8 = true;
            } else {
                z8 = false;
            }
        } else {
            z8 = false;
        }
        this.C = z8;
        this.D = z8 && z5;
        i iVar2 = new i((z9 || (separatorConfigB = aVar.b()) == null) ? null : separatorConfigB.getTop(), cVar);
        this.F = iVar2;
        i iVar3 = new i((z9 || (separatorConfigB2 = aVar.b()) == null) ? null : separatorConfigB2.getBottom(), cVar);
        this.G = iVar3;
        Object objA5 = aVar.a();
        CTA cta4 = objA5 instanceof CTA ? (CTA) objA5 : null;
        if (cta4 != null) {
            if (businessLine == businessLine2) {
                iVar = iVar3;
                bVar2 = new in.swiggy.android.widget.commons.cardheader.b(cta4, null, aVar2, str, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new CtaDetailViewModel$ctaAction$1$1(0, this, a.class, "ctaClicked", "ctaClicked()V", 0), bVar, kVar2, cVar, businessLine, null, themeType, z6, z7, 8422);
                kVar2 = kVar;
            } else {
                iVar = iVar3;
                kVar2 = kVar;
                bVar2 = new in.swiggy.android.widget.commons.cardheader.b(cta4, null, aVar2, str, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, bVar, kVar2, null, null, null, null, false, false, 129510);
            }
            bVar3 = bVar2;
        } else {
            iVar = iVar3;
            iVar2 = iVar2;
        }
        this.H = bVar3;
        if (bVar3 != null && (textColor = (TextColor) bVar3.x.getF87262a()) != null && (iconColorD0 = in.swiggy.android.instamart_widgets.di.b.d0(textColor)) != null) {
            T3(iconColorD0.getColorAttr());
        }
        this.I = S3();
        this.J = new x(this, 16);
        this.K = iVar2.f69589j + iVar.f69589j + ((z || z2) ? kVar2.n(g.dimen_54dp) : kVar2.n(g.dimen_49dp));
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return "stacked_widgets_see_more";
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return "click-stacked-widgets-see-more";
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return "-";
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0034  */
    public final void R3() {
        ArrayList arrayListX;
        in.swiggy.android.analytics.gtm.c cVarS = this.o;
        if (cVarS != null) {
            Map map = cVarS.o;
            BusinessLine businessLine = this.p;
            businessLine.getClass();
            if (businessLine != BusinessLine.Instamart || map == null) {
                arrayListX = null;
            } else {
                HashMap mapR = a1.r(map);
                String str = this.f59140e;
                if (str != null) {
                    mapR.put("screenName", str);
                }
                arrayListX = n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
                mapR.remove("storeId");
                arrayListX.add(mapR);
            }
        } else {
            arrayListX = null;
        }
        in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVar = this.f59139d;
        if (aVar.a() != null && (aVar.a() instanceof CTA)) {
            Object objA = aVar.a();
            objA.getClass();
            CTA cta = (CTA) objA;
            this.f59146k.invoke(cta.getType(), cta.getLink(), null, arrayListX);
        }
        if (this.D) {
            onClick();
        } else {
            if (cVarS == null) {
                cVarS = this.f59145j.s(this.f59140e, "click-stacked-widgets-see-more", "-", 9999, this.I, this.f59147l);
            }
            this.f59145j.d(cVarS);
        }
        in.swiggy.android.listingkit.interfaces.c.d0(this, defpackage.w.m(this.f59141f, "-->", this.f59143h), null, null, 14);
    }

    public final String S3() {
        return m.r().c(p0.g(new Pair("property_type", defpackage.w.m(this.f59141f, "-->", this.f59143h)), new Pair("collection_id", this.f59142g)));
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return "collection";
    }

    public final Integer T3(int i2) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            failure = Integer.valueOf(this.f59144i.t(i2, u.j0(this.u)));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        return (Integer) failure;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer getPosition() {
        return 9999;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String j() {
        return this.f59140e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f59145j;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.t;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return S3();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.f59142g;
    }
}
