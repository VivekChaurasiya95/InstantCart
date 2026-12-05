package in.swiggy.android.tejas.feature.user;

import android.content.SharedPreferences;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import java.util.Locale;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class z implements y {

    @NotNull
    private final IProfileApi profileApi;

    @NotNull
    private final IProfileApi profileV2Api;

    @NotNull
    private final SharedPreferences sharedPreferences;

    public z(SharedPreferences sharedPreferences, IProfileApi iProfileApi, IProfileApi iProfileApi2) {
        sharedPreferences.getClass();
        this.sharedPreferences = sharedPreferences;
        this.profileApi = iProfileApi;
        this.profileV2Api = iProfileApi2;
    }

    public final kotlinx.coroutines.flow.g a(i iVar) {
        iVar.getClass();
        return this.profileApi.deleteUser(iVar);
    }

    public final kotlinx.coroutines.flow.g b() {
        return this.profileApi.deleteUserCheck();
    }

    public final kotlinx.coroutines.flow.n c(f fVar) {
        fVar.getClass();
        return in.swiggy.android.tejas.r.d(in.swiggy.android.tejas.r.INSTANCE, this.profileV2Api.manageConsent(fVar), null, null, null, new e(), null, 94);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0042  */
    public final kotlinx.coroutines.flow.n d(k kVar) {
        kotlinx.coroutines.flow.g<Response<in.swiggy.android.tejas.commons.api.models.a<m0>>> gVarRefreshProfile;
        kVar.getClass();
        String string = this.sharedPreferences.getString("android_enable_v4_profile_api", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        in.swiggy.android.tejas.r rVar = in.swiggy.android.tejas.r.INSTANCE;
        if (string != null) {
            String lowerCase = StringsKt.u0(string).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (lowerCase.equalsIgnoreCase("true")) {
                gVarRefreshProfile = this.profileApi.refreshProfileV4(kVar.a(), kVar.b(), kVar.c(), kVar.d());
            } else {
                gVarRefreshProfile = this.profileApi.refreshProfile(kVar.a(), kVar.b(), kVar.c(), kVar.d());
            }
        } else {
            gVarRefreshProfile = this.profileApi.refreshProfile(kVar.a(), kVar.b(), kVar.c(), kVar.d());
        }
        return in.swiggy.android.tejas.r.d(rVar, gVarRefreshProfile, null, null, null, new e(), null, 94);
    }
}
