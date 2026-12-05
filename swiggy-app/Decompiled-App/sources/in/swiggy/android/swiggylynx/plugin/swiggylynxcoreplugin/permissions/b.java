package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions;

import android.content.Intent;
import android.net.Uri;
import com.swiggy.lynx.model.request.f;
import dagger.android.support.DaggerAppCompatActivity;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements com.swiggy.lynx.plugin.a {

    @NotNull
    public static final a Companion = new a();
    public static final com.swiggy.lynx.plugin.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65799e;

    static {
        PermissionRequestPayload.Companion companion = PermissionRequestPayload.INSTANCE;
        b = new com.swiggy.lynx.plugin.d("CHECK_PERMISSION", companion.serializer());
        f65797c = new com.swiggy.lynx.plugin.d("SHOULD_SHOW_PERMISSION_RATIONALE", companion.serializer());
        f65798d = new com.swiggy.lynx.plugin.d("REQUEST_PERMISSION", companion.serializer());
        f65799e = new com.swiggy.lynx.plugin.d("LAUNCH_APP_SETTINGS", f.Companion.serializer());
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVarC = cVar.c();
        if (Intrinsics.e(dVarC, b)) {
            f fVarA = cVar.a();
            fVarA.getClass();
            String strB = cVar.b();
            strB.getClass();
            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, strB, null, new CheckPermissionResponsePayload(androidx.compose.ui.graphics.b.a(((e) this).f65800f, ((PermissionRequestPayload) fVarA).f65794a) == 0), CheckPermissionResponsePayload.INSTANCE.serializer(), 6);
            return;
        }
        if (Intrinsics.e(dVarC, f65797c)) {
            f fVarA2 = cVar.a();
            fVarA2.getClass();
            String strB2 = cVar.b();
            strB2.getClass();
            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, strB2, null, new ShowRationaleResponsePayload(androidx.core.app.d.y(((e) this).f65800f, ((PermissionRequestPayload) fVarA2).f65794a)), ShowRationaleResponsePayload.INSTANCE.serializer(), 6);
            return;
        }
        if (Intrinsics.e(dVarC, f65798d)) {
            f fVarA3 = cVar.a();
            fVarA3.getClass();
            String strB3 = cVar.b();
            e eVar = (e) this;
            strB3.getClass();
            eVar.f65802h = swiggyLynxWebView;
            eVar.f65803i = strB3;
            String str = ((PermissionRequestPayload) fVarA3).f65794a;
            com.google.android.play.core.integrity.d dVar = eVar.f65801g;
            dVar.getClass();
            str.getClass();
            ((androidx.activity.result.b) dVar.f22678a).a(str);
            return;
        }
        if (Intrinsics.e(dVarC, f65799e)) {
            f fVarA4 = cVar.a();
            String strB4 = cVar.b();
            fVarA4.getClass();
            strB4.getClass();
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            DaggerAppCompatActivity daggerAppCompatActivity = ((e) this).f65800f;
            intent.setData(Uri.fromParts(Constants.PACKAGE_DIR_NAME, daggerAppCompatActivity.getPackageName(), null));
            daggerAppCompatActivity.startActivity(intent);
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, strB4, null, aVar, aVar.serializer(), 6);
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void c() {
    }

    @Override // com.swiggy.lynx.plugin.a
    public final boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        return false;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        return a0.e(b, f65797c, f65798d, f65799e);
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void onActivityResult(int i2, int i3, Intent intent) {
    }
}
