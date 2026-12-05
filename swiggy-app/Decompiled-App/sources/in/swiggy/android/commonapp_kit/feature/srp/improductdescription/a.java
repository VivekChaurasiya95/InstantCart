package in.swiggy.android.commonapp_kit.feature.srp.improductdescription;

import androidx.compose.material.b2;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.gms.dynamic.d;
import in.swiggy.android.accounts.components.ui.header.c;
import io.reactivex.disposables.b;
import io.reactivex.j;
import io.reactivex.schedulers.f;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public interface a {
    default void F0() {
        b bVar = (b) o3().b;
        if (bVar != null) {
            bVar.dispose();
        }
        U2().f(false);
    }

    ObservableField H3();

    ObservableBoolean U2();

    d o3();

    default void u0(String str) {
        str.getClass();
        d dVarO3 = o3();
        c cVar = new c(this, 21);
        b bVar = (b) dVarO3.b;
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
        U2().f(true);
        H3().f(str);
        dVarO3.b = j.timer(3000L, TimeUnit.MILLISECONDS).subscribeOn(f.f86927c).observeOn(io.reactivex.android.schedulers.b.a()).subscribe(new com.google.firebase.crashlytics.internal.concurrency.b(new b2(3, cVar), 28));
    }
}
