package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare;

import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.OpenShareSheetPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.whatsapp.WhatsappSharePayload;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f65833a = new a();
    public static final com.swiggy.lynx.plugin.d b = new com.swiggy.lynx.plugin.d("SHARE_ON_SOCIAL_MEDIA", ShareRequestPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65834c = new com.swiggy.lynx.plugin.d("WHATSAPP_SHARE", WhatsappSharePayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65835d = new com.swiggy.lynx.plugin.d("OPEN_SHARE_SHEET", OpenShareSheetPayload.INSTANCE.serializer());
}
