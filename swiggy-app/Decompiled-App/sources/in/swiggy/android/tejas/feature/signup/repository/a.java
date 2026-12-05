package in.swiggy.android.tejas.feature.signup.repository;

import com.swiggy.tns.duplix.v1.CloningSignals;
import in.swiggy.android.tejas.feature.signup.api.ISignUpApi;
import in.swiggy.android.tejas.feature.signup.models.c;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements b {

    @NotNull
    private final ISignUpApi signUpApi;

    public a(ISignUpApi iSignUpApi) {
        this.signUpApi = iSignUpApi;
    }

    public final n a(in.swiggy.android.tejas.feature.signup.models.b bVar) {
        bVar.getClass();
        r rVar = r.INSTANCE;
        ISignUpApi iSignUpApi = this.signUpApi;
        String strB = bVar.b();
        String strC = bVar.c();
        CloningSignals cloningSignalsA = bVar.a();
        return r.d(rVar, iSignUpApi.signUpUser(strB, strC, new c(bVar.d(), new in.swiggy.android.tejas.feature.signup.models.a(cloningSignalsA.getApp_files_dir_path_invalid(), cloningSignalsA.getWork_profile_enabled(), cloningSignalsA.getDevice_model_vmos(), cloningSignalsA.getDeveloper_mode_enabled(), cloningSignalsA.getPackage_name(), cloningSignalsA.getEmulator_status()))), null, null, null, null, null, 126);
    }
}
