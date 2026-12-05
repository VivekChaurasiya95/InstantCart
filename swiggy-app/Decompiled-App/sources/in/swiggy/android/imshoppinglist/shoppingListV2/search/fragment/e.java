package in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f53273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f53274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.b f53275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f53276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f53277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f53278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f53279j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f53280k;

    public e(k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, j jVar, dagger.b bVar) {
        kVar.getClass();
        cVar.getClass();
        jVar.getClass();
        bVar.getClass();
        this.f53273d = kVar;
        this.f53274e = cVar;
        this.f53275f = bVar;
        this.f53277h = new ObservableArrayList();
        this.f53278i = new ObservableBoolean(false);
        this.f53279j = new ObservableField("");
        this.f53280k = j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        ObservableArrayList observableArrayList = this.f53277h;
        Iterator<T> it = observableArrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        observableArrayList.clear();
    }
}
