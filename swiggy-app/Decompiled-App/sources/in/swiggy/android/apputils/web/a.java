package in.swiggy.android.apputils.web;

import kotlin.text.x;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static CallerContext a(String str) {
        for (CallerContext callerContext : CallerContext.values()) {
            if (x.q(callerContext.getContext(), str, true)) {
                return callerContext;
            }
        }
        return null;
    }
}
