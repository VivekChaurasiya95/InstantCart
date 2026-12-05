package in.swiggy.android.swiggylynx.plugin.irctcplugin;

import com.swiggy.lynx.model.request.e;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.irctcplugin.payload.IrctcDataRequestPayload;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f65370a = new a();
    public static final com.swiggy.lynx.plugin.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65374f;

    static {
        e eVar = f.Companion;
        b = new com.swiggy.lynx.plugin.d("GET_ASYNC_IRCTC_PAYLOAD", eVar.serializer());
        f65371c = new com.swiggy.lynx.plugin.d("GET_LOCAL_IRCTC_PAYLOAD", eVar.serializer());
        f65372d = new com.swiggy.lynx.plugin.d("UPDATE_LOCAL_IRCTC_PAYLOAD", IrctcDataRequestPayload.INSTANCE.serializer());
        f65373e = new com.swiggy.lynx.plugin.d("CLOSE_APP", eVar.serializer());
        f65374f = new com.swiggy.lynx.plugin.d("SCAN_PNR", eVar.serializer());
    }
}
