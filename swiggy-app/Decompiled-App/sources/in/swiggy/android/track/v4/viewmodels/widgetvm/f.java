package in.swiggy.android.track.v4.viewmodels.widgetvm;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f67690a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f67691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f67692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f67693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f67694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f67695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f67696h;

    public f(in.swiggy.android.track.v4.data.mapwidget.model.f fVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        in.swiggy.android.track.v4.data.mapwidget.model.e eVar;
        in.swiggy.android.track.v4.data.mapwidget.model.e eVar2;
        in.swiggy.android.track.v4.data.mapwidget.model.e eVar3;
        in.swiggy.android.track.v4.data.mapwidget.model.e eVar4;
        in.swiggy.android.track.v4.data.mapwidget.model.e eVar5;
        in.swiggy.android.track.v4.data.mapwidget.model.e eVar6;
        cVar.getClass();
        kVar.getClass();
        int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        String str = null;
        this.f67690a = androidx.camera.core.impl.utils.p.r(fVar != null ? fVar.f66507a : null);
        this.b = in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, iN, (fVar == null || (eVar6 = fVar.f66507a) == null) ? null : eVar6.f66505f, null, 56);
        this.f67691c = androidx.camera.core.impl.utils.p.r(fVar != null ? fVar.b : null);
        this.f67692d = in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, iN, (fVar == null || (eVar5 = fVar.b) == null) ? null : eVar5.f66505f, null, 56);
        String str2 = (fVar == null || (eVar4 = fVar.f66507a) == null) ? null : eVar4.f66501a;
        this.f67693e = !(str2 == null || str2.length() == 0);
        String str3 = (fVar == null || (eVar3 = fVar.f66507a) == null) ? null : eVar3.f66505f;
        this.f67694f = !(str3 == null || str3.length() == 0);
        String str4 = (fVar == null || (eVar2 = fVar.b) == null) ? null : eVar2.f66501a;
        this.f67695g = !(str4 == null || str4.length() == 0);
        if (fVar != null && (eVar = fVar.b) != null) {
            str = eVar.f66505f;
        }
        this.f67696h = !(str == null || str.length() == 0);
    }
}
