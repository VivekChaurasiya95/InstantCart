package in.swiggy.android.mxn.feature.home.offer;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardGrid f58993a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f58994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f58995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f58996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f58997f;

    public e(CardGrid cardGrid, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        cardGrid.getClass();
        cVar.getClass();
        kVar.getClass();
        this.f58993a = cardGrid;
        this.b = cVar;
        this.f58994c = kVar;
        this.f58995d = new ObservableBoolean(false);
        this.f58996e = new ObservableField();
        this.f58997f = new ObservableField();
    }
}
