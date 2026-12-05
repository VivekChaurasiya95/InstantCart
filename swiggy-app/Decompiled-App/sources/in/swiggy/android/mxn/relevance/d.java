package in.swiggy.android.mxn.relevance;

import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.apputils.relevance.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Relevance f60039a;
    public final in.swiggy.android.mvvm.base.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.apputils.relevance.interfaces.b f60040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PageType f60041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.b f60043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f60044g;

    public d(Relevance relevance, in.swiggy.android.mvvm.base.a aVar, in.swiggy.android.apputils.relevance.interfaces.b bVar, PageType pageType, String str) {
        aVar.getClass();
        bVar.getClass();
        this.f60039a = relevance;
        this.b = aVar;
        this.f60040c = bVar;
        this.f60041d = pageType;
        this.f60042e = str;
    }

    public /* synthetic */ d(Relevance relevance, in.swiggy.android.mvvm.base.a aVar, in.swiggy.android.apputils.relevance.interfaces.b bVar, PageType pageType) {
        this(relevance, aVar, bVar, pageType, null);
    }
}
