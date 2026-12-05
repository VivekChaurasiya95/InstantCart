package androidx.camera.camera2.impl;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.interop.d;
import androidx.camera.core.impl.Config$OptionPriority;
import androidx.camera.core.impl.a1;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.v0;
import androidx.camera.core.x;
import com.google.android.gms.auth.api.signin.internal.h;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f901a;
    public final v0 b;

    public a(int i2) {
        this.f901a = i2;
        switch (i2) {
            case 1:
                this.b = v0.j();
                break;
            default:
                this.b = v0.j();
                break;
        }
    }

    public static a d(e0 e0Var) {
        a aVar = new a(1);
        e0Var.f(new d(0, aVar, e0Var));
        return aVar;
    }

    @Override // androidx.camera.core.x
    public final v0 a() {
        switch (this.f901a) {
            case 0:
                throw null;
            default:
                throw null;
        }
    }

    public h c() {
        return new h(a1.b(this.b), 7);
    }

    public void e(CaptureRequest.Key key, Object obj, Config$OptionPriority config$OptionPriority) {
        this.b.p(b.q0(key), config$OptionPriority, obj);
    }
}
