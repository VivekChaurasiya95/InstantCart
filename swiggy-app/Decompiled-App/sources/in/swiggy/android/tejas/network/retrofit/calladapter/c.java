package in.swiggy.android.tejas.network.retrofit.calladapter;

import java.lang.reflect.Type;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.CallAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class c implements CallAdapter {

    @NotNull
    private final Type responseType;

    public c(Type type) {
        type.getClass();
        this.responseType = type;
    }

    @Override // retrofit2.CallAdapter
    public final Object adapt(Call call) {
        call.getClass();
        return new f0(new FlowCallAdapter$adapt$1(call, null));
    }

    @Override // retrofit2.CallAdapter
    public final Type responseType() {
        return this.responseType;
    }
}
