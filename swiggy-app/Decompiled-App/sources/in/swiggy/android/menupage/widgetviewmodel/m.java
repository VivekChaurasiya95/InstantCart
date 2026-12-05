package in.swiggy.android.menupage.widgetviewmodel;

import android.content.Context;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.filterchip.inline.UIType;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements in.swiggy.android.view.filtergroup.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f57052a;
    public in.swiggy.android.tejas.feature.menu.filter.model.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f57053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f57054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f57055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f57056f;

    public m(Function1 function1, in.swiggy.android.tejas.feature.menu.filter.model.a aVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar) {
        aVar.getClass();
        iVar.getClass();
        this.f57052a = function1;
        this.b = aVar;
        this.f57053c = jVar;
        this.f57054d = iVar;
        String strG = aVar.g();
        this.f57055e = strG == null ? androidx.compose.ui.unit.a.g() : strG;
        this.f57056f = Boolean.valueOf(this.b.j()).equals(Boolean.TRUE);
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final in.swiggy.android.dls.filterchip.inline.p V(Context context) {
        context.getClass();
        boolean zEquals = Boolean.valueOf(this.b.j()).equals(Boolean.TRUE);
        in.swiggy.android.tejas.feature.menu.filter.model.a aVar = this.b;
        String strF = zEquals ? aVar.f() : aVar.i();
        if (strF == null || StringsKt.T(strF)) {
            strF = null;
        }
        if (strF == null) {
            strF = this.b.f();
        }
        if (strF == null || StringsKt.T(strF)) {
            strF = null;
        }
        in.swiggy.android.tejas.feature.menu.filter.model.a aVar2 = this.b;
        if (strF == null) {
            String strG = aVar2.g();
            return new in.swiggy.android.dls.filterchip.inline.p(new in.swiggy.android.dls.filterchip.inline.a(strG != null ? strG : ""), this.f57055e, (UIType) null, new in.swiggy.android.menupage.viewmodel.q(5), 12);
        }
        String strG2 = aVar2.g();
        in.swiggy.android.dls.filterchip.inline.r rVar = new in.swiggy.android.dls.filterchip.inline.r(strF, new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f57053c, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(this.f57054d, BucketKey$BucketKeyValue.PASSIVE, null, 2)), false, new in.swiggy.android.menupage.viewmodel.q(3));
        String strB = this.b.b();
        return new in.swiggy.android.dls.filterchip.inline.p(new in.swiggy.android.dls.filterchip.inline.b(strG2, rVar, strB != null ? strB : "", null), this.f57055e, (UIType) null, new in.swiggy.android.menupage.viewmodel.q(4), 12);
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final String getId() {
        return this.f57055e;
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final boolean isChecked() {
        return this.f57056f;
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final boolean m() {
        return false;
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final void onClick() {
        in.swiggy.android.tejas.feature.menu.filter.model.a aVar = this.b;
        in.swiggy.android.tejas.feature.menu.filter.model.a aVarA = in.swiggy.android.tejas.feature.menu.filter.model.a.a(aVar, !aVar.j(), null, 507);
        this.b = aVarA;
        ((MenuFilterBadgeViewModelV5$createInlineViewModel$1) this.f57052a).invoke(aVarA);
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final String r0() {
        in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVarH = this.b.h();
        if (dVarH != null) {
            return dVarH.getTitle();
        }
        return null;
    }
}
