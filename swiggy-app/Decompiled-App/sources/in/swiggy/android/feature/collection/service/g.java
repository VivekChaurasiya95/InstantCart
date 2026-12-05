package in.swiggy.android.feature.collection.service;

import in.swiggy.android.commonapp.databinding.r1;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollectionFragment f48181a;
    public dagger.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f48182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f48183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f48184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f48185f;

    public g(CollectionFragment collectionFragment) {
        collectionFragment.getClass();
        this.f48181a = collectionFragment;
        this.f48185f = LazyKt.lazy(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 15));
    }

    public final r1 a() {
        return (r1) this.f48185f.getF87262a();
    }
}
