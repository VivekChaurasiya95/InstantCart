package in.swiggy.android.tejas.feature.home.model.pageconfig;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends HomePopup {
    private final int maxCountPerDay;

    @NotNull
    private final PopupPosition position;
    private final boolean shouldLoop;

    @NotNull
    private final VideoPopupType videoPopupType;

    @NotNull
    private final List<g> videos;

    @NotNull
    private final String widgetId;

    public h(PopupPosition popupPosition, ArrayList arrayList, boolean z, int i2, String str, VideoPopupType videoPopupType) {
        popupPosition.getClass();
        str.getClass();
        videoPopupType.getClass();
        this.position = popupPosition;
        this.videos = arrayList;
        this.shouldLoop = z;
        this.maxCountPerDay = i2;
        this.widgetId = str;
        this.videoPopupType = videoPopupType;
    }

    public final int b() {
        return this.maxCountPerDay;
    }

    public final PopupPosition c() {
        return this.position;
    }

    public final VideoPopupType d() {
        return this.videoPopupType;
    }

    public final List e() {
        return this.videos;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.position == hVar.position && Intrinsics.e(this.videos, hVar.videos) && this.shouldLoop == hVar.shouldLoop && this.maxCountPerDay == hVar.maxCountPerDay && Intrinsics.e(this.widgetId, hVar.widgetId) && this.videoPopupType == hVar.videoPopupType;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public final int hashCode() {
        return this.videoPopupType.hashCode() + w.b(androidx.camera.camera2.internal.l.b(this.maxCountPerDay, w.c(androidx.camera.camera2.internal.l.d(this.position.hashCode() * 31, 31, this.videos), 31, this.shouldLoop), 31), 31, this.widgetId);
    }

    public final String toString() {
        PopupPosition popupPosition = this.position;
        List<g> list = this.videos;
        boolean z = this.shouldLoop;
        int i2 = this.maxCountPerDay;
        String str = this.widgetId;
        VideoPopupType videoPopupType = this.videoPopupType;
        StringBuilder sb = new StringBuilder("HomeVideoPopup(position=");
        sb.append(popupPosition);
        sb.append(", videos=");
        sb.append(list);
        sb.append(", shouldLoop=");
        com.swiggy.gandalf.widgets.v2.h.C(sb, z, ", maxCountPerDay=", i2, ", widgetId=");
        sb.append(str);
        sb.append(", videoPopupType=");
        sb.append(videoPopupType);
        sb.append(")");
        return sb.toString();
    }
}
