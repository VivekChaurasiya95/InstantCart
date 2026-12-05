package androidx.compose.ui.autofill;

import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.u f6857a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f6858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AutofillId f6859d;

    public a(androidx.compose.ui.platform.u uVar, n nVar) {
        this.f6857a = uVar;
        this.b = nVar;
        AutofillManager autofillManager = (AutofillManager) uVar.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            defpackage.e.f("Autofill service could not be located.");
            throw null;
        }
        this.f6858c = autofillManager;
        uVar.setImportantForAutofill(1);
        t tVarR = com.facebook.appevents.internal.e.r(uVar);
        AutofillId autofillId = tVarR != null ? (AutofillId) tVarR.f6878a : null;
        if (autofillId == null) {
            throw androidx.camera.camera2.internal.l.A("Required value was null.");
        }
        this.f6859d = autofillId;
    }
}
