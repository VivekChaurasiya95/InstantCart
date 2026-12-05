package in.swiggy.android.feature.userConsent.viewModel;

import androidx.work.impl.model.p;
import in.swiggy.android.feature.userConsent.ui.ConsentSnackBarUiState;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f50562a;
    public final /* synthetic */ boolean b;

    public b(c cVar, boolean z) {
        this.f50562a = cVar;
        this.b = z;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, d dVar) {
        Object value;
        boolean z;
        f fVar = (f) obj;
        boolean z2 = fVar instanceof in.swiggy.android.tejas.h;
        c cVar = this.f50562a;
        if (z2) {
            q0 q0Var = cVar.f50571l;
            do {
                value = q0Var.getValue();
                z = this.b;
            } while (!q0Var.j(value, in.swiggy.android.feature.userConsent.ui.c.a((in.swiggy.android.feature.userConsent.ui.c) value, z, null, false, 27)));
            cVar.W3(z ? ConsentSnackBarUiState.CONSENT_SHARED : ConsentSnackBarUiState.CONSENT_REVOKED);
            cVar.S3().a(cVar.S3().g("cx_phone_consent_Screen", "success_dialogue_screen", z ? "consent shared success" : "Consent disabled success", "-"));
            cVar.R3();
        } else {
            if (!(fVar instanceof g)) {
                p.j();
                return null;
            }
            cVar.R3();
            cVar.W3(ConsentSnackBarUiState.FAILURE);
            cVar.S3().a(cVar.S3().g("cx_phone_consent_Screen", "error_dialogue_after_consent", "-", "-"));
        }
        return Unit.f87273a;
    }
}
