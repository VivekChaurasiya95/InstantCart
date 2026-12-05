package in.swiggy.android.discovery.splitpage;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.splitcard.model.d f42519a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f42522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f42523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f42524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.c f42525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f42526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f42527j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.discovery.services.a f42528k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f42529l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f42530m;
    public final Lazy n;
    public final io.reactivex.android.schedulers.e o;
    public final ObservableBoolean p;
    public final io.reactivex.disposables.a q;
    public LambdaSubscriber r;
    public final Lazy s;

    public f(in.swiggy.android.tejas.feature.listing.splitcard.model.d dVar, boolean z) {
        dVar.getClass();
        this.f42519a = dVar;
        this.b = z;
        this.f42520c = dVar.a().getTitle();
        this.f42521d = dVar.a().getDescription();
        String text = dVar.a().getCta().getText();
        ObservableField observableField = new ObservableField(text == null ? "" : text);
        this.f42522e = observableField;
        CharSequence charSequence = (CharSequence) observableField.e();
        final int i2 = 0;
        this.f42523f = new ObservableInt((charSequence == null || StringsKt.T(charSequence)) ? 8 : 0);
        this.f42524g = !z ? dVar.a().getCta().getLink() : "swiggy://stores/instamart";
        this.f42530m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.splitpage.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i3 = i2;
                f fVar = this.b;
                switch (i3) {
                    case 0:
                        if (fVar.b) {
                            iN = 0;
                        } else {
                            in.swiggy.android.mvvm.services.k kVar = fVar.f42527j;
                            if (kVar == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_70dp);
                        }
                        return Integer.valueOf(iN);
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar2 = fVar.f42527j;
                        if (kVar2 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        int iN2 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_200dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar = fVar.f42526i;
                        if (cVar != null) {
                            return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c() - iN2);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar.f42526i;
                        if (cVar2 != null) {
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).A(((in.swiggy.android.commons.utils.contextservice.b) cVar2).r(), fVar.f42519a.a().getImageId());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                }
            }
        });
        final int i3 = 1;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.splitpage.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i4 = i3;
                f fVar = this.b;
                switch (i4) {
                    case 0:
                        if (fVar.b) {
                            iN = 0;
                        } else {
                            in.swiggy.android.mvvm.services.k kVar = fVar.f42527j;
                            if (kVar == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_70dp);
                        }
                        return Integer.valueOf(iN);
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar2 = fVar.f42527j;
                        if (kVar2 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        int iN2 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_200dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar = fVar.f42526i;
                        if (cVar != null) {
                            return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c() - iN2);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar.f42526i;
                        if (cVar2 != null) {
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).A(((in.swiggy.android.commons.utils.contextservice.b) cVar2).r(), fVar.f42519a.a().getImageId());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                }
            }
        });
        this.o = io.reactivex.android.schedulers.b.a();
        this.p = new ObservableBoolean(false);
        this.q = new io.reactivex.disposables.a();
        final int i4 = 2;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.splitpage.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i5 = i4;
                f fVar = this.b;
                switch (i5) {
                    case 0:
                        if (fVar.b) {
                            iN = 0;
                        } else {
                            in.swiggy.android.mvvm.services.k kVar = fVar.f42527j;
                            if (kVar == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_70dp);
                        }
                        return Integer.valueOf(iN);
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar2 = fVar.f42527j;
                        if (kVar2 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        int iN2 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_200dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar = fVar.f42526i;
                        if (cVar != null) {
                            return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c() - iN2);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar.f42526i;
                        if (cVar2 != null) {
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).A(((in.swiggy.android.commons.utils.contextservice.b) cVar2).r(), fVar.f42519a.a().getImageId());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                }
            }
        });
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        String link;
        boolean z = this.b;
        ObservableField observableField = this.f42522e;
        if (z && (link = this.f42519a.a().getCta().getLink()) != null && !StringsKt.K(link, "/login", false)) {
            observableField.f("Explore Instamart");
        }
        CharSequence charSequence = (CharSequence) observableField.e();
        this.f42523f.f((charSequence == null || StringsKt.T(charSequence)) ? 8 : 0);
        in.swiggy.android.listingkit.handlers.c cVar = this.f42525h;
        if (cVar != null) {
            cVar.s0(true);
        }
    }
}
