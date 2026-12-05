package in.swiggy.android.discovery.contextualtrigger.triggers.analytics;

import defpackage.w;
import in.swiggy.android.contextualtriggerkit.models.TriggerReason;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.discovery.contextualtrigger.triggers.analytics.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f41708a;

    public a(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f41708a = aVar;
    }

    public final void a(String str, String str2, String str3, String str4, TriggerReason triggerReason) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        triggerReason.getClass();
        this.f41708a.d(this.f41708a.s(str, "click-contextual-trigger-icon", "-", 9999, str2, p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str3), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str4), new Pair("trigger_reason", in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.P(triggerReason)))));
    }

    public final void b(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.f41708a.d(this.f41708a.f(9999, str, "click-contextual-trigger-dismiss-icon", "-", w.m(str2, "~", z ? "True" : "False")));
    }

    public final void c(String str, String str2, String str3, String str4, TriggerReason triggerReason) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        triggerReason.getClass();
        this.f41708a.a(this.f41708a.s(str, "impression-contextual-trigger-icon", "-", 9999, str2, p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str3), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str4), new Pair("trigger_reason", in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.P(triggerReason)))));
    }
}
