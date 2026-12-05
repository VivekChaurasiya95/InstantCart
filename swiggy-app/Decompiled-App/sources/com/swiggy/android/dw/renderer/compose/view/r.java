package com.swiggy.android.dw.renderer.compose.view;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25656a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f25657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f25658d;

    public /* synthetic */ r(int i2, androidx.compose.ui.q qVar, Function0 function0, boolean z) {
        this.f25656a = 2;
        this.f25657c = function0;
        this.b = z;
        this.f25658d = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f25656a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                y.c(androidx.compose.runtime.j.t(1), mVar, this.f25658d, this.f25657c, this.b);
                break;
            case 1:
                y.d(androidx.compose.runtime.j.t(1), mVar, this.f25658d, this.f25657c, this.b);
                break;
            default:
                in.swiggy.android.compose.instamart.giftcard.customization.ui.n.q(androidx.compose.runtime.j.t(1), mVar, this.f25658d, this.f25657c, this.b);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ r(boolean z, Function0 function0, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f25656a = i3;
        this.b = z;
        this.f25657c = function0;
        this.f25658d = qVar;
    }
}
