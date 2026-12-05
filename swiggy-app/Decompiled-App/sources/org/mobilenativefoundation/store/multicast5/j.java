package org.mobilenativefoundation.store.multicast5;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.o;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f90482a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f90483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f90484d;

    /* JADX WARN: Type inference failed for: r2v1, types: [org.mobilenativefoundation.store.multicast5.i] */
    public j(Function2 function2, o oVar) {
        this.f90482a = oVar;
        this.b = function2;
        final int i2 = 0;
        this.f90483c = new Function0(this) { // from class: org.mobilenativefoundation.store.multicast5.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                j jVar = this.b;
                switch (i3) {
                    case 0:
                        return new n(jVar.b, jVar.f90482a);
                    default:
                        return (n) jVar.f90483c.invoke();
                }
            }
        };
        final int i3 = 1;
        this.f90484d = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0(this) { // from class: org.mobilenativefoundation.store.multicast5.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        return new n(jVar.b, jVar.f90482a);
                    default:
                        return (n) jVar.f90483c.invoke();
                }
            }
        });
    }

    public final f0 a(boolean z) {
        return new f0(new Multicaster$newDownstream$2(this, z, null));
    }
}
