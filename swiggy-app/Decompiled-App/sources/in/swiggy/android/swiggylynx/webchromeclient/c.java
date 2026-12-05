package in.swiggy.android.swiggylynx.webchromeclient;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.permission.d;
import in.swiggy.android.swiggylynx.plugin.cart.h;
import in.swiggy.android.web.i;
import in.swiggy.android.web.k;
import kotlin.collections.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends i {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.swiggylynx.ui.c f66099k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f66100l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f66101m;
    public final d n;
    public final d o;
    public final LifecycleOwner p;
    public final IFeatureFlags q;
    public ValueCallback r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(in.swiggy.android.swiggylynx.ui.c cVar, k kVar, SharedPreferences sharedPreferences, d dVar, d dVar2, d dVar3, d dVar4, LifecycleOwner lifecycleOwner, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.commons.utils.a aVar, String str, in.swiggy.android.analytics.interfaces.a aVar2) {
        super(kVar, sharedPreferences, iFeatureFlags, kVar2, cVar2, aVar, str, aVar2);
        dVar.getClass();
        dVar2.getClass();
        dVar3.getClass();
        dVar4.getClass();
        kVar2.getClass();
        str.getClass();
        this.f66099k = cVar;
        this.f66100l = dVar;
        this.f66101m = dVar2;
        this.n = dVar3;
        this.o = dVar4;
        this.p = lifecycleOwner;
        this.q = iFeatureFlags;
    }

    @Override // in.swiggy.android.web.i
    public final void a(int i2, int i3, Intent intent) {
        if (i2 == 2 && this.f68550i != null) {
            if ((intent != null ? intent.getData() : null) != null) {
                ValueCallback valueCallback = this.f68550i;
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(i3, intent));
                }
            } else {
                Uri uri = (Uri) this.f68551j.b;
                ValueCallback valueCallback2 = this.f68550i;
                if (uri != null) {
                    Uri[] uriArr = {uri};
                    if (valueCallback2 != null) {
                        valueCallback2.onReceiveValue(uriArr);
                    }
                } else if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(null);
                }
            }
            this.f68550i = null;
            if (i3 == 0) {
                w.l("SwiggyWebChromeClient", new Exception("Image/Video uploading failed"));
            }
        }
        if (i2 == 100) {
            if (i3 != -1 || intent == null) {
                ValueCallback valueCallback3 = this.r;
                if (valueCallback3 != null) {
                    valueCallback3.onReceiveValue(null);
                }
            } else {
                ValueCallback valueCallback4 = this.r;
                if (valueCallback4 != null) {
                    valueCallback4.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(i3, intent));
                }
            }
            this.r = null;
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        LifecycleOwner lifecycleOwner = this.p;
        if (lifecycleOwner.getLifecycle().getState() == Lifecycle.State.DESTROYED) {
            return;
        }
        h hVar = new h(19);
        d dVar = this.n;
        dVar.f62157g = hVar;
        MutableLiveData mutableLiveData = dVar.f62156f;
        dVar.h();
        mutableLiveData.removeObservers(lifecycleOwner);
        dVar.f62154d.invoke();
        mutableLiveData.observe(lifecycleOwner, new in.swiggy.android.mvvm.lifecycle.c(9, new in.swiggy.android.orderdetails.viewmodel.account.c(19, callback, str)));
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        d dVar;
        String[] resources;
        String[] resources2;
        String[] resources3;
        String[] resources4;
        LifecycleOwner lifecycleOwner = this.p;
        if (lifecycleOwner.getLifecycle().getState() == Lifecycle.State.DESTROYED) {
            return;
        }
        if (permissionRequest != null && (resources3 = permissionRequest.getResources()) != null && x.u(resources3, "android.webkit.resource.VIDEO_CAPTURE") && (resources4 = permissionRequest.getResources()) != null && x.u(resources4, "android.webkit.resource.AUDIO_CAPTURE")) {
            dVar = this.f66100l;
        } else if (permissionRequest == null || (resources2 = permissionRequest.getResources()) == null || !x.u(resources2, "android.webkit.resource.VIDEO_CAPTURE")) {
            dVar = (permissionRequest == null || (resources = permissionRequest.getResources()) == null || !x.u(resources, "android.webkit.resource.AUDIO_CAPTURE")) ? null : this.f66101m;
        } else {
            dVar = this.o;
        }
        if (dVar == null) {
            super.onPermissionRequest(permissionRequest);
            return;
        }
        MutableLiveData mutableLiveData = dVar.f62156f;
        dVar.h();
        mutableLiveData.removeObservers(lifecycleOwner);
        dVar.f62154d.invoke();
        mutableLiveData.observe(lifecycleOwner, new in.swiggy.android.mvvm.lifecycle.c(9, new a(permissionRequest, 0)));
    }

    @Override // in.swiggy.android.web.i, android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        String[] acceptTypes;
        String[] acceptTypes2;
        LifecycleOwner lifecycleOwner = this.p;
        if (lifecycleOwner.getLifecycle().getState() == Lifecycle.State.DESTROYED) {
            return true;
        }
        if (fileChooserParams == null || (acceptTypes = fileChooserParams.getAcceptTypes()) == null || acceptTypes.length != 1 || (acceptTypes2 = fileChooserParams.getAcceptTypes()) == null || !x.u(acceptTypes2, "video/*") || !fileChooserParams.isCaptureEnabled()) {
            return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }
        d dVar = this.o;
        dVar.h();
        MutableLiveData mutableLiveData = dVar.f62156f;
        mutableLiveData.removeObservers(lifecycleOwner);
        dVar.f62154d.invoke();
        mutableLiveData.observe(lifecycleOwner, new in.swiggy.android.mvvm.lifecycle.c(9, new in.swiggy.android.orderdetails.viewmodel.account.c(20, this, valueCallback)));
        return true;
    }
}
