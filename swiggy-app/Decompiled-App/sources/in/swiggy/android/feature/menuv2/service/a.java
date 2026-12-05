package in.swiggy.android.feature.menuv2.service;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dodineoutwidgets.viewmodels.f;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.dls.common_component_kit.model.k;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f49575a;

    public a(dagger.b bVar) {
        bVar.getClass();
        this.f49575a = bVar;
    }

    public final k a(NudgeData nudgeData, boolean z) {
        nudgeData.getClass();
        try {
            f fVar = new f(nudgeData, "menu", BusinessLine.Food, 8);
            this.f49575a.injectMembers(fVar);
            if (z) {
                fVar.n();
            }
            return fVar.F0();
        } catch (Exception e2) {
            w.l("MenuContentNudgeFactory", e2);
            return null;
        }
    }
}
