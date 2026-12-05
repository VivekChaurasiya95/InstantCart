package androidx.lifecycle;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10878a;
    public final /* synthetic */ MediatorLiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10879c;

    public /* synthetic */ i(MediatorLiveData mediatorLiveData, Object obj, int i2) {
        this.f10878a = i2;
        this.b = mediatorLiveData;
        this.f10879c = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f10878a;
        Object obj2 = this.f10879c;
        MediatorLiveData mediatorLiveData = this.b;
        switch (i2) {
            case 0:
                return Transformations.map$lambda$0(mediatorLiveData, (Function1) obj2, obj);
            case 1:
                return Transformations.distinctUntilChanged$lambda$0(mediatorLiveData, (Ref$BooleanRef) obj2, obj);
            default:
                return Transformations.map$lambda$1(mediatorLiveData, (androidx.arch.core.util.a) obj2, obj);
        }
    }
}
