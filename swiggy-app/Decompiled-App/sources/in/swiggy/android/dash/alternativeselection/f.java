package in.swiggy.android.dash.alternativeselection;

import androidx.compose.foundation.gestures.v;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dash.l;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public final ObservableField A;
    public final ObservableBoolean B;
    public final ObservableInt C;
    public final ObservableInt D;
    public final v E;
    public final ObservableField F;
    public final a G;
    public final a H;
    public final c I;
    public final com.example.widget_inline_filters.databinding.b J;
    public final a K;
    public final in.swiggy.android.composer.feature.referral.ui.pop.a L;
    public final in.swiggy.android.commonsui.viewpager.indicatordots.b M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f40743a;
    public final DashItem b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f40745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f40746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f40747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.exoplayer2.text.pgs.c f40748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.statusupdate.a f40749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f40750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f40751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Function0 f40752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableArrayList f40753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f40754m;
    public final ObservableInt n;
    public final ObservableInt o;
    public final ObservableField p;
    public final ObservableInt q;
    public final ObservableInt r;
    public final ObservableField s;
    public final ObservableBoolean t;
    public final ObservableBoolean u;
    public final ObservableBoolean v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableBoolean z;

    public f(ArrayList arrayList, DashItem dashItem, String str, String str2, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, com.google.android.exoplayer2.text.pgs.c cVar2, in.swiggy.android.tejas.feature.statusupdate.a aVar, in.swiggy.android.analytics.interfaces.a aVar2) {
        cVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        this.f40743a = arrayList;
        this.b = dashItem;
        this.f40744c = str;
        this.f40745d = str2;
        this.f40746e = cVar;
        this.f40747f = kVar;
        this.f40748g = cVar2;
        this.f40749h = aVar;
        this.f40750i = aVar2;
        this.f40752k = new in.swiggy.android.composer.feature.referral.ui.pop.a(9);
        this.f40753l = new ObservableArrayList();
        this.f40754m = new ObservableInt();
        this.n = new ObservableInt();
        this.o = new ObservableInt();
        this.p = new ObservableField();
        this.q = new ObservableInt();
        this.r = new ObservableInt();
        this.s = new ObservableField();
        this.t = new ObservableBoolean(false);
        this.u = new ObservableBoolean(false);
        this.v = new ObservableBoolean(false);
        this.w = new ObservableField();
        this.x = new ObservableField();
        this.y = new ObservableField();
        this.z = new ObservableBoolean(false);
        this.A = new ObservableField(kVar.getString(l.sending_Data));
        this.B = new ObservableBoolean(false);
        this.C = new ObservableInt(4);
        this.D = new ObservableInt();
        int i2 = 23;
        this.E = new v(this, i2);
        this.F = new ObservableField();
        this.G = new a(this, 6);
        this.H = new a(this, 7);
        this.I = new c(this, 2);
        this.J = new com.example.widget_inline_filters.databinding.b(this, i2);
        this.K = new a(this, 8);
        this.L = new in.swiggy.android.composer.feature.referral.ui.pop.a(10);
        this.M = new in.swiggy.android.commonsui.viewpager.indicatordots.b(this, 1);
    }

    public final void a() {
        int i2 = 1;
        this.z.f(true);
        this.B.f(true);
        this.D.f(in.swiggy.android.dash.e.red_gradient_start_color);
        DashItem dashItem = this.b;
        if (dashItem != null) {
            dashItem.n();
        }
        in.swiggy.android.tejas.feature.statusupdate.model.b bVar = new in.swiggy.android.tejas.feature.statusupdate.model.b();
        bVar.b(this.f40743a);
        bVar.a();
        this.f40749h.a(this.f40744c, new in.swiggy.android.tejas.feature.statusupdate.model.a("ITEM_CONFIRMATION_REQUESTED", m.t().c(bVar))).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.commonsui.utils.dls.f(new c(this, 0), 13), new in.swiggy.android.commonsui.utils.dls.f(new c(this, i2), 14));
    }

    public final void b(DashItem dashItem) {
        int i2 = 1;
        this.z.f(true);
        this.B.f(true);
        this.D.f(in.swiggy.android.dash.e.green_gradient_start_color);
        if (dashItem != null) {
            dashItem.o();
        }
        in.swiggy.android.tejas.feature.statusupdate.model.b bVar = new in.swiggy.android.tejas.feature.statusupdate.model.b();
        bVar.b(this.f40743a);
        this.f40749h.a(this.f40744c, new in.swiggy.android.tejas.feature.statusupdate.model.a("ITEM_CONFIRMATION_REQUESTED", m.t().c(bVar))).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.commonsui.utils.dls.f(new e(this, dashItem, 0), 15), new in.swiggy.android.commonsui.utils.dls.f(new e(this, dashItem, i2), 16));
    }

    public final void c(Function0 function0) {
        d dVar = new d(this, function0, 1);
        int i2 = l.resend_information;
        k kVar = this.f40747f;
        this.E.invoke(dVar, kVar.getString(i2), kVar.getString(l.failure_message_for_item_information));
    }
}
