package in.swiggy.android.tejas.network.retrofit.calladapter;

import java.lang.reflect.Type;
import kotlinx.coroutines.flow.i;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.CallAdapter;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements CallAdapter {

    @NotNull
    private final Type responseType;

    public b(Type type) {
        this.responseType = type;
    }

    @Override // retrofit2.CallAdapter
    public final Object adapt(Call call) {
        call.getClass();
        return i.f(new BodyCallAdapter$adapt$1(call, null));
    }

    @Override // retrofit2.CallAdapter
    public final Type responseType() {
        return this.responseType;
    }
}
