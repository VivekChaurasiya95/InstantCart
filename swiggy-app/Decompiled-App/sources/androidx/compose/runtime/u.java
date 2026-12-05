package androidx.compose.runtime;

import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6809a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6811d;

    public /* synthetic */ u(Object obj, Object obj2, int i2, int i3) {
        this.f6809a = i3;
        this.f6810c = obj;
        this.f6811d = obj2;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f6809a;
        int i3 = this.b;
        Object obj3 = this.f6811d;
        Object obj4 = this.f6810c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                j.b((w1[]) obj4, (Function2) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((androidx.compose.runtime.internal.f) obj4).c(obj3, (m) obj, j.t(i3) | 1);
                break;
            case 2:
                ((Integer) obj2).getClass();
                com.facebook.appevents.f.b((com.facebook.appevents.j) obj4, (androidx.compose.ui.q) obj3, (m) obj, j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                com.facebook.appevents.internal.e.e((ThemeColorMode) obj4, (androidx.compose.runtime.internal.f) obj3, (m) obj, j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
