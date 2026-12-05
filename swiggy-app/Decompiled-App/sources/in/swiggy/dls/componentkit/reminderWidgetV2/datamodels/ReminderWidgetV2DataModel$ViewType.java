package in.swiggy.dls.componentkit.reminderWidgetV2.datamodels;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"in/swiggy/dls/componentkit/reminderWidgetV2/datamodels/ReminderWidgetV2DataModel$ViewType", "", "Lin/swiggy/dls/componentkit/reminderWidgetV2/datamodels/ReminderWidgetV2DataModel$ViewType;", "<init>", "(Ljava/lang/String;I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_COMPACT", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ReminderWidgetV2DataModel$ViewType {
    VIEW_TYPE_INVALID,
    VIEW_TYPE_COMPACT;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
