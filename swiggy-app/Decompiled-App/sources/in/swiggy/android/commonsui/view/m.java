package in.swiggy.android.commonsui.view;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends io.reactivex.subscribers.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwiggyCommonRecyclerView f32862a;

    public m(SwiggyCommonRecyclerView swiggyCommonRecyclerView) {
        this.f32862a = swiggyCommonRecyclerView;
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            this.f32862a.setContentLoading(bool.booleanValue());
        }
    }
}
