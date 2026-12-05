package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3769a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3770c;

    public /* synthetic */ e0(com.moengage.richnotification.internal.builder.k kVar, int i2, int i3) {
        this.f3769a = 1;
        this.b = i2;
        this.f3770c = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f3769a;
        int i3 = this.f3770c;
        int i4 = this.b;
        switch (i2) {
            case 0:
                return new d0(i4, i3);
            case 1:
                return defpackage.w.g(i4, i3, "RichPush_6.4.1_TemplateHelper scaleBitmap() : Actual Dimension - width: ", "   height: ");
            default:
                return Integer.valueOf(i4 + i3);
        }
    }

    public /* synthetic */ e0(int i2, int i3, int i4) {
        this.f3769a = i4;
        this.b = i2;
        this.f3770c = i3;
    }
}
