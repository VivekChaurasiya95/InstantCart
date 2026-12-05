package androidx.core.view.inputmethod;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.camera.core.b0;
import com.google.android.gms.auth.api.signin.internal.h;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f9922a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InputConnection inputConnection, b0 b0Var) {
        super(inputConnection, false);
        this.f9922a = b0Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i2, Bundle bundle) {
        h hVar = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            hVar = new h(new e(inputContentInfo), 17);
        }
        if (this.f9922a.h(hVar, i2, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i2, bundle);
    }
}
