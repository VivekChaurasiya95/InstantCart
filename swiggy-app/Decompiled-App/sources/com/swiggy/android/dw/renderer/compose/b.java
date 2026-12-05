package com.swiggy.android.dw.renderer.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25468a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.swiggy.android.dw.schema.model.v2.l f25469c;

    public /* synthetic */ b(h hVar, com.swiggy.android.dw.schema.model.v2.l lVar, int i2, int i3) {
        this.f25468a = i3;
        this.b = hVar;
        this.f25469c = lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f25468a;
        com.swiggy.android.dw.schema.model.v2.l lVar = this.f25469c;
        h hVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                c.a(hVar, lVar, mVar, androidx.compose.runtime.j.t(9));
                break;
            case 1:
                c.b(hVar, lVar, mVar, androidx.compose.runtime.j.t(28041));
                break;
            default:
                c.c(hVar, lVar, mVar, androidx.compose.runtime.j.t(224649));
                break;
        }
        return Unit.f87273a;
    }
}
