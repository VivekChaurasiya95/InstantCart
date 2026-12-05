package in.swiggy.android.tejas.feature.listing.restaurant.transformer.gpsinfo;

import com.swiggy.presentation.food.v2.GeneralPurposeInnerInfo;
import com.swiggy.presentation.food.v2.Recordings;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.StaffTemperatureData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TemperatureRecording;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c recordingTransformer;

    public g(h hVar) {
        this.recordingTransformer = hVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GeneralPurposeInnerInfo generalPurposeInnerInfo = (GeneralPurposeInnerInfo) obj;
        generalPurposeInnerInfo.getClass();
        if (Intrinsics.e(generalPurposeInnerInfo, new GeneralPurposeInnerInfo(null, null, null, null, null, 31, null))) {
            return null;
        }
        String title = generalPurposeInnerInfo.getTitle();
        String subtitle = generalPurposeInnerInfo.getSubtitle();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.recordingTransformer;
        Recordings recordings = generalPurposeInnerInfo.getRecordings();
        if (recordings == null) {
            recordings = new Recordings(null, null, null, 7, null);
        }
        StaffTemperatureData staffTemperatureData = new StaffTemperatureData(title, subtitle, (TemperatureRecording) cVar.transform(recordings));
        staffTemperatureData.c(generalPurposeInnerInfo.getType());
        return staffTemperatureData;
    }
}
