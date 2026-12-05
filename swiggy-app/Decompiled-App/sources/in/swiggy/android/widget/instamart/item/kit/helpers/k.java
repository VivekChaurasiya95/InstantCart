package in.swiggy.android.widget.instamart.item.kit.helpers;

import androidx.concurrent.futures.q;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.usecase.c f74415a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f74416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f74417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f74418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.subjects.c f74419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.subjects.b f74420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.subjects.c f74421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f74422i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f74423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f74424k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f74425l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f f74426m;

    public k(in.swiggy.android.instamart.usecase.c cVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, dagger.a aVar2) {
        aVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        this.f74415a = cVar;
        this.b = aVar;
        this.f74416c = kVar;
        this.f74417d = aVar2;
        h1 h1VarD = in.swiggy.android.commons.utils.f.d();
        this.f74418e = n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(in.swiggy.android.commons.utils.f.b().R0()));
        this.f74419f = new io.reactivex.subjects.c();
        this.f74420g = new io.reactivex.subjects.b();
        this.f74421h = new io.reactivex.subjects.c();
        this.f74422i = "0";
        final int i2 = 0;
        this.f74424k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.kit.helpers.j
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                k kVar2 = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar3 = kVar2.f74416c;
                        return new in.swiggy.dls.componentkit.snackbar.datamodels.g(kVar3.getString(in.swiggy.dls.im.componentkit.g.im_ck_added_to_wishlist), (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(kVar3.f(in.swiggy.dls.im.componentkit.c.im_ck_added_to_wishlist), null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 5000L, false, (in.swiggy.android.dls.a) null, 84);
                    default:
                        in.swiggy.android.mvvm.services.k kVar4 = kVar2.f74416c;
                        return new in.swiggy.dls.componentkit.snackbar.datamodels.g(kVar4.getString(in.swiggy.dls.im.componentkit.g.im_ck_removed_from_wishlist), (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(kVar4.f(in.swiggy.dls.im.componentkit.c.im_ck_removed_from_wishlist), null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 5000L, false, (in.swiggy.android.dls.a) null, 84);
                }
            }
        });
        final int i3 = 1;
        this.f74425l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.kit.helpers.j
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                k kVar2 = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar3 = kVar2.f74416c;
                        return new in.swiggy.dls.componentkit.snackbar.datamodels.g(kVar3.getString(in.swiggy.dls.im.componentkit.g.im_ck_added_to_wishlist), (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(kVar3.f(in.swiggy.dls.im.componentkit.c.im_ck_added_to_wishlist), null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 5000L, false, (in.swiggy.android.dls.a) null, 84);
                    default:
                        in.swiggy.android.mvvm.services.k kVar4 = kVar2.f74416c;
                        return new in.swiggy.dls.componentkit.snackbar.datamodels.g(kVar4.getString(in.swiggy.dls.im.componentkit.g.im_ck_removed_from_wishlist), (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(kVar4.f(in.swiggy.dls.im.componentkit.c.im_ck_removed_from_wishlist), null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 5000L, false, (in.swiggy.android.dls.a) null, 84);
                }
            }
        });
        this.f74426m = new f(this, 3);
    }

    public final void a(boolean z) {
        this.f74423j = z;
    }
}
