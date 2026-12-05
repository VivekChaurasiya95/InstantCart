package in.swiggy.android.dochatbot.viewmodels;

import android.widget.ImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements in.swiggy.android.mvvm.base.a, in.swiggy.dls.do_component_kit.utils.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dochatbot.model.b f45653a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f45654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BusinessLine f45655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f45656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f45657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f45658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f45659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f45660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f45661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f45662k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f45663l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f45664m;
    public final Lazy n;
    public final Lazy o;
    public final ObservableBoolean p;
    public final ObservableInt q;
    public final i r;

    /* JADX WARN: Type inference failed for: r1v5, types: [in.swiggy.android.dochatbot.viewmodels.i] */
    public j(in.swiggy.android.dochatbot.model.b bVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, BusinessLine businessLine, in.swiggy.android.analytics.newrelic.b bVar2, boolean z, Function0 function0, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar) {
        kVar.getClass();
        cVar.getClass();
        businessLine.getClass();
        bVar2.getClass();
        this.f45653a = bVar;
        this.b = kVar;
        this.f45654c = cVar;
        this.f45655d = businessLine;
        final int i2 = 1;
        this.f45656e = true;
        this.f45657f = bVar2;
        this.f45658g = z;
        this.f45659h = function0;
        this.f45660i = jVar;
        this.f45661j = iVar;
        this.f45663l = this;
        this.f45664m = LazyKt.lazy(new f(1));
        final int i3 = 0;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dochatbot.viewmodels.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                j jVar2 = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.dochatbot.model.b bVar3 = jVar2.f45653a;
                        if (bVar3.f45536d.isEmpty()) {
                            return null;
                        }
                        return new in.swiggy.dls.common_component_kit.view.stackedimageview.a(bVar3.f45536d, in.swiggy.android.commonsui.utils.dls.j.a(jVar2.f45660i, jVar2.f45655d, null, null, false, false, 1006), in.swiggy.android.commonsui.utils.dls.i.c(jVar2.f45661j, 0, false, null, false, 30), ImageView.ScaleType.CENTER_CROP, true, in.swiggy.android.dochatbot.b.dimen_28dp, in.swiggy.android.dochatbot.b.dimen_20dp, 0, null, 128);
                    case 1:
                        in.swiggy.android.dochatbot.model.b bVar4 = jVar2.f45653a;
                        if (bVar4.f45536d.isEmpty()) {
                            return "";
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.i(0, jVar2.b.n(in.swiggy.android.commonsui.ui.g.dimen_28dp), 192, jVar2.f45654c, jVar2.f45655d, (String) CollectionsKt.U(bVar4.f45536d), false, true);
                    default:
                        jVar2.p.f(false);
                        jVar2.f45656e = false;
                        jVar2.q.f(-2);
                        if (!jVar2.f45662k) {
                            jVar2.f45659h.invoke();
                            jVar2.f45662k = true;
                        }
                        return Unit.f87273a;
                }
            }
        });
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dochatbot.viewmodels.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                j jVar2 = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.dochatbot.model.b bVar3 = jVar2.f45653a;
                        if (bVar3.f45536d.isEmpty()) {
                            return null;
                        }
                        return new in.swiggy.dls.common_component_kit.view.stackedimageview.a(bVar3.f45536d, in.swiggy.android.commonsui.utils.dls.j.a(jVar2.f45660i, jVar2.f45655d, null, null, false, false, 1006), in.swiggy.android.commonsui.utils.dls.i.c(jVar2.f45661j, 0, false, null, false, 30), ImageView.ScaleType.CENTER_CROP, true, in.swiggy.android.dochatbot.b.dimen_28dp, in.swiggy.android.dochatbot.b.dimen_20dp, 0, null, 128);
                    case 1:
                        in.swiggy.android.dochatbot.model.b bVar4 = jVar2.f45653a;
                        if (bVar4.f45536d.isEmpty()) {
                            return "";
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.i(0, jVar2.b.n(in.swiggy.android.commonsui.ui.g.dimen_28dp), 192, jVar2.f45654c, jVar2.f45655d, (String) CollectionsKt.U(bVar4.f45536d), false, true);
                    default:
                        jVar2.p.f(false);
                        jVar2.f45656e = false;
                        jVar2.q.f(-2);
                        if (!jVar2.f45662k) {
                            jVar2.f45659h.invoke();
                            jVar2.f45662k = true;
                        }
                        return Unit.f87273a;
                }
            }
        });
        this.p = new ObservableBoolean(z);
        this.q = new ObservableInt(-2);
        final int i4 = 2;
        this.r = new Function0(this) { // from class: in.swiggy.android.dochatbot.viewmodels.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                j jVar2 = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.dochatbot.model.b bVar3 = jVar2.f45653a;
                        if (bVar3.f45536d.isEmpty()) {
                            return null;
                        }
                        return new in.swiggy.dls.common_component_kit.view.stackedimageview.a(bVar3.f45536d, in.swiggy.android.commonsui.utils.dls.j.a(jVar2.f45660i, jVar2.f45655d, null, null, false, false, 1006), in.swiggy.android.commonsui.utils.dls.i.c(jVar2.f45661j, 0, false, null, false, 30), ImageView.ScaleType.CENTER_CROP, true, in.swiggy.android.dochatbot.b.dimen_28dp, in.swiggy.android.dochatbot.b.dimen_20dp, 0, null, 128);
                    case 1:
                        in.swiggy.android.dochatbot.model.b bVar4 = jVar2.f45653a;
                        if (bVar4.f45536d.isEmpty()) {
                            return "";
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.i(0, jVar2.b.n(in.swiggy.android.commonsui.ui.g.dimen_28dp), 192, jVar2.f45654c, jVar2.f45655d, (String) CollectionsKt.U(bVar4.f45536d), false, true);
                    default:
                        jVar2.p.f(false);
                        jVar2.f45656e = false;
                        jVar2.q.f(-2);
                        if (!jVar2.f45662k) {
                            jVar2.f45659h.invoke();
                            jVar2.f45662k = true;
                        }
                        return Unit.f87273a;
                }
            }
        };
    }

    @Override // in.swiggy.dls.do_component_kit.utils.e
    public final void a(Exception exc) {
        this.f45657f.a("DineoutCustomHtmlParser", p0.i(new Pair("DineoutCustomHtmlParser", exc)));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        int i2 = this.f45656e ? -1 : -2;
        ObservableInt observableInt = this.q;
        observableInt.f(i2);
        if (this.f45658g || this.f45662k) {
            return;
        }
        this.p.f(false);
        this.f45656e = false;
        observableInt.f(-2);
        this.f45662k = true;
        this.f45659h.invoke();
    }
}
