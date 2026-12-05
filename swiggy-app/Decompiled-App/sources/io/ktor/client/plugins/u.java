package io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class u implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86039a = 1;

    public /* synthetic */ u(w wVar) {
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f86039a) {
            case 0:
                ((z) obj).getClass();
                ((io.ktor.client.request.c) obj2).getClass();
                return Unit.f87273a;
            default:
                int iIntValue = ((Integer) obj2).intValue();
                ((y) obj).getClass();
                long jMin = Math.min((long) (Math.pow(2.0d, iIntValue - 1) * 1000.0d), 60000L);
                Random.f87473a.getClass();
                return Long.valueOf(Random.b.f(1000L) + jMin);
        }
    }
}
