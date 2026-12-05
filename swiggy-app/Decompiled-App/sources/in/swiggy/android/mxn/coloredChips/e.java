package in.swiggy.android.mxn.coloredChips;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.presearchquery.model.b f58387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f58388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f58389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f58390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f58391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f58392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f58393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58394k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f58395l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f58396m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final TextStyleV2 r;
    public final Lazy s;
    public final Integer t;
    public final ArrayList u;

    public e(in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar, k kVar, in.swiggy.android.mvvm.services.k kVar2, String str, BusinessLine businessLine, int i2, in.swiggy.android.instamart.repository.k kVar3, in.swiggy.android.analytics.interfaces.a aVar) {
        bVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        str.getClass();
        businessLine.getClass();
        kVar3.getClass();
        aVar.getClass();
        this.f58387d = bVar;
        this.f58388e = kVar;
        this.f58389f = kVar2;
        this.f58390g = str;
        this.f58391h = businessLine;
        this.f58392i = i2;
        this.f58393j = kVar3;
        this.f58394k = aVar;
        this.f58395l = bVar.a().k();
        bVar.a().getClass();
        boolean z = businessLine == BusinessLine.Food;
        this.f58396m = z;
        this.n = kVar2.n(z ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_20dp);
        this.o = kVar2.n(z ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_20dp);
        this.p = kVar2.n(z ? in.swiggy.android.commonsui.ui.g.dimen_12dp : in.swiggy.android.commonsui.ui.g.dimen_0dp);
        this.q = kVar2.n(z ? in.swiggy.android.commonsui.ui.g.dimen_4dp : in.swiggy.android.commonsui.ui.g.dimen_6dp);
        this.r = z ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_BOLD;
        this.s = LazyKt.lazy(new x(this, 2));
        this.t = z ? Integer.valueOf(bVar.a().i()) : 2;
        a aVar2 = new a(z ? a0.j("#0050FF", "#DD20E3", "#D04D0E") : a0.j("#0050FF", "#F332F9", "#FF5200"), z ? 13 : 14, 8, a0.j("#336541E4", "#33C048C8", "#336541E4"), z, z ? Float.valueOf(-0.32f) : null);
        List<PreSearchQueryItem> listE = bVar.a().e();
        ArrayList arrayList = new ArrayList(b0.q(listE, 10));
        for (PreSearchQueryItem preSearchQueryItem : listE) {
            arrayList.add(new c(preSearchQueryItem.getQuery(), new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(4, this, preSearchQueryItem), new GradientSearchesWidgetViewModel$buildChipModels$1$2(1, this, e.class, "sendImpressionChipEvent", "sendImpressionChipEvent(Ljava/lang/String;)V", 0), 1, true, aVar2, null, null, null, null, 960));
        }
        this.u = arrayList;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
