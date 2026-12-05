package androidx.activity.compose;

import in.swiggy.android.instamart.discovery.landing.compose.screen.d0;
import in.swiggy.android.widget.menu.header.compose.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f143a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f146e;

    public /* synthetic */ j(boolean z, Function0 function0, int i2, int i3) {
        this.f143a = 0;
        this.b = z;
        this.f146e = function0;
        this.f144c = i2;
        this.f145d = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f143a;
        int i3 = this.f145d;
        int i4 = this.f144c;
        boolean z = this.b;
        Object obj3 = this.f146e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                coil3.svg.internal.a.a(z, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i3);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i4 | 1);
                d0.f(iT, i3, (androidx.compose.runtime.m) obj, (androidx.compose.ui.q) obj3, z);
                break;
            default:
                ((Integer) obj2).getClass();
                h0.q((androidx.compose.ui.g) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i3);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ j(Object obj, boolean z, int i2, int i3, int i4) {
        this.f143a = i4;
        this.f146e = obj;
        this.b = z;
        this.f144c = i2;
        this.f145d = i3;
    }
}
