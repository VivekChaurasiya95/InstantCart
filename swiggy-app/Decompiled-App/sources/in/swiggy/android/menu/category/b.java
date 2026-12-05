package in.swiggy.android.menu.category;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.mxn.grid.viewmodels.a0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.itemcategory.models.a f55664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f55665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f55666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f55667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f55668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f55669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f55670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f55671j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f55672k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f55673l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, ArrayList arrayList) {
        super(arrayList, false);
        cVar.getClass();
        final int i2 = 0;
        this.f55664c = aVar;
        this.f55665d = cVar;
        this.f55666e = arrayList;
        this.f55667f = -1;
        this.f55671j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.category.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.f55668g;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Food, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar = bVar.f55669h;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 30);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar2 = bVar.f55664c;
                        return new a0(aVar2 != null ? aVar2.d() : null, bVar.f55665d, bVar.b().size(), false, false);
                }
            }
        });
        final int i3 = 1;
        this.f55672k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.category.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.f55668g;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Food, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar = bVar.f55669h;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 30);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar2 = bVar.f55664c;
                        return new a0(aVar2 != null ? aVar2.d() : null, bVar.f55665d, bVar.b().size(), false, false);
                }
            }
        });
        final int i4 = 2;
        Function0 function0 = new Function0(this) { // from class: in.swiggy.android.menu.category.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.f55668g;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Food, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar = bVar.f55669h;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 30);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar2 = bVar.f55664c;
                        return new a0(aVar2 != null ? aVar2.d() : null, bVar.f55665d, bVar.b().size(), false, false);
                }
            }
        };
        Lazy lazy = p.f32020a;
        this.f55673l = LazyKt.lazy(LazyThreadSafetyMode.NONE, function0);
    }

    @Override // in.swiggy.android.menu.category.k
    public final ArrayList a() {
        return this.f55666e;
    }

    public final ArrayList b() {
        Object objU = CollectionsKt.U(this.f55666e);
        objU.getClass();
        return ((h) objU).f55691f;
    }

    public final void c() {
        ArrayList arrayListB = b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListB) {
            if (obj instanceof in.swiggy.android.listingkit.interfaces.p) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.listingkit.interfaces.p) it.next()).f3(0);
        }
    }

    public final void d() {
        if (this.f55667f > -1) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(this.f55667f, b());
            if (aVar instanceof in.swiggy.android.listingkit.interfaces.p) {
                ((in.swiggy.android.listingkit.interfaces.p) aVar).f3(100);
            }
        }
    }

    @Override // in.swiggy.android.menu.category.k, in.swiggy.android.mvvm.base.a
    public final void init() {
        ((a0) this.f55673l.getF87262a()).c(true);
    }
}
