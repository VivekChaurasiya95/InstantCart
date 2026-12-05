package androidx.compose.foundation.text.contextmenu.internal;

import in.swiggy.android.compose.screen.host.s0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4621a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f4622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4623d;

    public /* synthetic */ i(androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, int i2, int i3) {
        this.f4621a = 5;
        this.b = qVar;
        this.f4622c = fVar;
        this.f4623d = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f4621a;
        int i3 = this.f4623d;
        androidx.compose.runtime.internal.f fVar = this.f4622c;
        androidx.compose.ui.q qVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                com.facebook.appevents.cloudbridge.c.c(qVar, fVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                com.facebook.appevents.cloudbridge.c.d(qVar, fVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 2:
                o.d(qVar, fVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 3:
                in.swiggy.address.formV2.ui.common.b.c(qVar, fVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 4:
                s0.i(qVar, fVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                in.swiggy.android.widget.grid.open.item.v4.compose.y.r(qVar, fVar, mVar, androidx.compose.runtime.j.t(49), i3);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i(androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, int i2, int i3, byte b) {
        this.f4621a = i3;
        this.b = qVar;
        this.f4622c = fVar;
        this.f4623d = i2;
    }
}
