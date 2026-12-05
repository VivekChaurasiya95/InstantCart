package in.swiggy.android.commonapp.search.compose.result.overlays;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.processors.c f31653a;
    public final in.swiggy.android.mvvm.services.k b;

    public n(io.reactivex.processors.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        cVar.getClass();
        kVar.getClass();
        this.f31653a = cVar;
        this.b = kVar;
    }

    public final kotlinx.coroutines.flow.a a() {
        return kotlinx.coroutines.flow.i.f(new SearchFeedbackAcknowledgementSourceImpl$links$1(this, null));
    }
}
