package in.swiggy.android.tejas.feature.signup;

import in.swiggy.android.tejas.coroutineUtils.e;
import in.swiggy.android.tejas.feature.signup.repository.b;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends e {

    @NotNull
    private final b signUpRepository;

    public a(in.swiggy.android.tejas.feature.signup.repository.a aVar) {
        super(0);
        this.signUpRepository = aVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.feature.signup.models.b bVar = (in.swiggy.android.tejas.feature.signup.models.b) obj;
        bVar.getClass();
        return ((in.swiggy.android.tejas.feature.signup.repository.a) this.signUpRepository).a(bVar);
    }
}
