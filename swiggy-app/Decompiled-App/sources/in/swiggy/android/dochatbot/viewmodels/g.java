package in.swiggy.android.dochatbot.viewmodels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements in.swiggy.android.mvvm.base.a, in.swiggy.dls.do_component_kit.utils.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.bot.b f45641a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f45642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f45644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f45645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f45646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f45647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f45648i;

    public g(in.swiggy.android.tejas.feature.bot.b bVar, BusinessLine businessLine) {
        SearchLabel data;
        bVar.getClass();
        businessLine.getClass();
        this.f45641a = bVar;
        this.b = businessLine;
        LabelEntity labelEntityB = bVar.a().b();
        String text = (labelEntityB == null || (data = labelEntityB.getData()) == null) ? null : data.getText();
        this.f45643d = text == null ? "" : text;
        this.f45644e = this;
        this.f45647h = LazyKt.lazy(new f(0));
        this.f45648i = LazyKt.lazy(new b(this, 1));
    }

    @Override // in.swiggy.dls.do_component_kit.utils.e
    public final void a(Exception exc) {
        in.swiggy.android.analytics.newrelic.b bVar = this.f45642c;
        if (bVar != null) {
            bVar.a("DineoutCustomHtmlParser", p0.i(new Pair("DineoutCustomHtmlParser", exc)));
        } else {
            Intrinsics.l("newrelicUtils");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
