package com.google.maps.android.compose;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/google/android/gms/maps/model/e;", "it", "Lcom/google/maps/android/compose/u;", "invoke", "(Lcom/google/android/gms/maps/model/e;)Lcom/google/maps/android/compose/u;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class MapApplier$attachClickListeners$10 extends Lambda implements Function1<com.google.android.gms.maps.model.e, u> {
    public final /* synthetic */ m b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapApplier$attachClickListeners$10(m mVar) {
        super(1);
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        com.google.android.gms.maps.model.e eVar = (com.google.android.gms.maps.model.e) obj;
        eVar.getClass();
        return d.c(this.b.f23412e, eVar);
    }
}
