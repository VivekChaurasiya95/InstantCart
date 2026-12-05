package in.swiggy.android.widget.removefilter.v3.compose.factory;

import com.facebook.appevents.c;
import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.removefilter.model.h;
import in.swiggy.android.tejas.feature.listing.removefilter.model.i;
import in.swiggy.android.tejas.feature.listing.removefilter.model.j;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.removefilter.v3.compose.kit.RemoveFilterV3ClickAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f76747a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f76748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f76750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f76751f;

    public a(i iVar, String str, AnalyticsData analyticsData, in.swiggy.android.mvvm.services.k kVar, k kVar2, in.swiggy.android.analytics.interfaces.a aVar, Function0 function0) {
        String text;
        kVar.getClass();
        kVar2.getClass();
        aVar.getClass();
        function0.getClass();
        this.f76747a = iVar;
        this.b = analyticsData;
        this.f76748c = kVar2;
        this.f76749d = aVar;
        this.f76750e = function0;
        j jVarA = iVar.a();
        List<h> listD = jVarA.d();
        ArrayList arrayList = new ArrayList(b0.q(listD, 10));
        for (h hVar : listD) {
            arrayList.add(new in.swiggy.android.widget.removefilter.v3.compose.kit.a(hVar.a(), hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a));
        }
        Cta ctaB = jVarA.b();
        this.f76751f = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.removefilter.v3.compose.kit.b(str, arrayList, (ctaB == null || (text = ctaB.getText()) == null) ? null : com.google.android.play.core.appupdate.b.K(text), c.I0(TextStyle.BODY1_REGULAR), c.I0(TextStyle.BUTTON3), TextColor.TEXT_COLOR_HIGH_EMPHASIS, TextColor.COLOR_PRIMARY, kVar.n(in.swiggy.android.dls.h.spacing_medium), kVar.n(in.swiggy.android.dls.h.spacing_x_small), kVar.n(g.dimen_90dp), kVar.n(in.swiggy.android.dls.h.spacing_large), kVar.n(in.swiggy.android.dls.h.spacing_large), kVar.n(in.swiggy.android.dls.h.spacing_small))));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f76751f;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        if (bVar != RemoveFilterV3ClickAction.CtaClicked) {
            return;
        }
        super.onClick();
        this.f76750e.invoke();
        Cta ctaB = this.f76747a.a().b();
        if (ctaB != null) {
            k.v(this.f76748c, "deeplink", ctaB.getLink(), null, 4);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f76749d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        super.n();
    }
}
