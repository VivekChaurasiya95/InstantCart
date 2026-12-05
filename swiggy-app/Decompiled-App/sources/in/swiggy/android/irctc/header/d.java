package in.swiggy.android.irctc.header;

import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.irctc.model.e f55315a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f55316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f55317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f55318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f55319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f55320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f55321h;

    public d(in.swiggy.android.tejas.feature.irctc.model.e eVar, boolean z, boolean z2) {
        eVar.getClass();
        this.f55315a = eVar;
        this.b = z;
        this.f55316c = z2;
        this.f55319f = LazyKt.lazy(new a(this, 2));
        this.f55320g = new ObservableField("");
        this.f55321h = new ObservableField("");
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.tejas.feature.irctc.model.e eVar = this.f55315a;
        this.f55320g.f(eVar.getTitle());
        k kVar = this.f55317d;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        int iN = kVar.n(this.f55316c ? g.dimen_14dp : g.dimen_16dp);
        String imageId = eVar.getImageId();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f55318e;
        if (cVar != null) {
            this.f55321h.f(in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, iN, imageId, null, 56));
        } else {
            Intrinsics.l("contextService");
            throw null;
        }
    }
}
