package androidx.compose.foundation.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i1 f5263a;
    public final androidx.compose.foundation.text.selection.p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.text.input.y f5264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.foundation.text.selection.b1 f5267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.text.input.r f5268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s2 f5269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u0 f5270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e1 f5271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f5272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5273l;

    public w1(i1 i1Var, androidx.compose.foundation.text.selection.p0 p0Var, androidx.compose.ui.text.input.y yVar, boolean z, boolean z2, androidx.compose.foundation.text.selection.b1 b1Var, androidx.compose.ui.text.input.r rVar, s2 s2Var, u0 u0Var, Function1 function1, int i2) {
        e1 e1Var = x.b;
        this.f5263a = i1Var;
        this.b = p0Var;
        this.f5264c = yVar;
        this.f5265d = z;
        this.f5266e = z2;
        this.f5267f = b1Var;
        this.f5268g = rVar;
        this.f5269h = s2Var;
        this.f5270i = u0Var;
        this.f5271j = e1Var;
        this.f5272k = function1;
        this.f5273l = i2;
    }

    public final void a(List list) {
        androidx.work.impl.model.c cVar = this.f5263a.f4758d;
        ArrayList arrayListG0 = CollectionsKt.G0(list);
        arrayListG0.add(0, new androidx.compose.ui.text.input.h());
        this.f5272k.invoke(cVar.c(arrayListG0));
    }
}
