package in.swiggy.android.tejas.dinersone.feature.dineout;

import in.swiggy.android.tejas.commons.feature.dineout.favourite.IDineoutFavouriteApi;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/DineoutFavouriteApiModule;", "", "<init>", "()V", "providesFavouriteAPI", "Lin/swiggy/android/tejas/commons/feature/dineout/favourite/IDineoutFavouriteApi;", "retrofit", "Lretrofit2/Retrofit;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutFavouriteApiModule {

    @NotNull
    public static final DineoutFavouriteApiModule INSTANCE = new DineoutFavouriteApiModule();

    private DineoutFavouriteApiModule() {
    }

    @NotNull
    public static final IDineoutFavouriteApi providesFavouriteAPI(@NotNull Retrofit retrofit) {
        return (IDineoutFavouriteApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IDineoutFavouriteApi.class);
    }
}
