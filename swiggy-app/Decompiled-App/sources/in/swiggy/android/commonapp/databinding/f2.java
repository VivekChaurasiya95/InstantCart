package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.feature.dbbpopup.view.FYICrouton;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public final class f2 extends androidx.databinding.z {
    public final FYICrouton w;
    public in.swiggy.android.feature.dbbpopup.view.viewmodel.f x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        FYICrouton fYICrouton = (FYICrouton) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = fYICrouton;
        this.y = -1L;
        fYICrouton.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.feature.dbbpopup.view.viewmodel.f) obj;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() throws JSONException {
        long j2;
        long j3;
        boolean z;
        in.swiggy.android.feature.dbbpopup.datamodel.e eVar;
        ObservableBoolean observableBoolean;
        in.swiggy.android.feature.dbbpopup.datamodel.e eVar2;
        in.swiggy.android.feature.dbbpopup.datamodel.d dVar;
        synchronized (this) {
            j2 = this.y;
            j3 = 0;
            this.y = 0L;
        }
        in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = this.x;
        long j4 = 7 & j2;
        long j5 = 6;
        if (j4 != 0) {
            if ((j2 & 6) == 0 || fVar == null) {
                j2 = j2;
                observableBoolean = null;
                eVar2 = null;
            } else {
                in.swiggy.android.feature.dbbpopup.datamodel.f fVar2 = fVar.f48449a;
                in.swiggy.android.dls.imageloading.e eVar3 = new in.swiggy.android.dls.imageloading.e(fVar2.b.f48331c, (in.swiggy.android.dls.imageloading.h) fVar.f48458k.getF87262a(), (in.swiggy.android.dls.imageloading.g) fVar.f48459l.getF87262a());
                in.swiggy.android.feature.dbbpopup.datamodel.h hVar = fVar2.b;
                int i2 = hVar.f48330a;
                int i3 = hVar.b;
                in.swiggy.android.dls.imageloading.e eVar4 = new in.swiggy.android.dls.imageloading.e(fVar2.f48320c, (in.swiggy.android.dls.imageloading.h) fVar.f48457j.getF87262a(), (in.swiggy.android.dls.imageloading.g) fVar.f48459l.getF87262a());
                TextInfoV2 textInfoV2 = fVar2.f48319a;
                in.swiggy.android.feature.dbbpopup.provider.a aVar = fVar2.f48321d;
                long j6 = fVar2.f48322e;
                observableBoolean = null;
                in.swiggy.android.feature.dbbpopup.provider.b bVar = fVar2.f48323f;
                in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.f fVar3 = fVar2.f48324g;
                in.swiggy.android.feature.dbbpopup.datamodel.c cVar = fVar2.f48325h;
                if (cVar != null) {
                    String str = cVar.f48303a;
                    in.swiggy.android.commonsui.utils.dls.j jVar = fVar.b;
                    if (jVar == null) {
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    }
                    in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, Integer.valueOf(cVar.b), Integer.valueOf(cVar.f48304c), false, false, 505);
                    in.swiggy.android.commonsui.utils.dls.i iVar = fVar.f48450c;
                    if (iVar == null) {
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    }
                    dVar = new in.swiggy.android.feature.dbbpopup.datamodel.d(str, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 31), cVar.b, cVar.f48304c, null);
                } else {
                    dVar = null;
                }
                eVar2 = new in.swiggy.android.feature.dbbpopup.datamodel.e(eVar3, i2, i3, eVar4, textInfoV2, dVar, aVar, j6, bVar, fVar3);
            }
            ObservableBoolean observableBoolean2 = fVar != null ? fVar.f48452e : observableBoolean;
            R(0, observableBoolean2);
            z = observableBoolean2 != null ? observableBoolean2.b : false;
            eVar = eVar2;
        } else {
            j2 = j2;
            j3 = 0;
            j5 = 6;
            z = false;
            eVar = null;
        }
        if (j4 != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j2 & j5) != j3) {
            this.w.setDataModel(eVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 4L;
        }
        C();
    }
}
