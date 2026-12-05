package in.swiggy.android.swiggylynx.plugin.groupcart;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ c f65367a = new c();
    public static final com.swiggy.lynx.plugin.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65369d;

    static {
        GroupCartPluginPayload.Companion companion = GroupCartPluginPayload.INSTANCE;
        b = new com.swiggy.lynx.plugin.d("INVITE_MORE_GROUPCART", companion.serializer());
        f65368c = new com.swiggy.lynx.plugin.d("LEAVE_GROUPCART", companion.serializer());
        f65369d = new com.swiggy.lynx.plugin.d("DELETE_GROUPCART", companion.serializer());
    }
}
