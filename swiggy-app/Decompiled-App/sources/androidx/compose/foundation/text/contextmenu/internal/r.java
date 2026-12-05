package androidx.compose.foundation.text.contextmenu.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4638a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f4639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4640d;

    public /* synthetic */ r(androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, int i2, int i3) {
        this.f4638a = i3;
        this.b = qVar;
        this.f4639c = fVar;
        this.f4640d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f4638a;
        int i3 = this.f4640d;
        androidx.compose.runtime.internal.f fVar = this.f4639c;
        androidx.compose.ui.q qVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                com.facebook.appevents.internal.e.d(qVar, fVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                com.facebook.appevents.internal.e.c(qVar, fVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
