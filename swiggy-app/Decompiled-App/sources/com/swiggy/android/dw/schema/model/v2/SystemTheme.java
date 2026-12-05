package com.swiggy.android.dw.schema.model.v2;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/swiggy/android/dw/schema/model/v2/SystemTheme;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "com/swiggy/android/dw/schema/model/v2/x0", "LIGHT", "DARK", "schema"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public enum SystemTheme {
    LIGHT,
    DARK;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final x0 Companion = new x0();

    @NotNull
    private static final Lazy<KSerializer> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(13));

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return kotlinx.serialization.internal.j1.c("com.swiggy.android.dw.schema.model.v2.SystemTheme", values(), new String[]{"l", PayUAnalyticsConstant.PA_CT_DATA_PARAM}, new Annotation[][]{null, null});
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
