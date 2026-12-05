package androidx.compose.ui.graphics;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f7101f = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.u f7102a;
    public final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.graphics.layer.view.b f7103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f7105e;

    public h(androidx.compose.ui.platform.u uVar) {
        this.f7102a = uVar;
        e eVar = new e();
        this.f7105e = eVar;
        if (uVar.isAttachedToWindow()) {
            Context context = uVar.getContext();
            if (!this.f7104d) {
                context.getApplicationContext().registerComponentCallbacks(eVar);
                this.f7104d = true;
            }
        }
        uVar.addOnAttachStateChangeListener(new f(this, 0));
    }

    @Override // androidx.compose.ui.graphics.g0
    public final androidx.compose.ui.graphics.layer.b a() {
        androidx.compose.ui.graphics.layer.d hVar;
        androidx.compose.ui.graphics.layer.d fVar;
        androidx.compose.ui.graphics.layer.b bVar;
        synchronized (this.b) {
            try {
                androidx.compose.ui.platform.u uVar = this.f7102a;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    g.a(uVar);
                }
                if (i2 >= 29) {
                    fVar = new androidx.compose.ui.graphics.layer.f();
                } else {
                    if (f7101f) {
                        try {
                            hVar = new androidx.compose.ui.graphics.layer.e(this.f7102a);
                        } catch (Throwable unused) {
                            f7101f = false;
                            androidx.compose.ui.platform.u uVar2 = this.f7102a;
                            androidx.compose.ui.graphics.layer.view.b bVar2 = this.f7103c;
                            if (bVar2 == null) {
                                androidx.compose.ui.graphics.layer.view.b bVar3 = new androidx.compose.ui.graphics.layer.view.b(uVar2.getContext());
                                uVar2.addView(bVar3, -1);
                                this.f7103c = bVar3;
                                bVar2 = bVar3;
                            }
                            hVar = new androidx.compose.ui.graphics.layer.h(bVar2);
                        }
                    } else {
                        androidx.compose.ui.platform.u uVar3 = this.f7102a;
                        androidx.compose.ui.graphics.layer.view.b bVar4 = this.f7103c;
                        if (bVar4 == null) {
                            androidx.compose.ui.graphics.layer.view.b bVar5 = new androidx.compose.ui.graphics.layer.view.b(uVar3.getContext());
                            uVar3.addView(bVar5, -1);
                            this.f7103c = bVar5;
                            bVar4 = bVar5;
                        }
                        hVar = new androidx.compose.ui.graphics.layer.h(bVar4);
                    }
                    fVar = hVar;
                }
                bVar = new androidx.compose.ui.graphics.layer.b(fVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    @Override // androidx.compose.ui.graphics.g0
    public final void b(androidx.compose.ui.graphics.layer.b bVar) {
        synchronized (this.b) {
            if (!bVar.s) {
                bVar.s = true;
                bVar.b();
            }
        }
    }
}
