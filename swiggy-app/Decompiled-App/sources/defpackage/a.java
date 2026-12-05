package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.bureau.devicefingerprint.tools.NDKMappers;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import com.google.gson.Gson;
import dagger.internal.e;
import i.c;
import in.swiggy.android.fragments.outletTiming.b;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.l;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37a;

    public /* synthetic */ a(int i2) {
        this.f37a = i2;
    }

    @Override // javax.inject.a
    public final Object get() {
        switch (this.f37a) {
            case 0:
                return new a2();
            case 1:
                return new v1();
            case 2:
                v0 v0Var = new v0();
                EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
                eGLDisplay.getClass();
                v0Var.f91128a = eGLDisplay;
                EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
                eGLContext.getClass();
                v0Var.b = eGLContext;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                eGLSurface.getClass();
                v0Var.f91129c = eGLSurface;
                return v0Var;
            case 3:
                return new d0();
            case 4:
                return new c(new in.swiggy.android.discovery.sheets.a(20));
            case 5:
                int i2 = 21;
                return new k(new com.moengage.core.internal.utils.a(i2), new in.swiggy.android.commonsui.ui.fragment.e(i2));
            case 6:
                NDKMappers nDKMappers = new NDKMappers();
                try {
                    System.loadLibrary(Deobfuscator$devicefingerprint$Release.getString(-71470106400131L));
                    break;
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                }
                return nDKMappers;
            case 7:
                return new IOCoroutineDispatcher(n.a((CoroutineContext) new com.bureau.base.coroutines.a().b.getF87262a()));
            case 8:
                return new b();
            case 9:
                return new b();
            case 10:
                return new in.swiggy.android.referral.faq.a();
            case 11:
                return new in.swiggy.android.referral.faq.a();
            case 12:
                return new in.swiggy.android.fragments.combinedinventory.b();
            case 13:
                return new l();
            case 14:
                return new l();
            case 15:
                return new in.swiggy.android.systemcheck.ui.a();
            case 16:
                return new g1();
            default:
                return new Gson();
        }
    }

    public /* synthetic */ a(l lVar, int i2) {
        this.f37a = i2;
    }
}
