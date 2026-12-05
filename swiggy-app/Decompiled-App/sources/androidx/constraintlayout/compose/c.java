package androidx.constraintlayout.compose;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8906a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f8907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f8908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f8909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f8910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f8911g;

    public c(Object obj) {
        this.f8906a = obj;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.f8907c = new d(0);
        this.f8908d = new e(obj, -2, arrayList, 1);
        this.f8909e = new e(obj, 0, arrayList, 0);
        this.f8910f = new e(obj, -1, arrayList, 1);
        this.f8911g = new e(obj, 1, arrayList, 0);
    }

    public final void a(final s sVar) {
        this.b.add(new Function1<x, Unit>() { // from class: androidx.constraintlayout.compose.ConstrainScope$height$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                x xVar = (x) obj;
                xVar.getClass();
                xVar.a(this.b.f8906a).J = (androidx.constraintlayout.core.state.c) sVar.f8938a.invoke(xVar);
                return Unit.f87273a;
            }
        });
    }

    public final void b(final s sVar) {
        this.b.add(new Function1<x, Unit>() { // from class: androidx.constraintlayout.compose.ConstrainScope$width$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                x xVar = (x) obj;
                xVar.getClass();
                xVar.a(this.b.f8906a).I = (androidx.constraintlayout.core.state.c) sVar.f8938a.invoke(xVar);
                return Unit.f87273a;
            }
        });
    }
}
