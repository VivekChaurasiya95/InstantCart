package androidx.compose.ui.text.input;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.foundation.text.i0;
import androidx.compose.foundation.text.t1;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.x0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f8490a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f8491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function1 f8493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function1 f8494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y f8495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f8496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f8497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f8498j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f8499k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f8500l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f8501m;
    public a0 n;

    public c0(View view, androidx.compose.ui.platform.u uVar) {
        k kVar = new k(view);
        d0 d0Var = new d0(Choreographer.getInstance());
        this.f8490a = view;
        this.b = kVar;
        this.f8491c = d0Var;
        this.f8493e = TextInputServiceAndroid$onEditCommand$1.b;
        this.f8494f = TextInputServiceAndroid$onImeActionPerformed$1.b;
        this.f8495g = new y(4, "", a1.b);
        this.f8496h = j.f8514g;
        this.f8497i = new ArrayList();
        this.f8498j = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<BaseInputConnection>() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$baseInputConnection$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new BaseInputConnection(this.b.f8490a, false);
            }
        });
        this.f8500l = new b(uVar, kVar);
        this.f8501m = new androidx.compose.runtime.collection.c(new TextInputServiceAndroid$TextInputCommand[16]);
    }

    @Override // androidx.compose.ui.text.input.t
    public final void a() {
        i(TextInputServiceAndroid$TextInputCommand.StartInput);
    }

    @Override // androidx.compose.ui.text.input.t
    public final void b() {
        this.f8492d = false;
        this.f8493e = TextInputServiceAndroid$stopInput$1.b;
        this.f8494f = TextInputServiceAndroid$stopInput$2.b;
        this.f8499k = null;
        i(TextInputServiceAndroid$TextInputCommand.StopInput);
    }

    @Override // androidx.compose.ui.text.input.t
    public final void c() {
        i(TextInputServiceAndroid$TextInputCommand.HideKeyboard);
    }

    @Override // androidx.compose.ui.text.input.t
    public final void d(y yVar, y yVar2) {
        boolean z = (a1.b(this.f8495g.b, yVar2.b) && Intrinsics.e(this.f8495g.f8541c, yVar2.f8541c)) ? false : true;
        this.f8495g = yVar2;
        int size = this.f8497i.size();
        for (int i2 = 0; i2 < size; i2++) {
            u uVar = (u) ((WeakReference) this.f8497i.get(i2)).get();
            if (uVar != null) {
                uVar.d(yVar2);
            }
        }
        b bVar = this.f8500l;
        synchronized (bVar.f8478c) {
            bVar.f8485j = null;
            bVar.f8487l = null;
            bVar.f8486k = null;
            bVar.f8488m = CursorAnchorInfoController$invalidate$1$1.b;
            bVar.n = null;
            bVar.o = null;
        }
        if (Intrinsics.e(yVar, yVar2)) {
            if (z) {
                k kVar = this.b;
                int iF = a1.f(yVar2.b);
                int iE = a1.e(yVar2.b);
                a1 a1Var = this.f8495g.f8541c;
                int iF2 = a1Var != null ? a1.f(a1Var.f8309a) : -1;
                a1 a1Var2 = this.f8495g.f8541c;
                ((InputMethodManager) kVar.b.getF87262a()).updateSelection(kVar.f8520a, iF, iE, iF2, a1Var2 != null ? a1.e(a1Var2.f8309a) : -1);
                return;
            }
            return;
        }
        if (yVar != null && (!Intrinsics.e(yVar.f8540a.b, yVar2.f8540a.b) || (a1.b(yVar.b, yVar2.b) && !Intrinsics.e(yVar.f8541c, yVar2.f8541c)))) {
            k kVar2 = this.b;
            ((InputMethodManager) kVar2.b.getF87262a()).restartInput(kVar2.f8520a);
            return;
        }
        int size2 = this.f8497i.size();
        for (int i3 = 0; i3 < size2; i3++) {
            u uVar2 = (u) ((WeakReference) this.f8497i.get(i3)).get();
            if (uVar2 != null) {
                uVar2.e(this.f8495g, this.b);
            }
        }
    }

    @Override // androidx.compose.ui.text.input.t
    public final void e() {
        i(TextInputServiceAndroid$TextInputCommand.ShowKeyboard);
    }

    @Override // androidx.compose.ui.text.input.t
    public final void f(y yVar, j jVar, androidx.compose.foundation.text.e0 e0Var, i0 i0Var) {
        this.f8492d = true;
        this.f8495g = yVar;
        this.f8496h = jVar;
        this.f8493e = e0Var;
        this.f8494f = i0Var;
        i(TextInputServiceAndroid$TextInputCommand.StartInput);
    }

    @Override // androidx.compose.ui.text.input.t
    public final void g(y yVar, r rVar, x0 x0Var, t1 t1Var, androidx.compose.ui.geometry.c cVar, androidx.compose.ui.geometry.c cVar2) {
        b bVar = this.f8500l;
        synchronized (bVar.f8478c) {
            try {
                bVar.f8485j = yVar;
                bVar.f8487l = rVar;
                bVar.f8486k = x0Var;
                bVar.f8488m = t1Var;
                bVar.n = cVar;
                bVar.o = cVar2;
                if (bVar.f8480e || bVar.f8479d) {
                    bVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.ui.text.input.t
    public final void h(androidx.compose.ui.geometry.c cVar) {
        Rect rect;
        this.f8499k = new Rect(kotlin.math.c.b(cVar.f6993a), kotlin.math.c.b(cVar.b), kotlin.math.c.b(cVar.f6994c), kotlin.math.c.b(cVar.f6995d));
        if (!this.f8497i.isEmpty() || (rect = this.f8499k) == null) {
            return;
        }
        this.f8490a.requestRectangleOnScreen(new Rect(rect));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.text.input.a0, java.lang.Runnable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i(TextInputServiceAndroid$TextInputCommand textInputServiceAndroid$TextInputCommand) {
        this.f8501m.b(textInputServiceAndroid$TextInputCommand);
        if (this.n == null) {
            ?? r2 = new Runnable() { // from class: androidx.compose.ui.text.input.a0
                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindFocus;
                    c0 c0Var = this.f8476a;
                    k kVar = c0Var.b;
                    c0Var.n = null;
                    androidx.compose.runtime.collection.c cVar = c0Var.f8501m;
                    View view = c0Var.f8490a;
                    if (!view.isFocused() && (viewFindFocus = view.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
                        cVar.g();
                        return;
                    }
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                    Object[] objArr = cVar.f6310a;
                    int i2 = cVar.f6311c;
                    for (int i3 = 0; i3 < i2; i3++) {
                        TextInputServiceAndroid$TextInputCommand textInputServiceAndroid$TextInputCommand2 = (TextInputServiceAndroid$TextInputCommand) objArr[i3];
                        int i4 = b0.f8489a[textInputServiceAndroid$TextInputCommand2.ordinal()];
                        if (i4 == 1) {
                            Boolean bool = Boolean.TRUE;
                            ref$ObjectRef.f87429a = bool;
                            ref$ObjectRef2.f87429a = bool;
                        } else if (i4 == 2) {
                            Boolean bool2 = Boolean.FALSE;
                            ref$ObjectRef.f87429a = bool2;
                            ref$ObjectRef2.f87429a = bool2;
                        } else if (i4 != 3 && i4 != 4) {
                            androidx.work.impl.model.p.j();
                            return;
                        } else if (!Intrinsics.e(ref$ObjectRef.f87429a, Boolean.FALSE)) {
                            ref$ObjectRef2.f87429a = Boolean.valueOf(textInputServiceAndroid$TextInputCommand2 == TextInputServiceAndroid$TextInputCommand.ShowKeyboard);
                        }
                    }
                    cVar.g();
                    if (Intrinsics.e(ref$ObjectRef.f87429a, Boolean.TRUE)) {
                        ((InputMethodManager) kVar.b.getF87262a()).restartInput(kVar.f8520a);
                    }
                    Boolean bool3 = (Boolean) ref$ObjectRef2.f87429a;
                    if (bool3 != null) {
                        if (bool3.booleanValue()) {
                            ((androidx.appcompat.app.w) kVar.f8521c.b).w();
                        } else {
                            ((androidx.appcompat.app.w) kVar.f8521c.b).s();
                        }
                    }
                    if (Intrinsics.e(ref$ObjectRef.f87429a, Boolean.FALSE)) {
                        ((InputMethodManager) kVar.b.getF87262a()).restartInput(kVar.f8520a);
                    }
                }
            };
            this.f8491c.execute(r2);
            this.n = r2;
        }
    }
}
