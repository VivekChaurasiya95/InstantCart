package in.swiggy.android.tejas.network.providers;

import com.bumptech.glide.f;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends io.reactivex.subscribers.a {
    final /* synthetic */ io.reactivex.functions.a $onCompleted;
    final /* synthetic */ io.reactivex.functions.b $onError;
    final /* synthetic */ io.reactivex.functions.b $onNext;
    final /* synthetic */ d this$0;

    public b(d dVar, io.reactivex.functions.b bVar, io.reactivex.functions.b bVar2, io.reactivex.functions.a aVar) {
        this.this$0 = dVar;
        this.$onNext = bVar;
        this.$onError = bVar2;
        this.$onCompleted = aVar;
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        d dVar = this.this$0;
        io.reactivex.functions.a aVar = this.$onCompleted;
        dVar.getClass();
        f.g(aVar);
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        th.getClass();
        d.a(this.this$0, th, this.$onError);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        d dVar = this.this$0;
        io.reactivex.functions.b bVar = this.$onNext;
        dVar.getClass();
        f.h(bVar, obj);
    }
}
