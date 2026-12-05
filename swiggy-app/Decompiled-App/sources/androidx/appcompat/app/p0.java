package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.c1;
import androidx.lifecycle.ViewTreeLifecycleOwner;

/* JADX INFO: loaded from: classes3.dex */
public class p0 extends androidx.activity.t implements m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n0 f290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o0 f291f;

    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.appcompat.app.o0] */
    public p0(Context context, int i2) {
        int i3;
        if (i2 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(androidx.appcompat.a.dialogTheme, typedValue, true);
            i3 = typedValue.resourceId;
        } else {
            i3 = i2;
        }
        super(context, i3);
        this.f291f = new androidx.core.view.l() { // from class: androidx.appcompat.app.o0
            @Override // androidx.core.view.l
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f289a.e(keyEvent);
            }
        };
        t tVarC = c();
        if (i2 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(androidx.appcompat.a.dialogTheme, typedValue2, true);
            i2 = typedValue2.resourceId;
        }
        ((n0) tVarC).T = i2;
        tVarC.d();
    }

    @Override // androidx.activity.t, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        n0 n0Var = (n0) c();
        n0Var.x();
        ((ViewGroup) n0Var.A.findViewById(R.id.content)).addView(view, layoutParams);
        n0Var.f288m.b(n0Var.f287l.getCallback());
    }

    public final t c() {
        if (this.f290e == null) {
            r rVar = t.f309a;
            this.f290e = new n0(getContext(), getWindow(), this, this);
        }
        return this.f290e;
    }

    public final void d() {
        ViewTreeLifecycleOwner.set(getWindow().getDecorView(), this);
        com.google.android.gms.dynamite.f.G0(getWindow().getDecorView(), this);
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(androidx.activity.l0.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        c().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return c1.b(this.f291f, getWindow().getDecorView(), this, keyEvent);
    }

    public final boolean e(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean f(int i2) {
        return c().g(1);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i2) {
        n0 n0Var = (n0) c();
        n0Var.x();
        return n0Var.f287l.findViewById(i2);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        c().b();
    }

    @Override // androidx.activity.t, android.app.Dialog
    public void onCreate(Bundle bundle) {
        c().a();
        super.onCreate(bundle);
        c().d();
    }

    @Override // androidx.activity.t, android.app.Dialog
    public final void onStop() {
        super.onStop();
        n0 n0Var = (n0) c();
        n0Var.A();
        a aVar = n0Var.o;
        if (aVar != null) {
            aVar.n(false);
        }
    }

    @Override // androidx.appcompat.app.m
    public final void onSupportActionModeFinished(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.m
    public final void onSupportActionModeStarted(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.m
    public final androidx.appcompat.view.b onWindowStartingSupportActionMode(androidx.appcompat.view.a aVar) {
        return null;
    }

    @Override // androidx.activity.t, android.app.Dialog
    public void setContentView(int i2) {
        d();
        c().h(i2);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i2) {
        super.setTitle(i2);
        c().k(getContext().getString(i2));
    }

    @Override // androidx.activity.t, android.app.Dialog
    public void setContentView(View view) {
        d();
        c().i(view);
    }

    @Override // androidx.activity.t, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        c().j(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        c().k(charSequence);
    }
}
