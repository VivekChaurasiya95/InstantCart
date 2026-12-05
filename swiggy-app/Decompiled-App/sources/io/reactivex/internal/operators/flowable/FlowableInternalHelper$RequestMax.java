package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes3.dex */
public enum FlowableInternalHelper$RequestMax implements io.reactivex.functions.b {
    INSTANCE;

    @Override // io.reactivex.functions.b
    public void accept(org.reactivestreams.c cVar) throws Exception {
        cVar.request(Long.MAX_VALUE);
    }
}
