package com.swiggy.android.dw.renderer.compose.view.lottie;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.layout.p;
import com.swiggy.android.dw.renderer.compose.h;
import com.swiggy.android.dw.schema.properties.s4;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25634a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s4 f25635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f25636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f25637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f25638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f25639g;

    public /* synthetic */ a(h hVar, s4 s4Var, p pVar, int i2, int i3, int i4, int i5) {
        this.f25634a = i5;
        this.b = hVar;
        this.f25635c = s4Var;
        this.f25636d = pVar;
        this.f25637e = i2;
        this.f25638f = i3;
        this.f25639g = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f25634a;
        int i3 = this.f25639g;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                in.swiggy.android.nux.loginlimit.h.c(this.b, this.f25635c, this.f25636d, this.f25637e, this.f25638f, (m) obj, j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                c.a(this.b, this.f25635c, this.f25636d, this.f25637e, this.f25638f, (m) obj, j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
