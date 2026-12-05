package in.swiggy.android.accounts.servicelines;

import android.text.Html;
import android.text.Spanned;
import in.swiggy.android.accounts.viewmodel.f0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderItemDetails;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f29666a;
    public final in.swiggy.android.tejas.apiServices.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.interfaces.a f29667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.b f29668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.b f29669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.b f29670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f29671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics_sdk.a f29672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IFeatureFlags f29673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public io.reactivex.disposables.b f29674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f29675k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f29676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f29677m;
    public boolean n;
    public final Lazy o;

    public s(Function1 function1, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.accounts.fragmentservices.interfaces.a aVar) {
        fVar.getClass();
        aVar.getClass();
        this.f29666a = kVar;
        this.b = fVar;
        this.f29667c = aVar;
        this.f29675k = new ArrayList();
        this.f29676l = new ArrayList();
        this.o = LazyKt.lazy(new q(this, function1));
    }

    public static Spanned d(List... listArr) {
        StringBuilder sb = new StringBuilder();
        for (List<DashOrderItemDetails> list : listArr) {
            for (DashOrderItemDetails dashOrderItemDetails : list) {
                sb.append(dashOrderItemDetails.getName());
                sb.append(" x ");
                sb.append(dashOrderItemDetails.getCount());
                sb.append(", ");
            }
        }
        Spanned spannedFromHtml = Html.fromHtml(new Regex(", $").replace(sb.toString(), ""));
        spannedFromHtml.getClass();
        return spannedFromHtml;
    }

    public final dagger.b a() {
        dagger.b bVar = this.f29670f;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("activeOrdersViewModelMembersInjector");
        throw null;
    }

    public final in.swiggy.android.analytics_sdk.a b() {
        in.swiggy.android.analytics_sdk.a aVar = this.f29672h;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("analyticsSDK");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a c() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f29671g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final int e() {
        return this.f29676l.size() + this.f29675k.size();
    }

    public final dagger.b f() {
        dagger.b bVar = this.f29669e;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("pastOrderViewModelMembersInjector");
        throw null;
    }

    public final f0 g() {
        return (f0) this.o.getF87262a();
    }

    public final dagger.b h() {
        dagger.b bVar = this.f29668d;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("refundsViewModelMembersInjector");
        throw null;
    }

    public abstract String i();

    public abstract String j();

    public abstract Boolean k();

    public final void l(com.google.android.material.snackbar.e eVar) {
        eVar.getClass();
        o();
        this.f29675k.clear();
        this.f29676l.clear();
        m(eVar, true);
    }

    public final void m(r rVar, boolean z) {
        rVar.getClass();
        io.reactivex.disposables.b bVar = this.f29674j;
        if (bVar != null) {
            if (bVar.isDisposed()) {
                bVar = null;
            }
            if (bVar != null) {
                bVar.dispose();
            }
        }
        this.f29674j = n(rVar);
        if (z) {
            return;
        }
        com.google.android.material.internal.l lVarA = b().a();
        int size = this.f29676l.size() + this.f29675k.size();
        String strJ = j();
        strJ.getClass();
        ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new com.moengage.core.internal.data.reports.i(size, strJ, 1));
    }

    public abstract io.reactivex.disposables.b n(r rVar);

    public abstract void o();
}
