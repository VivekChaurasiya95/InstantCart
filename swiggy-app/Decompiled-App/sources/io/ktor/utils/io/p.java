package io.ktor.utils.io;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class p implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86412a;
    public final /* synthetic */ m b;

    public /* synthetic */ p(m mVar, int i2) {
        this.f86412a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f86412a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) mVar;
                Throwable th = (Throwable) obj;
                if (th != null && hVar._closedCause == null) {
                    hVar.b(th);
                }
                break;
            default:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    mVar.b(th2);
                }
                break;
        }
        return Unit.f87273a;
    }
}
