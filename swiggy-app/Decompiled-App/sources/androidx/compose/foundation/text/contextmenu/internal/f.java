package androidx.compose.foundation.text.contextmenu.internal;

import android.R;
import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f4608a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f4609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f4610d;

    public f(g gVar, b bVar, b bVar2, View view) {
        this.f4608a = gVar;
        this.b = bVar;
        this.f4609c = bVar2;
        this.f4610d = view;
    }

    public final boolean a(Menu menu) {
        int i2;
        int i3;
        androidx.compose.foundation.text.contextmenu.data.c cVar = (androidx.compose.foundation.text.contextmenu.data.c) this.b.invoke();
        if (Intrinsics.e(cVar, null)) {
            return false;
        }
        menu.clear();
        List list = cVar.f4586a;
        int size = list.size();
        int i4 = 1;
        int i5 = 1;
        for (int i6 = 0; i6 < size; i6++) {
            androidx.compose.foundation.text.contextmenu.data.b bVar = (androidx.compose.foundation.text.contextmenu.data.b) list.get(i6);
            if (bVar instanceof androidx.compose.foundation.text.contextmenu.data.d) {
                i2 = i4 + 1;
                Object obj = bVar.f4585a;
                if (Intrinsics.e(obj, androidx.compose.foundation.text.contextmenu.data.e.f4589a)) {
                    i3 = R.id.cut;
                } else if (Intrinsics.e(obj, androidx.compose.foundation.text.contextmenu.data.e.b)) {
                    i3 = R.id.copy;
                } else if (Intrinsics.e(obj, androidx.compose.foundation.text.contextmenu.data.e.f4590c)) {
                    i3 = R.id.paste;
                } else if (Intrinsics.e(obj, androidx.compose.foundation.text.contextmenu.data.e.f4591d)) {
                    i3 = R.id.selectAll;
                } else {
                    i3 = Intrinsics.e(obj, androidx.compose.foundation.text.contextmenu.data.e.f4592e) ? R.id.autofill : i4;
                }
                androidx.compose.foundation.text.contextmenu.data.d dVar = (androidx.compose.foundation.text.contextmenu.data.d) bVar;
                MenuItem menuItemAdd = menu.add(i5, i3, i4, dVar.b);
                menuItemAdd.setShowAsAction(2);
                menuItemAdd.setOnMenuItemClickListener(new e(0, dVar, this));
            } else {
                if (bVar instanceof androidx.compose.foundation.text.contextmenu.data.h) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        i2 = i4 + 1;
                        androidx.compose.foundation.text.contextmenu.data.h hVar = (androidx.compose.foundation.text.contextmenu.data.h) bVar;
                        z.g(menu, i4, this.f4610d.getContext(), hVar.b, hVar.f4593c);
                    }
                } else if (bVar instanceof androidx.compose.foundation.text.contextmenu.data.f) {
                    i5++;
                }
            }
            i4 = i2;
        }
        return true;
    }
}
