package in.swiggy.android.pagination.viewmodels;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.services.k;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.landingkit.viewmodels.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f61630a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f61632d;

    public f(k kVar, BusinessLine businessLine) {
        businessLine.getClass();
        this.f61630a = kVar;
        this.b = businessLine;
        this.f61631c = businessLine == BusinessLine.Instamart ? -1 : 0;
        this.f61632d = new ObservableInt(kVar.t(in.swiggy.android.dls.f.colorPrimary, in.swiggy.android.apputils.c.e(6, null, businessLine)));
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_36dp);
    }

    @Override // in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f61632d.f(this.f61630a.t(in.swiggy.android.dls.f.colorPrimary, in.swiggy.android.apputils.c.e(6, null, this.b)));
    }
}
