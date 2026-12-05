package androidx.lifecycle;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10842a;
    public final /* synthetic */ MediatorLiveData b;

    public /* synthetic */ c(MediatorLiveData mediatorLiveData, int i2) {
        this.f10842a = i2;
        this.b = mediatorLiveData;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f10842a;
        MediatorLiveData mediatorLiveData = this.b;
        switch (i2) {
            case 0:
                return CoroutineLiveDataKt.AnonymousClass2.invokeSuspend$lambda$0(mediatorLiveData, obj);
            case 1:
                return Transformations.switchMap$lambda$0$0(mediatorLiveData, obj);
            default:
                return Transformations.AnonymousClass2.onChanged$lambda$0(mediatorLiveData, obj);
        }
    }
}
