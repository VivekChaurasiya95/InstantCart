package com.appsflyer.internal;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFd1qSDK {
    @NotNull
    public static final AFc1cSDK getCurrencyIso4217Code(@NotNull Throwable th, @NotNull String str) {
        th.getClass();
        str.getClass();
        th.getClass();
        return new AFc1cSDK(w.m(th.getClass().getName(), ComposeSessionReplayConstants.Formats.COLON_SPACE, str), getMediationNetwork(th), kotlin.e.b(th), 0, 8, null);
    }

    @NotNull
    private static String getMediationNetwork(@NotNull Throwable th) {
        th.getClass();
        StackTraceElement[] stackTrace = th.getStackTrace();
        stackTrace.getClass();
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            className.getClass();
            if (!x.x(className, "com.appsflyer", false)) {
                stackTraceElement = null;
            }
            if (stackTraceElement != null) {
                arrayList.add(stackTraceElement);
            }
        }
        return AFd1rSDK.getCurrencyIso4217Code(th + "\n" + CollectionsKt.b0(arrayList, "\n", null, null, new Function1<StackTraceElement, CharSequence>() { // from class: com.appsflyer.internal.AFd1qSDK.5
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(@NotNull StackTraceElement stackTraceElement2) {
                stackTraceElement2.getClass();
                return "at " + stackTraceElement2;
            }
        }, 30), "SHA-256");
    }
}
