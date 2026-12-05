package in.swiggy.android.menupage.subpages.couponcard.viewmodels;

import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.b f56570a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f56571c;

    public a(in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.b bVar) {
        bVar.getClass();
        this.f56570a = bVar;
        this.b = new ObservableField("");
        this.f56571c = new ObservableField("");
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.b bVar = this.f56570a;
        String title = bVar.getTitle();
        if (title == null) {
            title = "";
        }
        this.b.f(title);
        String description = bVar.getDescription();
        this.f56571c.f(description != null ? description : "");
    }
}
