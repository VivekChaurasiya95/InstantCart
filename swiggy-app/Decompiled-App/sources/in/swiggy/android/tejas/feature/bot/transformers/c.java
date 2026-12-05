package in.swiggy.android.tejas.feature.bot.transformers;

import com.swiggy.gandalf.widgets.v2.FollowupNudges;
import com.swiggy.gandalf.widgets.v2.Nudge;
import in.swiggy.android.tejas.commons.home.model.AutoscrollType;
import in.swiggy.android.tejas.feature.bot.e;
import in.swiggy.android.tejas.feature.bot.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c autoScrollTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c nudgeTransformer;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar, d dVar) {
        cVar.getClass();
        this.autoScrollTransformer = cVar;
        this.nudgeTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FollowupNudges followupNudges = (FollowupNudges) obj;
        followupNudges.getClass();
        if (followupNudges.equals(new FollowupNudges(null, 0, null, null, null, 31, null))) {
            return null;
        }
        AutoscrollType autoscrollType = (AutoscrollType) this.autoScrollTransformer.transform(followupNudges.getAuto_scroll_type());
        if (autoscrollType == null) {
            autoscrollType = AutoscrollType.INVALID;
        }
        int rows = followupNudges.getRows();
        List<Nudge> nudges = followupNudges.getNudges();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = nudges.iterator();
        while (it.hasNext()) {
            f fVar = (f) this.nudgeTransformer.transform((Nudge) it.next());
            if (fVar != null) {
                arrayList.add(fVar);
            }
        }
        return new e(new in.swiggy.android.tejas.feature.bot.c(autoscrollType, rows, arrayList, followupNudges.getId()));
    }
}
