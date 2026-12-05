package in.swiggy.android.tejas.feature.listing.restaurant.transformer.gpsinfo;

import com.swiggy.presentation.food.v2.Record;
import com.swiggy.presentation.food.v2.RecordInfo;
import com.swiggy.presentation.food.v2.Recordings;
import com.swiggy.presentation.food.v2.Sequence;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RecordData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RecordDataSequence;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TemperatureRecording;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c recordDataTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c sequenceDataTransformer;

    public h(e eVar, f fVar) {
        this.sequenceDataTransformer = eVar;
        this.recordDataTransformer = fVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Recordings recordings = (Recordings) obj;
        recordings.getClass();
        if (Intrinsics.e(recordings, new Recordings(null, null, null, 7, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<Sequence> sequences = recordings.getSequences();
        if (sequences != null) {
            Iterator<T> it = sequences.iterator();
            while (it.hasNext()) {
                RecordDataSequence recordDataSequence = (RecordDataSequence) this.sequenceDataTransformer.transform((Sequence) it.next());
                if (recordDataSequence != null) {
                    arrayList.add(recordDataSequence);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        List<Record> records = recordings.getRecords();
        if (records != null) {
            for (Record record : records) {
                HashMap map = new HashMap();
                Map<String, RecordInfo> record_info_map = record.getRecord_info_map();
                if (record_info_map != null) {
                    for (Map.Entry<String, RecordInfo> entry : record_info_map.entrySet()) {
                        RecordData recordData = (RecordData) this.recordDataTransformer.transform(entry.getValue());
                        if (recordData != null) {
                            String key = entry.getKey();
                            Locale locale = Locale.getDefault();
                            locale.getClass();
                            String lowerCase = key.toLowerCase(locale);
                            lowerCase.getClass();
                            map.put(lowerCase, recordData);
                        }
                    }
                }
                arrayList2.add(map);
            }
        }
        return new TemperatureRecording(arrayList, arrayList2);
    }
}
