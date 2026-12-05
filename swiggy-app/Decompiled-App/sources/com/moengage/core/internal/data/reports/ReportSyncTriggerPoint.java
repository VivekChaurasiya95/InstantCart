package com.moengage.core.internal.data.reports;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.j1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0017\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/moengage/core/internal/data/reports/ReportSyncTriggerPoint;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "com/moengage/core/internal/data/reports/f", "APP_BACKGROUND", "BACKGROUND_SYNC_RETRY", "PUSH_NOTIFICATION_DEEPLINK", "PUSH_NOTIFICATION_SYNC_DATA", "APP_FOREGROUND_PERIODIC_FLUSH", "EVENT_TRIGGERED_DATA_FLUSH", "APP_BACKGROUND_PERIODIC_FLUSH", "EVENT_BATCH_COUNT_LIMIT_REACHED", "SET_USER_ATTRIBUTE_UNIQUE_ID", "FORCE_LOGOUT", "SYNC_INTERACTION_DATA_METHOD_TRIGGERED", "USER_SESSION_EXPIRED", "USER_LOGOUT", "DELETE_USER", "UN_REGISTER_USER", "APP_OPEN", "APP_BACKGROUND_FALLBACK", "USER_IDENTIFIER_SET_OR_UPDATE", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public enum ReportSyncTriggerPoint {
    APP_BACKGROUND,
    BACKGROUND_SYNC_RETRY,
    PUSH_NOTIFICATION_DEEPLINK,
    PUSH_NOTIFICATION_SYNC_DATA,
    APP_FOREGROUND_PERIODIC_FLUSH,
    EVENT_TRIGGERED_DATA_FLUSH,
    APP_BACKGROUND_PERIODIC_FLUSH,
    EVENT_BATCH_COUNT_LIMIT_REACHED,
    SET_USER_ATTRIBUTE_UNIQUE_ID,
    FORCE_LOGOUT,
    SYNC_INTERACTION_DATA_METHOD_TRIGGERED,
    USER_SESSION_EXPIRED,
    USER_LOGOUT,
    DELETE_USER,
    UN_REGISTER_USER,
    APP_OPEN,
    APP_BACKGROUND_FALLBACK,
    USER_IDENTIFIER_SET_OR_UPDATE;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final f Companion = new f();

    @NotNull
    private static final Lazy<KSerializer> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new b(11));

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return j1.c("com.moengage.core.internal.data.reports.ReportSyncTriggerPoint", values(), new String[]{"a_bg", "bg_s_ret", "pn_deeplink", "pn_sync", "a_fg_pf", "e_t_e_f", "a_bg_pf", "b_c_l", "u_a_uid", "force_logout", "s_i_d_m_t", "ses_exp", "user_logout", "del_user", "unreg_user", "a_open", "a_bg_fbk", "u_id_set_update"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null});
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
