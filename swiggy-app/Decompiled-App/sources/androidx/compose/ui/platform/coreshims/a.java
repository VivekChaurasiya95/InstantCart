package androidx.compose.ui.platform.coreshims;

import android.os.Build;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.compose.ui.autofill.t;
import androidx.compose.ui.contentcapture.f;
import com.facebook.appevents.internal.e;
import com.google.android.gms.auth.api.signin.internal.h;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8012a;
    public final View b;

    public a(ContentCaptureSession contentCaptureSession, View view) {
        this.f8012a = contentCaptureSession;
        this.b = view;
    }

    public static a g(ContentCaptureSession contentCaptureSession, View view) {
        return new a(contentCaptureSession, view);
    }

    public final void a() {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentCaptureSession contentCaptureSessionD = androidx.compose.runtime.f.d(this.f8012a);
            t tVarR = e.r(this.b);
            Objects.requireNonNull(tVarR);
            contentCaptureSessionD.notifyViewsDisappeared(androidx.compose.ui.graphics.a.e(tVarR.f6878a), new long[]{Long.MIN_VALUE});
        }
    }

    public final AutofillId b(long j2) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionD = androidx.compose.runtime.f.d(this.f8012a);
        t tVarR = e.r(this.b);
        Objects.requireNonNull(tVarR);
        return contentCaptureSessionD.newAutofillId(androidx.compose.ui.graphics.a.e(tVarR.f6878a), j2);
    }

    public final h c(AutofillId autofillId, long j2) {
        if (Build.VERSION.SDK_INT >= 29) {
            return new h(androidx.compose.runtime.f.d(this.f8012a).newVirtualViewStructure(autofillId, j2), 16);
        }
        return null;
    }

    public final void d(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT >= 29) {
            androidx.compose.runtime.f.d(this.f8012a).notifyViewAppeared(viewStructure);
        }
    }

    public final void e(AutofillId autofillId) {
        if (Build.VERSION.SDK_INT >= 29) {
            androidx.compose.runtime.f.d(this.f8012a).notifyViewDisappeared(autofillId);
        }
    }

    public final void f(AutofillId autofillId, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            ((ContentCaptureSession) this.f8012a).notifyViewTextChanged(autofillId, str);
        }
    }
}
