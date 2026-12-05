package in.swiggy.android.nux.onboarding.viewmodel;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"in/swiggy/android/nux/onboarding/viewmodel/NameAndEmailFragmentViewModel$Step", "", "Lin/swiggy/android/nux/onboarding/viewmodel/NameAndEmailFragmentViewModel$Step;", "<init>", "(Ljava/lang/String;I)V", "ONLY_NAME", "ONLY_EMAIL", "BOTH_NAME_AND_EMAIL", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum NameAndEmailFragmentViewModel$Step {
    ONLY_NAME,
    ONLY_EMAIL,
    BOTH_NAME_AND_EMAIL;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
