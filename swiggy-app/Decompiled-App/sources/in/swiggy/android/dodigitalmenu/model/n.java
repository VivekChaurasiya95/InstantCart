package in.swiggy.android.dodigitalmenu.model;

import androidx.appcompat.widget.a1;
import in.swiggy.android.dodigitalmenu.viewmodel.l0;
import in.swiggy.android.dodigitalmenu.viewmodel.t;
import in.swiggy.android.dodigitalmenu.viewmodel.v;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryWithTransitionEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ParentCategoryWithTransitionEntity f45995a;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f45996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f45997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f45998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f45999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l0 f46000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f46001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.viewmodel.n f46002i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f46003j;

    public n(ParentCategoryWithTransitionEntity parentCategoryWithTransitionEntity, p pVar, float f2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, l0 l0Var, v vVar, in.swiggy.android.dodigitalmenu.viewmodel.n nVar, t tVar) {
        parentCategoryWithTransitionEntity.getClass();
        pVar.getClass();
        cVar.getClass();
        hVar.getClass();
        gVar.getClass();
        this.f45995a = parentCategoryWithTransitionEntity;
        this.b = pVar;
        this.f45996c = f2;
        this.f45997d = cVar;
        this.f45998e = hVar;
        this.f45999f = gVar;
        this.f46000g = l0Var;
        this.f46001h = vVar;
        this.f46002i = nVar;
        this.f46003j = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            return Intrinsics.e(this.f45995a, nVar.f45995a) && Intrinsics.e(this.b, nVar.b) && Float.compare(this.f45996c, nVar.f45996c) == 0 && Intrinsics.e(this.f45997d, nVar.f45997d) && Intrinsics.e(this.f45998e, nVar.f45998e) && Intrinsics.e(this.f45999f, nVar.f45999f) && this.f46000g == nVar.f46000g && this.f46001h == nVar.f46001h && this.f46002i == nVar.f46002i && this.f46003j == nVar.f46003j;
        }
        return false;
    }

    public final int hashCode() {
        return this.f46003j.hashCode() + ((this.f46002i.hashCode() + ((this.f46001h.hashCode() + ((this.f46000g.hashCode() + ((this.f45999f.hashCode() + ((this.f45998e.hashCode() + ((this.f45997d.hashCode() + a1.c(this.f45996c, (this.b.hashCode() + (this.f45995a.hashCode() * 31)) * 31, 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ParentCategoryViewData(entity=" + this.f45995a + ", clickNavigationService=" + this.b + ", itemSpacing=" + this.f45996c + ", contextService=" + this.f45997d + ", imageUrlBuilder=" + this.f45998e + ", imageLoader=" + this.f45999f + ", analyticsListener=" + this.f46000g + ", onTransitionTrigger=" + this.f46001h + ", onShrinkProgress=" + this.f46002i + ", onRightmostItemCoordinatesAvailable=" + this.f46003j + ")";
    }
}
