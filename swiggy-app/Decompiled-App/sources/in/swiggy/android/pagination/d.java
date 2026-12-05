package in.swiggy.android.pagination;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.usecases.e0;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_base.store.l;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.home.model.m;
import in.swiggy.android.tejas.im.configs.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f61605a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f61606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f61607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f61608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f61609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f61610g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f61611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IFeatureFlags f61612i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f61613j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f61614k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f61615l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Long f61616m;
    public Map n;
    public b o;
    public final Lazy p;
    public final Lazy q;

    public d(ArrayList arrayList, BusinessLine businessLine, Function0 function0, Function0 function1, e0 e0Var) {
        arrayList.getClass();
        businessLine.getClass();
        function0.getClass();
        function1.getClass();
        this.f61605a = arrayList;
        this.b = businessLine;
        this.f61606c = function0;
        this.f61607d = function1;
        this.f61608e = e0Var;
        this.p = LazyKt.lazy(new c(this, 0));
        this.q = LazyKt.lazy(new c(this, 1));
    }

    public static int a(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            if (!(aVar instanceof in.swiggy.android.pagination.viewmodels.a) && !(aVar instanceof in.swiggy.android.pagination.viewmodels.f) && !(aVar instanceof in.swiggy.android.pagination.viewmodels.g) && !(aVar instanceof in.swiggy.android.pagination.viewmodels.e) && !(aVar instanceof in.swiggy.android.pagination.viewmodels.b)) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public static String b(i iVar, StoreType storeType) {
        Object next;
        Iterator it = iVar.j().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((l) next).f54250h != storeType);
        l lVar = (l) next;
        if (lVar != null) {
            return lVar.f54244a;
        }
        return null;
    }

    public static void e(d dVar, boolean z, String str, int i2, Integer num, ArrayList arrayList, boolean z2, int i3, int i4, int i5, int i6) {
        if ((i6 & 1) != 0) {
            z = true;
        }
        String str2 = (i6 & 2) != 0 ? null : str;
        int i7 = (i6 & 4) != 0 ? 0 : i2;
        Integer num2 = (i6 & 8) != 0 ? null : num;
        ArrayList arrayList2 = (i6 & 16) != 0 ? null : arrayList;
        boolean z3 = (i6 & 32) != 0 ? false : z2;
        int i8 = (i6 & 64) != 0 ? -1 : i3;
        int i9 = (i6 & 128) == 0 ? i4 : -1;
        int i10 = (i6 & 256) != 0 ? 0 : i5;
        if (arrayList2 == null) {
            arrayList2 = dVar.f61605a;
        }
        if (dVar.f61614k) {
            arrayList2.add((in.swiggy.android.pagination.viewmodels.f) dVar.q.getF87262a());
            return;
        }
        if (arrayList2.isEmpty() || !z) {
            if (arrayList2.isEmpty() || !z3) {
                return;
            }
            arrayList2.add(new in.swiggy.android.pagination.viewmodels.b(i8, i9));
            return;
        }
        in.swiggy.android.commons.utils.contextservice.c cVar = dVar.f61610g;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        k kVar = dVar.f61609f;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        dagger.a aVar = dVar.f61611h;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        IFeatureFlags iFeatureFlags = dVar.f61612i;
        if (iFeatureFlags != null) {
            arrayList2.add(new in.swiggy.android.pagination.viewmodels.e(cVar, i7, kVar, str2, num2, aVar, iFeatureFlags, i10, dVar.b));
        } else {
            Intrinsics.l("featureFlags");
            throw null;
        }
    }

    public final void c() {
        boolean zO;
        if (this.b != BusinessLine.Instamart) {
            zO = false;
        } else {
            IFeatureFlags iFeatureFlags = this.f61612i;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            zO = j.O(iFeatureFlags.getValue("android_im_stop_auto_pagination_on_error"), false);
        }
        if (zO) {
            this.f61614k = false;
            this.f61613j = 0;
        }
        Lazy lazy = this.p;
        in.swiggy.android.pagination.viewmodels.g gVar = (in.swiggy.android.pagination.viewmodels.g) lazy.getF87262a();
        ArrayList arrayList = this.f61605a;
        arrayList.remove(gVar);
        arrayList.remove((in.swiggy.android.pagination.viewmodels.f) this.q.getF87262a());
        arrayList.add((in.swiggy.android.pagination.viewmodels.g) lazy.getF87262a());
    }

    public final void d(m mVar, List list, boolean z) {
        mVar.getClass();
        list.getClass();
        this.f61614k = mVar.f();
        this.f61615l = mVar.b();
        this.f61616m = mVar.c();
        in.swiggy.android.tejas.feature.listing.pagination.model.a aVarD = mVar.d();
        this.n = aVarD != null ? aVarD.getExtras() : null;
        in.swiggy.android.pagination.viewmodels.g gVar = (in.swiggy.android.pagination.viewmodels.g) this.p.getF87262a();
        ArrayList arrayList = this.f61605a;
        arrayList.remove(gVar);
        arrayList.remove((in.swiggy.android.pagination.viewmodels.f) this.q.getF87262a());
        this.f61613j = ((z ? a(arrayList) : 0) - 1) + ((mVar.e() <= 0 || mVar.e() > list.size()) ? (int) Math.ceil(((double) list.size()) / 2.0d) : mVar.e());
        if (this.f61614k && list.isEmpty()) {
            this.f61606c.invoke();
        }
    }

    public final void f(int i2, boolean z) {
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0 || (!this.f61614k && !z)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            List listE0 = CollectionsKt.E0(this.f61605a);
            if (i2 < listE0.size() - 1) {
                listE0 = listE0.subList(0, i2);
            }
            if (a(listE0) >= this.f61613j) {
                this.f61606c.invoke();
            }
        }
    }

    public final void g() {
        this.f61613j = 0;
        this.f61615l = null;
        this.f61616m = null;
        this.f61614k = false;
        this.n = null;
        this.o = null;
    }
}
