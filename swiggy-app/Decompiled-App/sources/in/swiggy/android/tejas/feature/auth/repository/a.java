package in.swiggy.android.tejas.feature.auth.repository;

import com.swiggy.tns.duplix.v1.CloningSignals;
import in.swiggy.android.tejas.feature.auth.api.IOtpVerifyApi;
import in.swiggy.android.tejas.feature.auth.api.IShellLoginApi;
import in.swiggy.android.tejas.feature.auth.models.c;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements b {

    @NotNull
    private final IOtpVerifyApi otpVerifyApi;

    @NotNull
    private final IShellLoginApi shellLoginApi;

    public a(IOtpVerifyApi iOtpVerifyApi, IShellLoginApi iShellLoginApi) {
        this.otpVerifyApi = iOtpVerifyApi;
        this.shellLoginApi = iShellLoginApi;
    }

    public static c a(in.swiggy.android.tejas.feature.auth.models.b bVar) {
        CloningSignals cloningSignalsA = bVar.a();
        return new c(bVar.d(), new in.swiggy.android.tejas.feature.auth.models.a(cloningSignalsA.getApp_files_dir_path_invalid(), cloningSignalsA.getWork_profile_enabled(), cloningSignalsA.getDevice_model_vmos(), cloningSignalsA.getDeveloper_mode_enabled(), cloningSignalsA.getPackage_name(), cloningSignalsA.getEmulator_status()));
    }

    public final n b() {
        return r.d(r.INSTANCE, this.shellLoginApi.shellLoginCheck(), null, null, null, null, null, 126);
    }

    public final n c(in.swiggy.android.tejas.feature.auth.models.b bVar) {
        bVar.getClass();
        return r.d(r.INSTANCE, this.otpVerifyApi.verifyOtp(bVar.b(), bVar.c(), a(bVar), bVar.e()), null, null, null, null, null, 126);
    }

    public final n d(in.swiggy.android.tejas.feature.auth.models.b bVar) {
        bVar.getClass();
        return r.d(r.INSTANCE, this.otpVerifyApi.verifyOtpV3(bVar.b(), bVar.c(), a(bVar), bVar.e()), null, null, null, null, null, 126);
    }
}
