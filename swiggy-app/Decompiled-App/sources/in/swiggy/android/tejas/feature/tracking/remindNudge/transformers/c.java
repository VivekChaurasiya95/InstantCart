package in.swiggy.android.tejas.feature.tracking.remindNudge.transformers;

import com.swiggy.gandalf.widgets.v2.CPPopupWidget;
import com.swiggy.gandalf.widgets.v2.SubHeaderInfo;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.Title;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c sectionInfoTransformer;

    public c(b bVar) {
        this.sectionInfoTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SubHeaderInfo subHeaderInfo = (SubHeaderInfo) obj;
        subHeaderInfo.getClass();
        if (Intrinsics.e(subHeaderInfo, new SubHeaderInfo(null, null, null, 7, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = subHeaderInfo.getBullet_info().iterator();
        while (it.hasNext()) {
            HalfCardSectionInfo halfCardSectionInfo = (HalfCardSectionInfo) this.sectionInfoTransformer.transform((com.swiggy.gandalf.widgets.v2.HalfCardSectionInfo) it.next());
            if (halfCardSectionInfo != null) {
                arrayList.add(halfCardSectionInfo);
            }
        }
        CPPopupWidget.RenderableInfo title = subHeaderInfo.getTitle();
        String text = title != null ? title.getText() : null;
        if (text == null) {
            text = "";
        }
        return new in.swiggy.android.tejas.feature.tracking.remindNudge.model.SubHeaderInfo(new Title(text), arrayList);
    }
}
