package in.swiggy.android.discovery.viewmodels;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.AbstractC0233r;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.fliptext.model.a f43306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f43307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f43308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f43309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f43310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f43311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f43312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f43313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f43314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f43315m;
    public io.reactivex.d n;
    public in.swiggy.android.listingkit.interfaces.k o;
    public io.reactivex.internal.disposables.a p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final boolean t;
    public LambdaSubscriber u;
    public boolean v;
    public boolean w;
    public String x;
    public u1 y;
    public int z;

    public v(in.swiggy.android.tejas.feature.listing.fliptext.model.a aVar, AnalyticsData analyticsData) {
        aVar.getClass();
        this.f43306d = aVar;
        this.f43307e = analyticsData;
        this.f43308f = new ObservableField();
        this.f43309g = new ObservableField();
        this.f43310h = new ObservableField();
        this.f43311i = new ArrayList();
        this.f43312j = new ArrayList();
        final int i2 = 0;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.viewmodels.u
            public final /* synthetic */ v b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                v vVar = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar = vVar.f43315m;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar2 = vVar.f43315m;
                        if (kVar2 != null) {
                            return Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_25dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        Lazy lazy = vVar.r;
                        in.swiggy.android.commons.utils.contextservice.c cVar = vVar.f43314l;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar, ((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), vVar.f43306d.a().getCreativeId(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                }
            }
        });
        final int i3 = 1;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.viewmodels.u
            public final /* synthetic */ v b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                v vVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar = vVar.f43315m;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar2 = vVar.f43315m;
                        if (kVar2 != null) {
                            return Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_25dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        Lazy lazy = vVar.r;
                        in.swiggy.android.commons.utils.contextservice.c cVar = vVar.f43314l;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar, ((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), vVar.f43306d.a().getCreativeId(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                }
            }
        });
        final int i4 = 2;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.viewmodels.u
            public final /* synthetic */ v b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                v vVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar = vVar.f43315m;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar2 = vVar.f43315m;
                        if (kVar2 != null) {
                            return Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_25dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        Lazy lazy = vVar.r;
                        in.swiggy.android.commons.utils.contextservice.c cVar = vVar.f43314l;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar, ((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), vVar.f43306d.a().getCreativeId(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                }
            }
        });
        this.t = !StringsKt.T(aVar.a().getCreativeId());
        this.v = true;
        for (in.swiggy.android.tejas.feature.home.b bVar : aVar.a().getCardMessages()) {
            this.f43311i.add(bVar.b());
            this.f43312j.add(bVar.a());
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        String text;
        cVar.getClass();
        String str = this.x;
        if (Intrinsics.e(str, "impression")) {
            cVar.f30022h = this.f43311i.toString();
            return cVar;
        }
        if (Intrinsics.e(str, "click")) {
            CTA cta = (CTA) this.f43309g.b;
            if (cta == null || (text = cta.getText()) == null) {
                text = "-";
            }
            cVar.f30022h = text;
        }
        return cVar;
    }

    public final SpannableStringBuilder R3(CTA cta, String str) {
        if (kotlin.text.x.q(cta.getLink(), "", false)) {
            return new SpannableStringBuilder(str);
        }
        in.swiggy.android.mvvm.services.k kVar = this.f43315m;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        Drawable drawableF = kVar.f(AbstractC0233r.ic_super_cta);
        if (drawableF != null) {
            Lazy lazy = this.q;
            drawableF.setBounds(0, 0, ((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue());
        }
        ImageSpan imageSpan = drawableF != null ? new ImageSpan(drawableF, 2) : null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("  ");
        spannableStringBuilder.setSpan(imageSpan, 1, 2, 18);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(defpackage.w.m(str, " ", cta.getText()));
        in.swiggy.android.mvvm.services.k kVar2 = this.f43315m;
        if (kVar2 == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(kVar2.a(in.swiggy.android.commonapp.e.dark_peach)), str.length(), spannableStringBuilder2.length(), 17);
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
        spannableStringBuilderAppend.getClass();
        return spannableStringBuilderAppend;
    }

    public final void S3(CTA cta) {
        cta.getClass();
        in.swiggy.android.listingkit.interfaces.k kVar = this.o;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        in.swiggy.android.listingkit.interfaces.k.v(kVar, "DEEPLINK", cta.getLink(), null, 4);
        this.x = "click";
        super.onClick();
    }

    public final void T3() {
        in.swiggy.android.commons.utils.p.c(this.y);
        this.z = 0;
        this.f43308f.f(new SpannableStringBuilder());
        this.f43310h.f(new SpannableStringBuilder());
    }

    public final void U3() {
        in.swiggy.android.commons.utils.p.c(this.y);
        if (this.f43311i.size() > 1) {
            this.y = kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.q(kotlinx.coroutines.flow.i.n(kotlinx.coroutines.flow.m.d(in.swiggy.android.utils.m.i(), UIConstant.DOUBLE_CLICK_TIME_INTERVAL), in.swiggy.android.commons.utils.f.b().getDefault()), new FlipTextCommViewModel$triggerAnimation$1(this, null), 3), new FlipTextCommViewModel$triggerAnimation$2(3, null), 1), ViewModelKt.getViewModelScope(this));
        }
    }

    public final void V3(float f2) {
        LambdaSubscriber lambdaSubscriber;
        boolean z = this.w;
        if (f2 < 100.0f) {
            if (z) {
                this.w = false;
                T3();
            }
            if (!this.v || (lambdaSubscriber = this.u) == null) {
                return;
            }
            SubscriptionHelper.cancel(lambdaSubscriber);
            return;
        }
        if (z) {
            return;
        }
        this.w = true;
        LambdaSubscriber lambdaSubscriber2 = this.u;
        if (lambdaSubscriber2 != null) {
            SubscriptionHelper.cancel(lambdaSubscriber2);
        }
        io.reactivex.d dVar = this.n;
        if (dVar == null) {
            Intrinsics.l("appForegroundStream");
            throw null;
        }
        io.reactivex.disposables.b bVarL = dVar.l(new in.swiggy.android.dash.timeline.list.viewModel.component.n(new in.swiggy.android.dinersone.ui.scenes.a(this, 11), 8), new in.swiggy.android.dash.timeline.list.viewModel.component.n(new in.swiggy.android.discovery.pageviewmodels.z(25), 9));
        this.u = (LambdaSubscriber) bVarL;
        io.reactivex.internal.disposables.a aVar = this.p;
        if (aVar == null) {
            Intrinsics.l("subscriptions");
            throw null;
        }
        aVar.b(bVarL);
        U3();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        V3(100.0f);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        V3(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.z = 0;
        ArrayList arrayList = this.f43311i;
        if (!arrayList.isEmpty()) {
            Object obj = arrayList.get(0);
            obj.getClass();
            ArrayList arrayList2 = this.f43312j;
            Object obj2 = arrayList2.get(0);
            obj2.getClass();
            this.f43308f.f(R3((CTA) obj2, (String) obj));
            this.f43309g.f(arrayList2.get(0));
        }
        this.x = "impression";
        super.n();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f43313k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f43307e;
    }
}
