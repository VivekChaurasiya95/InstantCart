package in.swiggy.android.widget.staggered.grid.compose.factory;

import androidx.camera.core.impl.utils.executor.i;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.staggered.grid.compose.kit.g;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78684a;
    public final in.swiggy.android.tejas.feature.home.model.staggeredgrid.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f78685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f78687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ThemeColorMode f78688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f78689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f78690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0 f78691i;

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v49 in.swiggy.android.widget.staggered.grid.compose.kit.l, still in use, count: 2, list:
          (r1v49 in.swiggy.android.widget.staggered.grid.compose.kit.l) from 0x0144: MOVE (r3v28 in.swiggy.android.widget.staggered.grid.compose.kit.l) = (r1v49 in.swiggy.android.widget.staggered.grid.compose.kit.l) (LINE:325)
          (r1v49 in.swiggy.android.widget.staggered.grid.compose.kit.l) from 0x0141: MOVE (r3v31 in.swiggy.android.widget.staggered.grid.compose.kit.l) = (r1v49 in.swiggy.android.widget.staggered.grid.compose.kit.l) (LINE:322)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public b(java.lang.String r32, in.swiggy.android.tejas.feature.home.model.staggeredgrid.d r33, in.swiggy.android.widget.compose.kit.b2 r34, in.swiggy.android.analytics.interfaces.a r35, in.swiggy.android.commons.utils.imageutil.BusinessLine r36) {
        /*
            Method dump skipped, instruction units count: 1056
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.staggered.grid.compose.factory.b.<init>(java.lang.String, in.swiggy.android.tejas.feature.home.model.staggeredgrid.d, in.swiggy.android.widget.compose.kit.b2, in.swiggy.android.analytics.interfaces.a, in.swiggy.android.commons.utils.imageutil.BusinessLine):void");
    }

    public static TextStyleV2 g(LabelFont labelFont) {
        DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, null);
        if (dlsFontZ == DlsFont.NOT_FOUND) {
            dlsFontZ = null;
        }
        TextStyle textStyleL = dlsFontZ != null ? in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ) : null;
        return textStyleL != null ? com.facebook.appevents.c.I0(textStyleL) : i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f78691i;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        if (bVar instanceof g) {
            a aVar = (a) this.f78690h.get(((g) bVar).f78703a);
            if (aVar == null) {
                return;
            }
            String str = aVar.f78682a;
            if (str != null) {
                String str2 = !StringsKt.T(str) ? str : null;
                if (str2 != null) {
                    this.f78685c.f69854a.a(new h1(aVar.b, str2, null, null, null, null, null, null, 252));
                }
            }
            AnalyticsData analyticsData = aVar.f78683c;
            String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            String clickObjectName = analyticsData != null ? analyticsData.getClickObjectName() : null;
            if (screenName == null || StringsKt.T(screenName) || clickObjectName == null || StringsKt.T(clickObjectName)) {
                return;
            }
            this.f78686d.d(this.f78686d.f(9999, screenName, clickObjectName, analyticsData.getValue(), analyticsData.getContext()));
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        if (this.f78689g) {
            return;
        }
        this.f78689g = true;
        AnalyticsData analyticsDataA = this.b.a().a();
        String screenName = analyticsDataA != null ? analyticsDataA.getScreenName() : null;
        String impressionObjectName = analyticsDataA != null ? analyticsDataA.getImpressionObjectName() : null;
        if (screenName == null || StringsKt.T(screenName) || impressionObjectName == null || StringsKt.T(impressionObjectName)) {
            return;
        }
        this.f78686d.a(this.f78686d.f(9999, screenName, impressionObjectName, analyticsDataA.getValue(), analyticsDataA.getContext()));
    }
}
