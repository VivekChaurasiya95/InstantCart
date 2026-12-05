package in.swiggy.android.feature.collection.viewmodel;

import androidx.databinding.ObservableField;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.services.k;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.restaurant.model.b f48251a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f48252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f48253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f48254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d0 f48255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f48256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f48257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f48258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f48259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f48260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f48261l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f48262m;
    public final in.swiggy.android.tejas.feature.restaurant.model.c n;
    public final String o;
    public final String p;

    public b(in.swiggy.android.tejas.feature.restaurant.model.b bVar, BusinessLine businessLine) {
        bVar.getClass();
        businessLine.getClass();
        this.f48251a = bVar;
        this.b = businessLine;
        this.f48252c = 3.44f;
        this.f48257h = 8;
        this.f48258i = LazyKt.lazy(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 16));
        this.f48261l = new ObservableField();
        this.f48262m = com.bumptech.glide.d.Q();
        in.swiggy.android.tejas.feature.restaurant.model.c cVarA = bVar.a();
        this.n = cVarA;
        this.o = cVarA.f();
        this.p = cVarA.c();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean z;
        boolean z2;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f48254e;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        this.f48259j = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d();
        this.f48252c = Float.parseFloat(this.f48251a.a().a());
        in.swiggy.android.tejas.feature.restaurant.model.c cVar2 = this.n;
        HashMap mapE = p0.e(new Pair("bannerId", cVar2.d()));
        int i2 = a.f48250a[cVar2.g().ordinal()];
        if (i2 == 1) {
            this.f48257h = 8;
            this.f48256g = 0;
            this.f48260k = kotlin.math.c.b(this.f48259j / this.f48252c);
        } else if (i2 != 2) {
            this.f48257h = 8;
            this.f48256g = 8;
        } else {
            this.f48257h = 0;
            this.f48256g = 8;
            this.f48260k = this.f48259j;
        }
        if (this.b != BusinessLine.Dineout) {
            z = false;
        } else {
            d0 d0Var = this.f48255f;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (d0Var.i()) {
                z = true;
            } else {
                z = false;
            }
        }
        in.swiggy.android.commons.utils.contextservice.c cVar3 = this.f48254e;
        if (cVar3 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        int i3 = this.f48260k;
        int i4 = this.f48259j;
        String strB = cVar2.b();
        if (z) {
            d0 d0Var2 = this.f48255f;
            if (d0Var2 == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (d0Var2.h()) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.f48261l.f(((in.swiggy.android.commons.utils.contextservice.b) cVar3).w(i3, i4, this.b, strB, mapE, z, z2));
    }
}
