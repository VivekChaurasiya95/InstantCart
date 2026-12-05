package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e1;
import com.google.firebase.sessions.settings.RemoteSettings;
import defpackage.w;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayoutManager f12298a;
    public k b;

    public c(i iVar) {
        this.f12298a = iVar;
    }

    @Override // androidx.viewpager2.widget.j
    public final void a(int i2) {
    }

    @Override // androidx.viewpager2.widget.j
    public final void b(int i2, float f2, int i3) {
        if (this.b == null) {
            return;
        }
        float f3 = -f2;
        int i4 = 0;
        while (true) {
            LinearLayoutManager linearLayoutManager = this.f12298a;
            if (i4 >= linearLayoutManager.H()) {
                return;
            }
            View viewG = linearLayoutManager.G(i4);
            if (viewG == null) {
                Locale locale = Locale.US;
                defpackage.e.f(w.l("LayoutManager returned a null child at pos ", RemoteSettings.FORWARD_SLASH_STRING, i4, linearLayoutManager.H(), " while transforming pages"));
                return;
            } else {
                this.b.c(viewG, (((e1) viewG.getLayoutParams()).a() - i2) + f3);
                i4++;
            }
        }
    }

    @Override // androidx.viewpager2.widget.j
    public final void c(int i2) {
    }
}
