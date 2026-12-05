package androidx.navigationevent.compose;

import androidx.compose.foundation.o1;
import androidx.navigationevent.g;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends androidx.navigationevent.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o1 f11223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f11224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Function0 f11225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Function0 f11226k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Function0 f11227l;

    public a(g gVar, o1 o1Var) {
        super(gVar, false, 0);
        this.f11223h = o1Var;
        this.f11224i = new androidx.activity.compose.b(24);
        this.f11225j = new androidx.activity.compose.b(25);
        this.f11226k = new androidx.activity.compose.b(26);
        this.f11227l = new androidx.activity.compose.b(27);
    }

    @Override // androidx.navigationevent.e
    public final void a() {
        this.f11223h.invoke(this.f11251d);
        this.f11226k.invoke();
    }

    @Override // androidx.navigationevent.e
    public final void b() {
        this.f11223h.invoke(this.f11251d);
        this.f11227l.invoke();
    }

    @Override // androidx.navigationevent.e
    public final void c(androidx.navigationevent.b bVar) {
        this.f11223h.invoke(this.f11251d);
    }

    @Override // androidx.navigationevent.e
    public final void d(androidx.navigationevent.b bVar) {
        this.f11223h.invoke(this.f11251d);
    }

    @Override // androidx.navigationevent.e
    public final void e() {
        this.f11223h.invoke(this.f11251d);
        this.f11224i.invoke();
    }
}
