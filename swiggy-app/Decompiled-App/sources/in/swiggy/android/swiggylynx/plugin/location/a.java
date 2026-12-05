package in.swiggy.android.swiggylynx.plugin.location;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f65388a = new a();
    public static final com.swiggy.lynx.plugin.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65389c;

    static {
        com.swiggy.lynx.model.request.e eVar = com.swiggy.lynx.model.request.f.Companion;
        b = new com.swiggy.lynx.plugin.d("GET_SELECTED_LOCATION", eVar.serializer());
        f65389c = new com.swiggy.lynx.plugin.d("OPEN_LOCATION_SEARCH", eVar.serializer());
    }
}
