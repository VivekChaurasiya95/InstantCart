package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import androidx.databinding.ObservableBoolean;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tab f59229a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f59231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f59233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.g f59234g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.stackedwidget.i f59235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f59236i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f59237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ThemeType f59238k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o f59239l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f59240m;
    public final Lazy n;

    public c(Tab tab, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commonsui.utils.dls.a aVar2, in.swiggy.android.commonsui.utils.dls.g gVar, in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVar, int i2, int i3, ThemeType themeType, o oVar) {
        tab.getClass();
        aVar.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        iVar.getClass();
        themeType.getClass();
        this.f59229a = tab;
        this.b = analyticsData;
        this.f59230c = aVar;
        this.f59231d = kVar;
        this.f59232e = cVar;
        this.f59233f = aVar2;
        this.f59234g = gVar;
        this.f59235h = iVar;
        this.f59236i = i2;
        this.f59237j = i3;
        this.f59238k = themeType;
        this.f59239l = oVar;
        this.f59240m = new ObservableBoolean(tab.isSelected());
        this.n = LazyKt.lazy(new l(this, 2));
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public final Tab E() {
        return this.f59229a;
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public final void N(boolean z) {
        this.f59229a.setSelected(z);
        this.f59240m.f(z);
    }

    public final Integer a(Dimension dimension) {
        Integer numValueOf;
        if (dimension != null) {
            if (dimension.getValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                dimension = null;
            }
            if (dimension != null) {
                int i2 = b.f59228a[dimension.getType().ordinal()];
                in.swiggy.android.commons.utils.contextservice.c cVar = this.f59232e;
                if (i2 == 1) {
                    return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(dimension.getValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
                }
                if (i2 != 2) {
                    return null;
                }
                switch (b.b[dimension.getReference().ordinal()]) {
                    case 1:
                        numValueOf = Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d());
                        break;
                    case 2:
                    case 3:
                        numValueOf = Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c());
                        break;
                    case 4:
                    case 5:
                        numValueOf = Integer.valueOf(this.f59236i);
                        break;
                    case 6:
                        numValueOf = Integer.valueOf(this.f59237j);
                        break;
                    default:
                        numValueOf = null;
                        break;
                }
                if (numValueOf == null) {
                    return null;
                }
                return Integer.valueOf(kotlin.math.c.b(dimension.getValue() * numValueOf.intValue()));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    public final d b(in.swiggy.android.tejas.feature.home.model.stackedwidget.d dVar, String str, float f2) {
        int iF;
        int i2;
        int iT;
        String strA;
        if (dVar != null) {
            float fC = dVar.c();
            Float fValueOf = Float.valueOf(fC);
            if (fC <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                f2 = fValueOf.floatValue();
            }
        }
        float bottomLeft = f2 / 2.0f;
        CornerRadius cornerRadiusB = dVar != null ? dVar.b() : null;
        if (dVar != null && (strA = dVar.a()) != null) {
            String str2 = StringsKt.T(strA) ? null : strA;
            if (str2 != null) {
                str = str2;
            }
        }
        boolean zH = in.swiggy.android.dlsutils.e.h(str);
        in.swiggy.android.mvvm.services.k kVar = this.f59231d;
        if (zH) {
            if (!StringsKt.h0(str, '#')) {
                str = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str);
            }
            iT = kVar.o(0, str);
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode != -751519995) {
                if (iHashCode != -580937439) {
                    if (iHashCode == 1500003567 && str.equals("border_primary")) {
                        iF = in.swiggy.android.dls.f.colorBorderPrimary;
                    } else {
                        iF = in.swiggy.android.dlsutils.e.f(str, "button_background_primary");
                    }
                } else if (str.equals("border_secondary")) {
                    iF = in.swiggy.android.dls.f.colorBorderSecondary;
                } else {
                    iF = in.swiggy.android.dlsutils.e.f(str, "button_background_primary");
                }
            } else if (str.equals("border_tertiary")) {
                iF = in.swiggy.android.dls.f.colorBorderTertiary;
            } else {
                iF = in.swiggy.android.dlsutils.e.f(str, "button_background_primary");
            }
            ThemeType themeType = this.f59238k;
            int i3 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
            if (i3 == 1) {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
            } else if (i3 != 2) {
                i2 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
            } else {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
            }
            iT = kVar.t(iF, i2);
        }
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f59232e;
        int iQ = com.google.android.play.core.appupdate.b.Q(f2, bVar.f31949a);
        Float fValueOf2 = Float.valueOf(cornerRadiusB != null ? cornerRadiusB.getTopLeft() : bottomLeft);
        Float fValueOf3 = Float.valueOf(cornerRadiusB != null ? cornerRadiusB.getTopLeft() : bottomLeft);
        Float fValueOf4 = Float.valueOf(cornerRadiusB != null ? cornerRadiusB.getTopRight() : bottomLeft);
        Float fValueOf5 = Float.valueOf(cornerRadiusB != null ? cornerRadiusB.getTopRight() : bottomLeft);
        Float fValueOf6 = Float.valueOf(cornerRadiusB != null ? cornerRadiusB.getBottomRight() : bottomLeft);
        Float fValueOf7 = Float.valueOf(cornerRadiusB != null ? cornerRadiusB.getBottomRight() : bottomLeft);
        Float fValueOf8 = Float.valueOf(cornerRadiusB != null ? cornerRadiusB.getBottomLeft() : bottomLeft);
        if (cornerRadiusB != null) {
            bottomLeft = cornerRadiusB.getBottomLeft();
        }
        List listJ = a0.j(fValueOf2, fValueOf3, fValueOf4, fValueOf5, fValueOf6, fValueOf7, fValueOf8, Float.valueOf(bottomLeft));
        ArrayList arrayList = new ArrayList(b0.q(listJ, 10));
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(com.google.android.play.core.appupdate.b.Q(((Number) it.next()).floatValue(), bVar.f31949a)));
        }
        return new d(arrayList, iT, iQ);
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f59230c;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.b;
    }
}
