package in.swiggy.android.widget.instamart.item.kit.helpers;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import defpackage.o;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f74402a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f74403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f74404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f74405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f74407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f74408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f74409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f74410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public InstamartProduct f74411k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f74412l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f74413m;
    public final HashMap n;
    public final Lazy o;

    public i(ObservableBoolean observableBoolean, ObservableField observableField, ObservableField observableField2, k kVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.listingkit.interfaces.k kVar2, io.reactivex.internal.disposables.a aVar3, a aVar4) {
        observableBoolean.getClass();
        observableField.getClass();
        observableField2.getClass();
        kVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        kVar2.getClass();
        aVar3.getClass();
        this.f74402a = observableBoolean;
        this.b = observableField;
        this.f74403c = observableField2;
        this.f74404d = kVar;
        this.f74405e = aVar;
        this.f74406f = aVar2;
        this.f74407g = kVar2;
        this.f74408h = aVar3;
        this.f74409i = aVar4;
        this.n = new HashMap();
        Lazy lazy = LazyKt.lazy(new b(this, 2));
        this.o = lazy;
        Iterator it = ((List) lazy.getF87262a()).iterator();
        while (it.hasNext()) {
            this.f74408h.b((io.reactivex.disposables.b) it.next());
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d0  */
    public final void a(in.swiggy.android.tejas.im.userPrefrence.b bVar) {
        i iVar;
        in.swiggy.dls.componentkit.snackbar.datamodels.g gVarA;
        float f2;
        float fS;
        bVar.getClass();
        String strC = bVar.c();
        ObservableField observableField = this.b;
        if (Intrinsics.e(strC, observableField.e())) {
            this.f74402a.f(bVar.d());
            a aVar = this.f74409i;
            if (aVar != null) {
                aVar.a(bVar.d());
            }
            if (this.f74413m) {
                boolean zD = bVar.d();
                androidx.compose.foundation.contextmenu.j jVar = !Intrinsics.e(this.f74410j, "store-menu-wishlist-instamart") ? new androidx.compose.foundation.contextmenu.j(this, zD, 13) : null;
                EventType eventType = EventType.IMPRESSION;
                String str = this.f74410j;
                Object objE = observableField.e();
                iVar = this;
                o oVar = new o(zD, iVar, "impression-wishlist-floater", eventType, 21);
                if (str != null && objE != null) {
                    oVar.invoke(str, objE);
                }
                k kVar = iVar.f74404d;
                in.swiggy.android.mvvm.services.k kVar2 = kVar.f74416c;
                if (zD) {
                    Lazy lazy = kVar.f74424k;
                    gVarA = jVar != null ? in.swiggy.dls.componentkit.snackbar.datamodels.g.a((in.swiggy.dls.componentkit.snackbar.datamodels.g) lazy.getF87262a(), new in.swiggy.dls.componentkit.snackbar.datamodels.a(kVar2.getString(in.swiggy.dls.im.componentkit.g.im_ck_go_to_wishlist), jVar), new in.swiggy.android.dls.a(kVar2.getString(in.swiggy.dls.im.componentkit.g.im_ck_view_your_wish_listed_items), kVar2.getString(in.swiggy.dls.im.componentkit.g.im_ck_go_to_wishlist)), 91) : (in.swiggy.dls.componentkit.snackbar.datamodels.g) lazy.getF87262a();
                } else {
                    gVarA = (in.swiggy.dls.componentkit.snackbar.datamodels.g) kVar.f74425l.getF87262a();
                }
                int iMax = Math.max(kVar2.e(), (int) kVar2.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_40dp));
                if (kVar.f74423j) {
                    f2 = iMax;
                    fS = kVar2.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_90dp);
                } else {
                    f2 = iMax;
                    fS = kVar2.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_36dp);
                }
                iVar.f74403c.f(new m(gVarA, fS + f2));
                iVar.f74413m = false;
            } else {
                iVar = this;
            }
        } else {
            iVar = this;
        }
        String strB = bVar.b();
        InstamartProduct instamartProduct = iVar.f74411k;
        if (Intrinsics.e(strB, instamartProduct != null ? instamartProduct.getProductId() : null)) {
            iVar.n.put(bVar.c(), Boolean.valueOf(bVar.d()));
        }
    }
}
