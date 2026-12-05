package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.presentation.dinersone.v1.Nudge;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.widgets.model.NudgeFrequency;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeFrequencyTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/Nudge$NudgeFrequency;", "Lin/swiggy/android/tejas/commons/widgets/model/NudgeFrequency;", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "frequencyCappingTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/Nudge$NudgeFrequency;)Lin/swiggy/android/tejas/commons/widgets/model/NudgeFrequency;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NudgeFrequencyTransformer implements c {

    @NotNull
    private final c frequencyCappingTransformer;

    public NudgeFrequencyTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.frequencyCappingTransformer = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public NudgeFrequency transform(@NotNull Nudge.NudgeFrequency t) {
        t.getClass();
        if (Intrinsics.e(t, new Nudge.NudgeFrequency(0 == true ? 1 : 0, null, 0, null, null, 31, null))) {
            return null;
        }
        String entity_id = t.getEntity_id();
        String entity_type = t.getEntity_type();
        int max_count = t.getMax_count();
        FrequencyCapping capping_info = t.getCapping_info();
        return new NudgeFrequency(entity_id, entity_type, max_count, capping_info != null ? (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) this.frequencyCappingTransformer.transform(capping_info) : null);
    }
}
