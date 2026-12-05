package in.swiggy.android.dish.search;

import androidx.databinding.ObservableInt;
import in.swiggy.android.mvvm.services.k;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f43829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f43830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f43831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f43832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f43833h;

    public e(List list, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        list.getClass();
        this.f43829d = cVar;
        this.f43830e = kVar;
        b bVar = (b) CollectionsKt.W(0, list);
        if (bVar != null) {
            bVar.f43814k = true;
        } else {
            bVar = null;
        }
        this.f43831f = bVar;
        this.f43832g = new ObservableInt();
        this.f43833h = LazyKt.lazy(new in.swiggy.android.dataencryption.c(this, 16));
    }
}
