package androidx.camera.core.imagecapture;

import android.util.Log;
import androidx.camera.camera2.internal.d1;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.a0;
import androidx.camera.core.impl.c0;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.n0;
import androidx.camera.core.impl.v0;
import androidx.camera.core.impl.x0;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.o1;
import androidx.camera.core.u0;
import androidx.camera.core.v;
import androidx.camera.core.z;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements z {
    public final f.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f1403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f1404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f1405e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f1402a = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1406f = false;

    public r(f.b bVar) {
        in.swiggy.android.nux.fragments.b.v();
        this.b = bVar;
        this.f1405e = new ArrayList();
    }

    public final void a() {
        int i2;
        in.swiggy.android.nux.fragments.b.v();
        ImageCaptureException imageCaptureException = new ImageCaptureException("Camera is closed.", null);
        ArrayDeque arrayDeque = this.f1402a;
        Iterator it = arrayDeque.iterator();
        while (true) {
            i2 = 10;
            if (!it.hasNext()) {
                break;
            }
            f fVar = (f) it.next();
            fVar.b.execute(new androidx.appcompat.app.q(i2, fVar, imageCaptureException));
        }
        arrayDeque.clear();
        for (p pVar : new ArrayList(this.f1405e)) {
            pVar.getClass();
            in.swiggy.android.nux.fragments.b.v();
            if (!pVar.f1395d.b.isDone()) {
                in.swiggy.android.nux.fragments.b.v();
                pVar.f1398g = true;
                androidx.camera.core.impl.utils.futures.b bVar = pVar.f1400i;
                Objects.requireNonNull(bVar);
                bVar.cancel(true);
                pVar.f1396e.d(imageCaptureException);
                pVar.f1397f.b(null);
                in.swiggy.android.nux.fragments.b.v();
                f fVar2 = pVar.f1393a;
                fVar2.b.execute(new androidx.appcompat.app.q(i2, fVar2, imageCaptureException));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        in.swiggy.android.nux.fragments.b.v();
        Log.d("TakePictureManager", "Issue the next TakePictureRequest.");
        if (this.f1404d != null) {
            Log.d("TakePictureManager", "There is already a request in-flight.");
            return;
        }
        if (this.f1406f) {
            Log.d("TakePictureManager", "The class is paused.");
            return;
        }
        k kVar = this.f1403c;
        kVar.getClass();
        in.swiggy.android.nux.fragments.b.v();
        if (((k) kVar.f1367e).r() == 0) {
            Log.d("TakePictureManager", "Too many acquire images. Close image to be able to process next.");
            return;
        }
        f fVar = (f) this.f1402a.poll();
        if (fVar == null) {
            Log.d("TakePictureManager", "No new request.");
            return;
        }
        p pVar = new p(fVar, this);
        int i2 = 0;
        boolean z = true;
        in.swiggy.android.feature.logout.a.o(!(this.f1404d != null), null);
        this.f1404d = pVar;
        in.swiggy.android.nux.fragments.b.v();
        pVar.f1394c.addListener(new q(this, i2), in.swiggy.android.dodineoutwidgets.di.a.m());
        this.f1405e.add(pVar);
        in.swiggy.android.nux.fragments.b.v();
        pVar.f1395d.addListener(new androidx.appcompat.app.q(9, this, pVar), in.swiggy.android.dodineoutwidgets.di.a.m());
        k kVar2 = this.f1403c;
        in.swiggy.android.nux.fragments.b.v();
        androidx.concurrent.futures.m mVar = pVar.f1394c;
        kVar2.getClass();
        in.swiggy.android.nux.fragments.b.v();
        v vVar = (v) ((n0) kVar2.f1365c).i(n0.f1502d, new v(Arrays.asList(new d0())));
        Objects.requireNonNull(vVar);
        int i3 = k.f1363g;
        k.f1363g = i3 + 1;
        a aVar = (a) kVar2.b;
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(vVar.hashCode());
        List<d0> list = vVar.f1943a;
        Objects.requireNonNull(list);
        for (d0 d0Var : list) {
            d1 d1Var = new d1();
            c0 c0Var = (c0) kVar2.f1366d;
            int i4 = i2;
            d1Var.f1047a = c0Var.f1431c;
            d1Var.c(c0Var.b);
            d1Var.a(fVar.f1360j);
            o1 o1Var = aVar.b;
            Objects.requireNonNull(o1Var);
            ((HashSet) d1Var.f1049d).add(o1Var);
            d1Var.b = aVar.f1339c != null ? z : i4;
            if (androidx.camera.core.internal.utils.a.c(aVar.f1341e)) {
                if (((ImageCaptureRotationOptionQuirk) androidx.camera.core.internal.compat.quirk.a.f1656a.b(ImageCaptureRotationOptionQuirk.class)) != null) {
                    androidx.camera.core.impl.c cVar = c0.f1427i;
                } else {
                    ((v0) d1Var.f1050e).r(c0.f1427i, Integer.valueOf(fVar.f1357g));
                }
                ((v0) d1Var.f1050e).r(c0.f1428j, Integer.valueOf(((fVar.f1353c != null ? 1 : i4) == 0 || !androidx.camera.core.impl.utils.q.b(fVar.f1355e, aVar.f1340d)) ? fVar.f1358h : fVar.f1359i == 0 ? 100 : 95));
            }
            d1Var.c(d0Var.f1438a.b);
            ((x0) d1Var.f1052g).f1534a.put(strValueOf, Integer.valueOf(i4));
            ((x0) d1Var.f1052g).f1534a.put("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i3));
            d1Var.b(aVar.f1338a);
            arrayList.add(d1Var.d());
            i2 = i4;
            kVar2 = kVar2;
            z = true;
        }
        int i5 = i2;
        in.swiggy.android.web.intentChooser.b bVar = new in.swiggy.android.web.intentChooser.b(1, arrayList, pVar);
        o oVar = new o(vVar, fVar.f1354d, fVar.f1355e, fVar.f1357g, fVar.f1358h, fVar.f1356f, pVar, mVar, i3);
        k kVar3 = this.f1403c;
        kVar3.getClass();
        in.swiggy.android.nux.fragments.b.v();
        ((a) kVar3.b).f1344h.accept(oVar);
        in.swiggy.android.nux.fragments.b.v();
        u0 u0Var = (u0) this.b.f27420a;
        synchronized (u0Var.p) {
            try {
                if (u0Var.p.get() == null) {
                    u0Var.p.set(Integer.valueOf(u0Var.F()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        u0 u0Var2 = (u0) this.b.f27420a;
        in.swiggy.android.nux.fragments.b.v();
        androidx.camera.core.impl.utils.futures.b bVarF = androidx.camera.core.impl.utils.futures.k.f(u0Var2.d().h(arrayList, u0Var2.o, u0Var2.q), new i.c(new androidx.appcompat.app.c0(21), 8), in.swiggy.android.dodineoutwidgets.di.a.m());
        bVarF.addListener(new androidx.camera.core.impl.utils.futures.j(i5, bVarF, new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(1, this, bVar)), in.swiggy.android.dodineoutwidgets.di.a.C());
        in.swiggy.android.nux.fragments.b.v();
        in.swiggy.android.feature.logout.a.o(pVar.f1400i == null ? 1 : i5, "CaptureRequestFuture can only be set once.");
        pVar.f1400i = bVarF;
    }

    @Override // androidx.camera.core.z
    public final void c(a0 a0Var) {
        in.swiggy.android.dodineoutwidgets.di.a.C().execute(new q(this, 1));
    }

    public final void d(f fVar) {
        in.swiggy.android.nux.fragments.b.v();
        in.swiggy.android.instamart_widgets.di.b.s("TakePictureManager", "Add a new request for retrying.");
        this.f1402a.addFirst(fVar);
        b();
    }
}
