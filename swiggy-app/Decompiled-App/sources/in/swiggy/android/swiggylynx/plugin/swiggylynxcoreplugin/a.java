package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin;

import in.swiggy.android.swiggylynx.model.WebViewLastState;
import in.swiggy.android.swiggylynx.plugin.account.VerifyMobileNumberPayload;
import in.swiggy.android.swiggylynx.plugin.statusbar.StatusBarColorChangePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.bottombar.WebBottomBarPresentPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.closeSync.WebViewCloseAndSyncRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.closeWebViewWithParams.CloseWebViewWithParamsRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getData.GetDataRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getNextStepDetails.GetNextStepDetailsRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.launchBrowser.LaunchBrowserPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.launchericons.IsLauncherIconEnabledPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.launchericons.LauncherIconsPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.logout.LogoutRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.mediapicker.AndroidMediaUploadRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.navigatetoscreen.NavigateToScreenRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.openSync.WebViewOpenAndSyncRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.refreshScreen.RefreshScreenPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.screencapturing.StartStopScreenCapturing;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.sendClevertapEvent.SendClevertapEventRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.setlocation.SetLocationRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.toggleBottomBarViewParams.ToggleBottomBarViewRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.toggleTabViewParams.ToggleTabViewRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.trackevent.TrackEventPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.updateConversation.UpdateConversationIdRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.vibrate.VibratePayload;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final com.swiggy.lynx.plugin.d A;
    public static final com.swiggy.lynx.plugin.d B;
    public static final com.swiggy.lynx.plugin.d C;
    public static final com.swiggy.lynx.plugin.d D;
    public static final com.swiggy.lynx.plugin.d E;
    public static final com.swiggy.lynx.plugin.d F;
    public static final com.swiggy.lynx.plugin.d G;
    public static final com.swiggy.lynx.plugin.d H;
    public static final com.swiggy.lynx.plugin.d I;
    public static final com.swiggy.lynx.plugin.d J;
    public static final com.swiggy.lynx.plugin.d K;
    public static final com.swiggy.lynx.plugin.d L;
    public static final com.swiggy.lynx.plugin.d M;
    public static final com.swiggy.lynx.plugin.d N;
    public static final com.swiggy.lynx.plugin.d O;
    public static final com.swiggy.lynx.plugin.d P;
    public static final com.swiggy.lynx.plugin.d Q;
    public static final com.swiggy.lynx.plugin.d R;
    public static final com.swiggy.lynx.plugin.d S;
    public static final com.swiggy.lynx.plugin.d T;
    public static final com.swiggy.lynx.plugin.d U;
    public static final com.swiggy.lynx.plugin.d V;
    public static final com.swiggy.lynx.plugin.d W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f65709a = new a();
    public static final com.swiggy.lynx.plugin.d b = new com.swiggy.lynx.plugin.d("NAVIGATE_TO_SCREEN", NavigateToScreenRequestPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65717j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65718k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65719l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65720m;
    public static final com.swiggy.lynx.plugin.d n;
    public static final com.swiggy.lynx.plugin.d o;
    public static final com.swiggy.lynx.plugin.d p;
    public static final com.swiggy.lynx.plugin.d q;
    public static final com.swiggy.lynx.plugin.d r;
    public static final com.swiggy.lynx.plugin.d s;
    public static final com.swiggy.lynx.plugin.d t;
    public static final com.swiggy.lynx.plugin.d u;
    public static final com.swiggy.lynx.plugin.d v;
    public static final com.swiggy.lynx.plugin.d w;
    public static final com.swiggy.lynx.plugin.d x;
    public static final com.swiggy.lynx.plugin.d y;
    public static final com.swiggy.lynx.plugin.d z;

    static {
        com.swiggy.lynx.model.request.e eVar = com.swiggy.lynx.model.request.f.Companion;
        f65710c = new com.swiggy.lynx.plugin.d("GET_USER_INFO", eVar.serializer());
        f65711d = new com.swiggy.lynx.plugin.d("GET_DATA", GetDataRequestPayload.INSTANCE.serializer());
        f65712e = new com.swiggy.lynx.plugin.d("GET_POPUP_WIDGET_DATA", eVar.serializer());
        f65713f = new com.swiggy.lynx.plugin.d("CLEAR_CART", eVar.serializer());
        f65714g = new com.swiggy.lynx.plugin.d("CLOSE_WEBVIEW", CloseWebViewWithParamsRequestPayload.INSTANCE.serializer());
        f65715h = new com.swiggy.lynx.plugin.d("GET_SWIGGY_HEADERS", eVar.serializer());
        f65716i = new com.swiggy.lynx.plugin.d("CLEAR_WEB_HISTORY", eVar.serializer());
        f65717j = new com.swiggy.lynx.plugin.d("SEND_CLEVERTAP_EVENT", SendClevertapEventRequestPayload.INSTANCE.serializer());
        f65718k = new com.swiggy.lynx.plugin.d("HIDE_LOADER", eVar.serializer());
        f65719l = new com.swiggy.lynx.plugin.d("HIDE_IM_LOADER", eVar.serializer());
        f65720m = new com.swiggy.lynx.plugin.d("SHOW_LOADER", eVar.serializer());
        n = new com.swiggy.lynx.plugin.d("GET_SUPPORT_UNREAD_CONVERSATION_DATA", eVar.serializer());
        o = new com.swiggy.lynx.plugin.d("UPDATE_CONVERSATION_ID", UpdateConversationIdRequestPayload.INSTANCE.serializer());
        p = new com.swiggy.lynx.plugin.d("DIALOG_ALERT", com.swiggy.lynx.plugin.core.dialogalert.c.Companion.serializer());
        q = new com.swiggy.lynx.plugin.d("VIBRATE", VibratePayload.INSTANCE.serializer());
        r = new com.swiggy.lynx.plugin.d("COPY_TEXT_TO_CLIPBOARD", CopyToClipBoardPayload.INSTANCE.serializer());
        s = new com.swiggy.lynx.plugin.d("STATUS_BAR_CHANGE", StatusBarColorChangePayload.INSTANCE.serializer());
        t = new com.swiggy.lynx.plugin.d("LAUNCH_SOFT_KEYBOARD", eVar.serializer());
        u = new com.swiggy.lynx.plugin.d("LAUNCH_BROWSER", LaunchBrowserPayload.INSTANCE.serializer());
        v = new com.swiggy.lynx.plugin.d("IS_ACCESSIBILITY_ENABLED", eVar.serializer());
        w = new com.swiggy.lynx.plugin.d("SET_LOCATION", SetLocationRequestPayload.INSTANCE.serializer());
        x = new com.swiggy.lynx.plugin.d("PHONE_CONTACT", eVar.serializer());
        y = new com.swiggy.lynx.plugin.d("VERIFY_MOBILE_NUMBER", VerifyMobileNumberPayload.INSTANCE.serializer());
        z = new com.swiggy.lynx.plugin.d("LOGOUT", LogoutRequestPayload.INSTANCE.serializer());
        A = new com.swiggy.lynx.plugin.d("SWIGGY_APP_SETTINGS", eVar.serializer());
        B = new com.swiggy.lynx.plugin.d("GET_NEXT_STEP_DETAILS", GetNextStepDetailsRequestPayload.INSTANCE.serializer());
        C = new com.swiggy.lynx.plugin.d("TOGGLE_NATIVE_BOTTOM_BAR", ToggleBottomBarViewRequestPayload.INSTANCE.serializer());
        D = new com.swiggy.lynx.plugin.d("WEBVIEW_LAST_STATE", WebViewLastState.INSTANCE.serializer());
        E = new com.swiggy.lynx.plugin.d("SCREEN_CAPTURING", StartStopScreenCapturing.INSTANCE.serializer());
        F = new com.swiggy.lynx.plugin.d("IS_LOCATION_ENABLED", eVar.serializer());
        G = new com.swiggy.lynx.plugin.d("IS_WEB_BOTTOM_BAR_VISIBLE", WebBottomBarPresentPayload.INSTANCE.serializer());
        H = new com.swiggy.lynx.plugin.d("GET_NOTIFICATION_PERMISSION_STATUS", eVar.serializer());
        I = new com.swiggy.lynx.plugin.d("IS_NOTIFICATION_ENABLED", eVar.serializer());
        J = new com.swiggy.lynx.plugin.d("TOGGLE_QUICKS_HEADER_TAB", ToggleTabViewRequestPayload.INSTANCE.serializer());
        K = new com.swiggy.lynx.plugin.d("REFRESH_PARENT_SCREEN", RefreshParentScreenRequestPayload.INSTANCE.serializer());
        L = new com.swiggy.lynx.plugin.d("TRACK_EVENT", TrackEventPayload.INSTANCE.serializer());
        M = new com.swiggy.lynx.plugin.d("INIT_IM_WEB", eVar.serializer());
        N = new com.swiggy.lynx.plugin.d("UPDATE_LAUNCHER_ICON", LauncherIconsPayload.INSTANCE.serializer());
        O = new com.swiggy.lynx.plugin.d("IS_LAUNCHER_ICON_ENABLED", IsLauncherIconEnabledPayload.INSTANCE.serializer());
        P = new com.swiggy.lynx.plugin.d("REFRESH_SCREEN", RefreshScreenPayload.INSTANCE.serializer());
        Q = new com.swiggy.lynx.plugin.d("DOWNLOAD_FILE", DownloadFilePayload.INSTANCE.serializer());
        R = new com.swiggy.lynx.plugin.d("SHOW_CHAT_BUBBLE", eVar.serializer());
        S = new com.swiggy.lynx.plugin.d("ANDROID_MEDIA_UPLOAD", AndroidMediaUploadRequestPayload.INSTANCE.serializer());
        T = new com.swiggy.lynx.plugin.d("DIALOG_DRAW_OVER_APPS_PERMISSION", eVar.serializer());
        U = new com.swiggy.lynx.plugin.d("WEBVIEW_OPEN_AND_SYNC_BRIDGE", WebViewOpenAndSyncRequestPayload.INSTANCE.serializer());
        V = new com.swiggy.lynx.plugin.d("CLOSE_WEBVIEW_AND_SYNC_DATA", WebViewCloseAndSyncRequestPayload.INSTANCE.serializer());
        W = new com.swiggy.lynx.plugin.d("PROFILE_UPDATE_SUCCESS", eVar.serializer());
    }

    public static com.swiggy.lynx.plugin.d a() {
        return S;
    }

    public static com.swiggy.lynx.plugin.d b() {
        return V;
    }

    public static com.swiggy.lynx.plugin.d c() {
        return T;
    }

    public static com.swiggy.lynx.plugin.d d() {
        return Q;
    }

    public static com.swiggy.lynx.plugin.d e() {
        return N;
    }

    public static com.swiggy.lynx.plugin.d f() {
        return M;
    }

    public static com.swiggy.lynx.plugin.d g() {
        return O;
    }

    public static com.swiggy.lynx.plugin.d h() {
        return W;
    }

    public static com.swiggy.lynx.plugin.d i() {
        return K;
    }

    public static com.swiggy.lynx.plugin.d j() {
        return P;
    }

    public static com.swiggy.lynx.plugin.d k() {
        return R;
    }

    public static com.swiggy.lynx.plugin.d l() {
        return J;
    }

    public static com.swiggy.lynx.plugin.d m() {
        return L;
    }

    public static com.swiggy.lynx.plugin.d n() {
        return U;
    }
}
