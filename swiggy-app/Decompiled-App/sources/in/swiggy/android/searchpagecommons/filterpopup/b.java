package in.swiggy.android.searchpagecommons.filterpopup;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.ui.o;
import in.swiggy.android.payment.g;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.n;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f63824a;
    public final Facet b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f63825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.jvm.functions.d f63826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f63827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f63828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f63829g;

    public b(n nVar, Facet facet, int i2, kotlin.jvm.functions.d dVar, int i3) {
        nVar = (i3 & 1) != 0 ? null : nVar;
        facet = (i3 & 2) != 0 ? null : facet;
        this.f63824a = nVar;
        this.b = facet;
        this.f63825c = i2;
        this.f63826d = dVar;
        this.f63827e = "";
        this.f63828f = new ObservableBoolean(false);
        this.f63829g = new ObservableField(Integer.valueOf(g.TextRegular14spBlackGrape70));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        ObservableField observableField = this.f63829g;
        ObservableBoolean observableBoolean = this.f63828f;
        n nVar = this.f63824a;
        if (nVar != null) {
            observableBoolean.f(nVar.h());
            this.f63827e = nVar.i();
            if (observableBoolean.b) {
                observableField.f(Integer.valueOf(o.Bold14spBlackGrape70));
                return;
            }
            return;
        }
        Facet facet = this.b;
        if (facet != null) {
            observableBoolean.f(facet.getSelected());
            this.f63827e = facet.getTitle();
            if (observableBoolean.b) {
                observableField.f(Integer.valueOf(o.Bold14spBlackGrape70));
            }
        }
    }
}
