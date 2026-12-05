package in.swiggy.android.tejas.network.providers;

import com.bumptech.glide.f;
import in.swiggy.android.accounts.viewmodel.i;
import in.swiggy.android.commons.utils.k;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends io.reactivex.subscribers.a {
    final /* synthetic */ io.reactivex.functions.a $onCompletedAction;
    final /* synthetic */ io.reactivex.functions.b $onErrorAction;
    final /* synthetic */ io.reactivex.functions.b $onNextAction;
    final /* synthetic */ d this$0;

    public c(d dVar, in.swiggy.android.payment.utility.placeorder.c cVar, in.swiggy.android.payment.utility.placeorder.c cVar2, i iVar) {
        this.this$0 = dVar;
        this.$onNextAction = cVar;
        this.$onErrorAction = cVar2;
        this.$onCompletedAction = iVar;
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        d dVar = this.this$0;
        io.reactivex.functions.a aVar = this.$onCompletedAction;
        dVar.getClass();
        f.g(aVar);
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        th.getClass();
        d.a(this.this$0, th, this.$onErrorAction);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        k kVar = (k) obj;
        kVar.getClass();
        d dVar = this.this$0;
        io.reactivex.functions.b bVar = this.$onNextAction;
        dVar.getClass();
        f.h(bVar, kVar);
    }
}
