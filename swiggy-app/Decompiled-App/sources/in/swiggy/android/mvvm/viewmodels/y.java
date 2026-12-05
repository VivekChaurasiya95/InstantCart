package in.swiggy.android.mvvm.viewmodels;

import android.view.View;
import com.amazonaws.waf.mobilesdk.publicmodel.getApplicationIntegrationURL;
import in.swiggy.swiggylytics.core.interfaces.ILogger;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements io.reactivex.functions.b, getApplicationIntegrationURL, com.facebook.applinks.b, com.google.android.gms.tasks.f, com.google.android.gms.tasks.e, androidx.core.view.accessibility.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58241a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y(Object obj, int i2) {
        this.f58241a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f58241a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((z) obj2).invoke(obj);
                break;
            case 1:
                ((z) obj2).invoke(obj);
                break;
            case 2:
                ((z) obj2).invoke(obj);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 12:
            default:
                ((androidx.compose.foundation.w) obj2).invoke(obj);
                break;
            case 8:
                ((in.swiggy.android.mvvm.home.viewmodel.t) obj2).invoke(obj);
                break;
            case 9:
                ((androidx.compose.foundation.y) obj2).invoke(obj);
                break;
            case 10:
                ((in.swiggy.android.mvvm.home.viewmodel.t) obj2).invoke(obj);
                break;
            case 11:
                ((androidx.compose.foundation.text.e0) obj2).invoke(obj);
                break;
            case 13:
                ((ILogger) obj2).b((Throwable) obj);
                break;
            case 14:
                ((androidx.compose.foundation.w) obj2).invoke(obj);
                break;
            case 15:
                ((in.swiggy.swiggylytics.core.eventHandler.e) obj2).invoke(obj);
                break;
            case 16:
                ((in.swiggy.swiggylytics.core.eventHandler.e) obj2).invoke(obj);
                break;
            case 17:
                ((in.swiggy.swiggylytics.core.eventHandler.e) obj2).invoke(obj);
                break;
            case 18:
                ((androidx.compose.foundation.text.e0) obj2).invoke(obj);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.swiggylytics.core.eventHandler.e) obj2).invoke(obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        in.swiggy.android.nux.onboarding.utility.c cVar = (in.swiggy.android.nux.onboarding.utility.c) this.b;
        in.swiggy.android.commons.utils.w.h("PhoneNumberHintDelegate", "Phone Number Hint failed");
        in.swiggy.android.nux.services.b bVar = cVar.f60910c;
        if (bVar != null) {
            bVar.invoke(Boolean.FALSE);
        }
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        ((androidx.compose.foundation.w) this.b).invoke(obj);
    }

    @Override // androidx.core.view.accessibility.p
    public boolean p(View view) {
        in.swiggy.android.utils.b bVar = (in.swiggy.android.utils.b) this.b;
        view.getClass();
        Function0 function0A = bVar.a();
        if (function0A == null) {
            return true;
        }
        function0A.invoke();
        return true;
    }

    @Override // com.amazonaws.waf.mobilesdk.publicmodel.getApplicationIntegrationURL
    public String values() {
        in.swiggy.android.network.waf.d dVar = (in.swiggy.android.network.waf.d) this.b;
        String strC = ((in.swiggy.android.dependencyconfig.d) dVar.f60293e).c();
        return !StringsKt.T(strC) ? strC : ((in.swiggy.android.repositories.saveablecontexts.f) dVar.f60294f).J();
    }
}
