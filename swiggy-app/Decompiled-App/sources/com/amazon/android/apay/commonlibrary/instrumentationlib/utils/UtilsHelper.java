package com.amazon.android.apay.commonlibrary.instrumentationlib.utils;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.e0;
import kotlin.collections.f0;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: renamed from: com.amazon.android.apay.commonlibrary.instrumentationlib.utils.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J,\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0004R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/instrumentationlib/utils/UtilsHelper;", "", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "convertFromTmpToLogFile", "fileWriter", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/writer/PrivateAppFileWriter;", "currentActiveFile", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "deleteOldFilesIfMaxLimitExceeded", "", "listOfFiles", "", "maxLimit", "", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UtilsHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UtilsHelper f14665a = new UtilsHelper();

    static {
        q.a(UtilsHelper.class).f();
    }

    public static String a(com.amazon.android.apay.commonlibrary.instrumentationlib.writer.a aVar, String str, String str2) {
        aVar.getClass();
        str2.getClass();
        String strConcat = str.substring(0, str.length() - 4).concat(".log");
        try {
            aVar.c(str, strConcat, str2);
            return strConcat;
        } catch (Exception e2) {
            aVar.b(str, str2);
            throw e2;
        }
    }

    public static void b(ArrayList arrayList, com.amazon.android.apay.commonlibrary.instrumentationlib.writer.a aVar, String str) {
        aVar.getClass();
        if (arrayList.size() > 30) {
            e0.s(arrayList);
            aVar.b((String) CollectionsKt.U(arrayList), str);
            f0.B(arrayList);
        }
    }
}
