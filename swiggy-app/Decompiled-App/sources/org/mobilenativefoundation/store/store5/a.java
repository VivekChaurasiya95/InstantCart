package org.mobilenativefoundation.store.store5;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90506a;
    public final /* synthetic */ kotlin.f b;

    public /* synthetic */ a(kotlin.f fVar, int i2) {
        this.f90506a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f90506a;
        kotlin.f fVar = this.b;
        switch (i2) {
            case 0:
                obj.getClass();
                return new kotlinx.coroutines.flow.n(new coil.compose.h((kotlinx.coroutines.flow.g) ((a) fVar).invoke(obj), 25), new Fetcher$Companion$ofFlow$1$2(3, null), 1);
            default:
                obj.getClass();
                return new f0(new Fetcher$Companion$asFlow$1$1((Function2) fVar, obj, null));
        }
    }
}
