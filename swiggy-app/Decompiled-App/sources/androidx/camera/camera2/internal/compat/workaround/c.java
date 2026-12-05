package androidx.camera.camera2.internal.compat.workaround;

import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.h0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1034a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1035c;

    public c(f1 f1Var, f1 f1Var2) {
        this.f1034a = f1Var2.a(TextureViewIsClosedQuirk.class);
        this.b = f1Var.a(PreviewOrientationIncorrectQuirk.class);
        this.f1035c = f1Var.a(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    public final void a(ArrayList arrayList) {
        if ((this.f1034a || this.b || this.f1035c) && arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((h0) it.next()).a();
            }
            in.swiggy.android.instamart_widgets.di.b.s("ForceCloseDeferrableSurface", "deferrableSurface closed");
        }
    }
}
