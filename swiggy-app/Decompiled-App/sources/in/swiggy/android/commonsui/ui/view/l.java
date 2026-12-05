package in.swiggy.android.commonsui.ui.view;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HorizontalTextLayout f32514a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f32515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f32516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f32517e;

    public /* synthetic */ l(HorizontalTextLayout horizontalTextLayout, long j2, long j3, int i2, j jVar) {
        this.f32514a = horizontalTextLayout;
        this.b = j2;
        this.f32515c = j3;
        this.f32516d = i2;
        this.f32517e = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HorizontalTextLayout horizontalTextLayout = this.f32514a;
        horizontalTextLayout.f32463a.postDelayed(new androidx.camera.camera2.internal.compat.d(horizontalTextLayout, this.f32515c, this.f32516d, this.f32517e), this.b);
        return Unit.f87273a;
    }
}
