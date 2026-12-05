package in.swiggy.android.compose.screen.host;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class p2 implements Function1 {
    public static final p2 b = new p2(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p2 f35356c = new p2(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35357a;

    public /* synthetic */ p2(int i2) {
        this.f35357a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f35357a) {
            case 0:
                throw new IllegalStateException(defpackage.w.j(obj, "Unknown screen "));
            default:
                throw new IllegalStateException(defpackage.w.j(obj, "Unknown screen "));
        }
    }
}
