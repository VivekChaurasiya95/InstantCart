package androidx.compose.ui;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.k1;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.h1;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements androidx.compose.ui.node.i {
    public androidx.concurrent.futures.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7912c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f7914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p f7915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k1 f7916g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g1 f7917h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7918i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7919j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7920k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7921l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Function0 f7922m;
    public boolean n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f7911a = this;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7913d = -1;

    public final d0 O0() {
        androidx.concurrent.futures.q qVar = this.b;
        if (qVar != null) {
            return qVar;
        }
        androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(androidx.compose.ui.node.k.k(this).getCoroutineContext().plus(new h1((kotlinx.coroutines.g1) androidx.compose.ui.node.k.k(this).getCoroutineContext().get(a0.b))));
        this.b = qVarA;
        return qVarA;
    }

    public boolean P0() {
        return !(this instanceof androidx.compose.foundation.q);
    }

    public void Q0() {
        if (this.n) {
            androidx.compose.ui.internal.a.c("node attached multiple times");
        }
        if (this.f7917h == null) {
            androidx.compose.ui.internal.a.c("attach invoked on a node without a coordinator");
        }
        this.n = true;
        this.f7920k = true;
    }

    public void R0() {
        if (!this.n) {
            androidx.compose.ui.internal.a.c("Cannot detach a node that is not attached");
        }
        if (this.f7920k) {
            androidx.compose.ui.internal.a.c("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.f7921l) {
            androidx.compose.ui.internal.a.c("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.n = false;
        androidx.concurrent.futures.q qVar = this.b;
        if (qVar != null) {
            kotlinx.coroutines.n.h(qVar, new ModifierNodeDetachedCancellationException());
            this.b = null;
        }
    }

    public void S0() {
    }

    public void T0() {
    }

    public void U0() {
    }

    public void V0() {
        if (!this.n) {
            androidx.compose.ui.internal.a.c("reset() called on an unattached node");
        }
        U0();
    }

    public void W0() {
        if (!this.n) {
            androidx.compose.ui.internal.a.c("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.f7920k) {
            androidx.compose.ui.internal.a.c("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.f7920k = false;
        S0();
        this.f7921l = true;
    }

    public void X0() {
        if (!this.n) {
            androidx.compose.ui.internal.a.c("node detached multiple times");
        }
        if (this.f7917h == null) {
            androidx.compose.ui.internal.a.c("detach invoked on a node without a coordinator");
        }
        if (!this.f7921l) {
            androidx.compose.ui.internal.a.c("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.f7921l = false;
        Function0 function0 = this.f7922m;
        if (function0 != null) {
            function0.invoke();
        }
        T0();
    }

    public void Y0(p pVar) {
        this.f7911a = pVar;
    }

    public void Z0(g1 g1Var) {
        this.f7917h = g1Var;
    }
}
