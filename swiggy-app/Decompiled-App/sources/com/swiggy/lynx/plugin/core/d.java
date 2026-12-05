package com.swiggy.lynx.plugin.core;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ d f26958a = new d();
    public static final com.swiggy.lynx.plugin.d b = new com.swiggy.lynx.plugin.d("GET_LOCATION", com.swiggy.lynx.plugin.core.locationrequest.c.Companion.serializer());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f26959c = new com.swiggy.lynx.plugin.d("DIALOG_ALERT", com.swiggy.lynx.plugin.core.dialogalert.c.Companion.serializer());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f26960d = new com.swiggy.lynx.plugin.d("DIALOG_CONFIRM", com.swiggy.lynx.plugin.core.dialogconfirm.c.Companion.serializer());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f26961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f26962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f26963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f26964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f26965i;

    static {
        com.swiggy.lynx.model.request.e eVar = com.swiggy.lynx.model.request.f.Companion;
        f26961e = new com.swiggy.lynx.plugin.d("CLOSE_WEBVIEW", eVar.serializer());
        f26962f = new com.swiggy.lynx.plugin.d("STORAGE", com.swiggy.lynx.plugin.core.storage.c.Companion.serializer());
        f26963g = new com.swiggy.lynx.plugin.d("WEB_NAVIGATE", com.swiggy.lynx.plugin.core.webnavigate.c.Companion.serializer());
        f26964h = new com.swiggy.lynx.plugin.d("SHOW_HEADER", com.swiggy.lynx.plugin.core.showheader.f.Companion.serializer());
        f26965i = new com.swiggy.lynx.plugin.d("GET_SUPPORTED_NB_TYPES", eVar.serializer());
    }
}
