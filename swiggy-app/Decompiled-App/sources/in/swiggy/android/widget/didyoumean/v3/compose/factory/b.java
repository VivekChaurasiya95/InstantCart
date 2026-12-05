package in.swiggy.android.widget.didyoumean.v3.compose.factory;

import androidx.camera.camera2.internal.l;
import com.facebook.appevents.j;
import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.searchresults.m;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.didyoumean.model.d;
import in.swiggy.android.tejas.feature.listing.didyoumean.model.e;
import in.swiggy.android.tejas.feature.listing.didyoumean.model.f;
import in.swiggy.android.viewmodels.g;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.n1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.didyoumean.v3.compose.kit.DidYouMeanV3ClickAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.didyoumean.model.a f70246a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f70247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BusinessLine f70248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f70249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f70250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f70251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b2 f70252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0 f70253i;

    /* JADX WARN: Code duplicated, block: B:16:0x00bb  */
    public b(in.swiggy.android.tejas.feature.listing.didyoumean.model.a aVar, String str, AnalyticsData analyticsData, BusinessLine businessLine, boolean z, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, k kVar2, in.swiggy.android.analytics.interfaces.a aVar2, b2 b2Var) {
        int iN;
        int i2;
        businessLine.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        kVar2.getClass();
        aVar2.getClass();
        this.f70246a = aVar;
        this.b = str;
        this.f70247c = analyticsData;
        this.f70248d = businessLine;
        this.f70249e = iFeatureFlags;
        this.f70250f = kVar2;
        this.f70251g = aVar2;
        this.f70252h = b2Var;
        in.swiggy.android.tejas.feature.listing.didyoumean.model.b bVarA = aVar.a();
        List listC = bVarA.c();
        ArrayList arrayList = new ArrayList(b0.q(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(g((f) it.next()));
        }
        List listB = bVarA.b();
        ArrayList arrayList2 = new ArrayList(b0.q(listB, 10));
        Iterator it2 = listB.iterator();
        while (it2.hasNext()) {
            arrayList2.add(g((f) it2.next()));
        }
        String strB0 = CollectionsKt.b0(arrayList, "", null, null, new g(29), 30);
        String strB1 = CollectionsKt.b0(arrayList2, "", null, null, new a(0), 30);
        boolean z2 = this.f70248d == BusinessLine.Instamart;
        if (z2 && z) {
            i2 = 0;
        } else {
            if (z2) {
                iN = kVar.n(h.spacing_medium);
            } else if (z && j.O(this.f70249e.getValue("enabled_padding_fix_did_you_mean"), j.O("true", true))) {
                i2 = 0;
            } else {
                iN = kVar.n(h.spacing_large);
            }
            i2 = iN;
        }
        this.f70253i = i.d(i.a(new in.swiggy.android.widget.didyoumean.v3.compose.kit.b(this.b, arrayList, arrayList2, strB0, l.o(strB1, kVar.getString(m.search_double_tap_a11y_string)), com.facebook.appevents.c.I0(TextStyle.HEADER5), TextColor.TEXT_COLOR_HIGH_EMPHASIS, com.facebook.appevents.c.I0(TextStyle.BODY2_MEDIUM), TextColor.TEXT_COLOR_MED_EMPHASIS, i2, z2 ? kVar.n(h.spacing_xx_small) : 0, !arrayList2.isEmpty())));
    }

    public static in.swiggy.android.widget.didyoumean.v3.compose.kit.a g(f fVar) {
        if (!(fVar instanceof d)) {
            return fVar instanceof e ? new in.swiggy.android.widget.didyoumean.v3.compose.kit.a(6, null, null, fVar.a()) : new in.swiggy.android.widget.didyoumean.v3.compose.kit.a(14, null, null, fVar.a());
        }
        d dVar = (d) fVar;
        return new in.swiggy.android.widget.didyoumean.v3.compose.kit.a(8, in.swiggy.android.dlsutils.e.c(dVar.b(), "text_color_high_emphasis"), androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(dVar.c(), null)), dVar.a());
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f70253i;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String link;
        b2 b2Var;
        bVar.getClass();
        if (bVar == DidYouMeanV3ClickAction.Open) {
            super.onClick();
            Cta ctaA = this.f70246a.a().a();
            if (ctaA != null) {
                if (!Intrinsics.e(ctaA.getType(), "DEEPLINK") || (link = ctaA.getLink()) == null || StringsKt.T(link) || (b2Var = this.f70252h) == null) {
                    k.v(this.f70250f, ctaA.getType(), ctaA.getLink(), null, 4);
                } else {
                    b2Var.f69854a.a(new n1(ctaA.getLink()));
                }
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f70251g;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f70247c;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        super.n();
    }
}
