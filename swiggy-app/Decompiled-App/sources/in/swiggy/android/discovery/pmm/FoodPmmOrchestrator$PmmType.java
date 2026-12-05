package in.swiggy.android.discovery.pmm;

import com.newrelic.agent.android.agentdata.HexAttribute;
import kotlin.Metadata;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"in/swiggy/android/discovery/pmm/FoodPmmOrchestrator$PmmType", "", "Lin/swiggy/android/discovery/pmm/FoodPmmOrchestrator$PmmType;", "", HexAttribute.HEX_ATTR_THREAD_PRI, "<init>", "(Ljava/lang/String;II)V", "I", "getPriority", "()I", "BL_FTUE", "BL_STORY", "PATHWAYS", "AI_SEARCH", "foodcommons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum FoodPmmOrchestrator$PmmType {
    BL_FTUE(0),
    BL_STORY(0),
    PATHWAYS(1),
    AI_SEARCH(2);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());
    private final int priority;

    FoodPmmOrchestrator$PmmType(int i2) {
        this.priority = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }
}
