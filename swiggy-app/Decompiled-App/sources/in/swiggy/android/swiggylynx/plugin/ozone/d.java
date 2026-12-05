package in.swiggy.android.swiggylynx.plugin.ozone;

import androidx.appcompat.app.AppCompatActivity;
import defpackage.e;
import in.swiggy.android.commons.ozone.f;
import in.swiggy.android.commons.ozone.g;
import in.swiggy.android.swiggylynx.plugin.ozone.response.UpdateAccessTokenResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    @NotNull
    public static final c Companion = new c();
    public final in.swiggy.android.feature.ozone.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.ozone.a f65437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f65438d;

    public d(in.swiggy.android.feature.ozone.a aVar, in.swiggy.android.commons.ozone.a aVar2, AppCompatActivity appCompatActivity) {
        aVar2.getClass();
        this.b = aVar;
        this.f65437c = aVar2;
        this.f65438d = appCompatActivity;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(String str, SwiggyLynxWebView swiggyLynxWebView, ContinuationImpl continuationImpl) throws Throwable {
        OzonePlugin$coroutineScopeBlock$1 ozonePlugin$coroutineScopeBlock$1;
        if (continuationImpl instanceof OzonePlugin$coroutineScopeBlock$1) {
            ozonePlugin$coroutineScopeBlock$1 = (OzonePlugin$coroutineScopeBlock$1) continuationImpl;
            int i2 = ozonePlugin$coroutineScopeBlock$1.f65432e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ozonePlugin$coroutineScopeBlock$1.f65432e = i2 - Integer.MIN_VALUE;
            } else {
                ozonePlugin$coroutineScopeBlock$1 = new OzonePlugin$coroutineScopeBlock$1(this, continuationImpl);
            }
        } else {
            ozonePlugin$coroutineScopeBlock$1 = new OzonePlugin$coroutineScopeBlock$1(this, continuationImpl);
        }
        Object objB = ozonePlugin$coroutineScopeBlock$1.f65430c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = ozonePlugin$coroutineScopeBlock$1.f65432e;
        if (i3 == 0) {
            l.b(objB);
            ozonePlugin$coroutineScopeBlock$1.f65429a = str;
            ozonePlugin$coroutineScopeBlock$1.b = swiggyLynxWebView;
            ozonePlugin$coroutineScopeBlock$1.f65432e = 1;
            objB = ((in.swiggy.android.feature.ozone.c) this.f65437c).b("OzonePlugin", ozonePlugin$coroutineScopeBlock$1);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            swiggyLynxWebView = ozonePlugin$coroutineScopeBlock$1.b;
            str = ozonePlugin$coroutineScopeBlock$1.f65429a;
            l.b(objB);
        }
        String str2 = str;
        SwiggyLynxWebView swiggyLynxWebView2 = swiggyLynxWebView;
        g gVar = (g) objB;
        if ((gVar instanceof in.swiggy.android.commons.ozone.d) || (gVar instanceof f) || (gVar instanceof in.swiggy.android.commons.ozone.b)) {
            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView2, str2, null, new UpdateAccessTokenResponsePayload(false, this.b.b()), UpdateAccessTokenResponsePayload.INSTANCE.serializer(), 6);
        } else {
            swiggyLynxWebView2.a(str2, 1, gVar.toString(), new UpdateAccessTokenResponsePayload(true, ""), UpdateAccessTokenResponsePayload.INSTANCE.serializer());
        }
        return Unit.f87273a;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        b.Companion.getClass();
        return a0.e(a.b);
    }
}
