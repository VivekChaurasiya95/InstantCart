package kotlinx.coroutines.channels;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f87748a = new i(-1, null, null, 0);
    public static final int b = kotlinx.coroutines.internal.b.d(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f87749c = kotlinx.coroutines.internal.b.d(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f87750d = new com.google.android.play.core.appupdate.internal.l("BUFFERED", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f87751e = new com.google.android.play.core.appupdate.internal.l("SHOULD_BUFFER", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f87752f = new com.google.android.play.core.appupdate.internal.l("S_RESUMING_BY_RCV", 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f87753g = new com.google.android.play.core.appupdate.internal.l("RESUMING_BY_EB", 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f87754h = new com.google.android.play.core.appupdate.internal.l("POISONED", 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f87755i = new com.google.android.play.core.appupdate.internal.l("DONE_RCV", 2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f87756j = new com.google.android.play.core.appupdate.internal.l("INTERRUPTED_SEND", 2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f87757k = new com.google.android.play.core.appupdate.internal.l("INTERRUPTED_RCV", 2);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f87758l = new com.google.android.play.core.appupdate.internal.l("CHANNEL_CLOSED", 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f87759m = new com.google.android.play.core.appupdate.internal.l("SUSPEND", 2);
    public static final com.google.android.play.core.appupdate.internal.l n = new com.google.android.play.core.appupdate.internal.l("SUSPEND_NO_WAITER", 2);
    public static final com.google.android.play.core.appupdate.internal.l o = new com.google.android.play.core.appupdate.internal.l("FAILED", 2);
    public static final com.google.android.play.core.appupdate.internal.l p = new com.google.android.play.core.appupdate.internal.l("NO_RECEIVE_RESULT", 2);
    public static final com.google.android.play.core.appupdate.internal.l q = new com.google.android.play.core.appupdate.internal.l("CLOSE_HANDLER_CLOSED", 2);
    public static final com.google.android.play.core.appupdate.internal.l r = new com.google.android.play.core.appupdate.internal.l("CLOSE_HANDLER_INVOKED", 2);
    public static final com.google.android.play.core.appupdate.internal.l s = new com.google.android.play.core.appupdate.internal.l("NO_CLOSE_CAUSE", 2);

    public static final boolean a(kotlinx.coroutines.l lVar, Object obj, kotlin.jvm.functions.c cVar) {
        com.google.android.play.core.appupdate.internal.l lVarC = lVar.c(obj, cVar);
        if (lVarC == null) {
            return false;
        }
        lVar.o(lVarC);
        return true;
    }
}
