package androidx.compose.ui.window;

import android.R;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.d0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends androidx.activity.t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function0 f8849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f8850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f8851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f8852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8853i;

    public o(Function0 function0, m mVar, View view, LayoutDirection layoutDirection, androidx.compose.ui.unit.d dVar, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), mVar.f8845e ? androidx.compose.ui.u.DialogWindowTheme : androidx.compose.ui.u.FloatingDialogWindowTheme), 0);
        this.f8849e = function0;
        this.f8850f = mVar;
        this.f8851g = view;
        Window window = getWindow();
        if (window == null) {
            defpackage.e.f("Dialog has no window");
            throw null;
        }
        m mVar2 = this.f8850f;
        Window window2 = getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.type = mVar2.f8847g;
            window2.setAttributes(attributes);
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        com.facebook.appevents.c.b0(window, this.f8850f.f8845e);
        window.setGravity(17);
        if (!this.f8850f.f8845e) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 28) {
                h.f8834a.a(attributes2);
            }
            if (i2 >= 30) {
                i iVar = i.f8835a;
                iVar.b(attributes2, 0);
                iVar.c(attributes2, 0);
            }
            window.setAttributes(attributes2);
        }
        l lVar = new l(getContext(), window);
        setTitle(this.f8850f.f8846f);
        lVar.setTag(androidx.compose.ui.s.compose_view_saveable_id_tag, "Dialog:" + uuid);
        lVar.setClipChildren(false);
        lVar.setElevation(dVar.v0(8.0f));
        lVar.setOutlineProvider(new androidx.compose.ui.graphics.layer.k(1));
        this.f8852h = lVar;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            c(viewGroup);
        }
        setContentView(lVar);
        ViewTreeLifecycleOwner.set(lVar, ViewTreeLifecycleOwner.get(view));
        ViewTreeViewModelStoreOwner.set(lVar, ViewTreeViewModelStoreOwner.get(view));
        lVar.setTag(androidx.savedstate.a.view_tree_saved_state_registry_owner, com.google.android.gms.dynamite.f.X(view));
        d(this.f8849e, this.f8850f, layoutDirection);
        com.google.android.play.core.splitinstall.o.u(getOnBackPressedDispatcher(), this, new Function1<d0, Unit>() { // from class: androidx.compose.ui.window.DialogWrapper$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                o oVar = this.b;
                if (oVar.f8850f.f8842a) {
                    oVar.f8849e.invoke();
                }
                return Unit.f87273a;
            }
        });
    }

    public static final void c(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof l) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                c(viewGroup2);
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    public final void d(Function0 function0, m mVar, LayoutDirection layoutDirection) {
        int i2;
        this.f8849e = function0;
        this.f8850f = mVar;
        SecureFlagPolicy secureFlagPolicy = mVar.f8843c;
        boolean zC = f.c(this.f8851g);
        int i3 = w.f8865a[secureFlagPolicy.ordinal()];
        int i4 = 0;
        if (i3 == 1) {
            zC = false;
        } else if (i3 == 2) {
            zC = true;
        } else if (i3 != 3) {
            androidx.work.impl.model.p.j();
            return;
        }
        Window window = getWindow();
        window.getClass();
        window.setFlags(zC ? 8192 : -8193, 8192);
        int i5 = n.f8848a[layoutDirection.ordinal()];
        if (i5 == 1) {
            i2 = 0;
        } else {
            if (i5 != 2) {
                androidx.work.impl.model.p.j();
                return;
            }
            i2 = 1;
        }
        l lVar = this.f8852h;
        lVar.setLayoutDirection(i2);
        boolean z = mVar.f8845e;
        boolean z2 = mVar.f8844d;
        Window window2 = lVar.f8838j;
        boolean z3 = (lVar.n && z2 == lVar.f8840l && z == lVar.f8841m) ? false : true;
        lVar.f8840l = z2;
        lVar.f8841m = z;
        if (z3) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            int i6 = z2 ? -2 : -1;
            if (i6 != attributes.width || !lVar.n) {
                window2.setLayout(i6, -2);
                lVar.n = true;
            }
        }
        setCanceledOnTouchOutside(mVar.b);
        Window window3 = getWindow();
        if (window3 != null) {
            if (!z) {
                i4 = Build.VERSION.SDK_INT < 31 ? 16 : 48;
            }
            window3.setSoftInputMode(i4);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        if (!this.f8850f.f8842a || !keyEvent.isTracking() || keyEvent.isCanceled() || i2 != 111) {
            return super.onKeyUp(i2, keyEvent);
        }
        this.f8849e.invoke();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        View childAt;
        int iB;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!this.f8850f.b) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
            }
            this.f8853i = false;
            return zOnTouchEvent;
        }
        l lVar = this.f8852h;
        lVar.getClass();
        if (Math.abs(motionEvent.getX()) <= Float.MAX_VALUE && Math.abs(motionEvent.getY()) <= Float.MAX_VALUE && (childAt = lVar.getChildAt(0)) != null) {
            int left = childAt.getLeft() + lVar.getLeft();
            int width = childAt.getWidth() + left;
            int top = childAt.getTop() + lVar.getTop();
            int height = childAt.getHeight() + top;
            int iB2 = kotlin.math.c.b(motionEvent.getX());
            if (left <= iB2 && iB2 <= width && top <= (iB = kotlin.math.c.b(motionEvent.getY())) && iB <= height) {
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0 || actionMasked == 1 || actionMasked == 3) {
                    this.f8853i = false;
                    return zOnTouchEvent;
                }
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0) {
            this.f8853i = true;
            return true;
        }
        if (actionMasked2 != 1) {
            if (actionMasked2 == 3) {
                this.f8853i = false;
                return zOnTouchEvent;
            }
        } else if (this.f8853i) {
            this.f8849e.invoke();
            this.f8853i = false;
            return true;
        }
        return zOnTouchEvent;
    }
}
