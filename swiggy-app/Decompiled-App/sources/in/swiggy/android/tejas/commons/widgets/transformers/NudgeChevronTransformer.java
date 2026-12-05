package in.swiggy.android.tejas.commons.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.Chevron;
import in.swiggy.android.tejas.commons.reminderWidgetV2.transformer.CreativePositionTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.widgets.model.NudgeChevron;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/commons/widgets/transformers/NudgeChevronTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Chevron;", "Lin/swiggy/android/tejas/commons/widgets/model/NudgeChevron;", "Lin/swiggy/android/tejas/commons/widgets/transformers/ChevronTypeTransformer;", "chevronTypeTransformer", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/transformer/CreativePositionTransformer;", "creativePositionTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/widgets/transformers/ChevronTypeTransformer;Lin/swiggy/android/tejas/commons/reminderWidgetV2/transformer/CreativePositionTransformer;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Chevron;)Lin/swiggy/android/tejas/commons/widgets/model/NudgeChevron;", "Lin/swiggy/android/tejas/commons/widgets/transformers/ChevronTypeTransformer;", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/transformer/CreativePositionTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NudgeChevronTransformer implements c {

    @NotNull
    private final ChevronTypeTransformer chevronTypeTransformer;

    @NotNull
    private final CreativePositionTransformer creativePositionTransformer;

    public NudgeChevronTransformer(@NotNull ChevronTypeTransformer chevronTypeTransformer, @NotNull CreativePositionTransformer creativePositionTransformer) {
        chevronTypeTransformer.getClass();
        creativePositionTransformer.getClass();
        this.chevronTypeTransformer = chevronTypeTransformer;
        this.creativePositionTransformer = creativePositionTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public NudgeChevron transform(@NotNull Chevron t) {
        t.getClass();
        if (Intrinsics.e(t, new Chevron(null, null, null, null, 15, null))) {
            return null;
        }
        return new NudgeChevron(this.chevronTypeTransformer.transform(t.getChevron_type()), this.creativePositionTransformer.transform(t.getPosition()), t.getColor());
    }
}
