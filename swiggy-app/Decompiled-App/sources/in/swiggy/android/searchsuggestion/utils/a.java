package in.swiggy.android.searchsuggestion.utils;

import kotlin.text.x;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x001f A[RETURN] */
    public static NudgeCategory a(String str) {
        for (NudgeCategory nudgeCategory : NudgeCategory.values()) {
            if (x.q(nudgeCategory.getId(), str, true)) {
                if (nudgeCategory == null) {
                    return NudgeCategory.INSTAMRT;
                }
                return nudgeCategory;
            }
        }
        nudgeCategory = null;
        if (nudgeCategory == null) {
            return NudgeCategory.INSTAMRT;
        }
        return nudgeCategory;
    }
}
